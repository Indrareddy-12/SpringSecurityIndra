    package com.example.SecurityProjectIndra.util;

    import io.jsonwebtoken.MalformedJwtException;
    import io.jsonwebtoken.SignatureException;
    import jakarta.servlet.FilterChain;
    import jakarta.servlet.ServletException;
    import jakarta.servlet.http.HttpServletRequest;
    import jakarta.servlet.http.HttpServletResponse;
    import lombok.AllArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
    import org.springframework.security.core.GrantedAuthority;
    import org.springframework.security.core.context.SecurityContextHolder;
    import org.springframework.security.core.userdetails.UserDetails;
    import org.springframework.stereotype.Component;
    import org.springframework.web.filter.OncePerRequestFilter;
    import org.springframework.web.servlet.HandlerExceptionResolver;

    import java.io.IOException;
    import java.util.Collection;

    @AllArgsConstructor
    @Component
    @Slf4j
    public class JwtFilter extends OncePerRequestFilter {

        private final JwtUtilService jwtUtilService;
        private final CustomUserDetailsService customUserDetailsService;
        private final HandlerExceptionResolver handlerExceptionResolver;


        @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

            String header = request.getHeader("Authorization");

            if(header==null || !header.startsWith("Bearer ")){

                filterChain.doFilter(request,response);

                return;

            }
            try {

                String token = header.substring(7);

                if ("refreshedToken".equals(jwtUtilService.tokenType(token))) {

                    log.warn("use Active token: {}", request.getRequestURI());

                    filterChain.doFilter(request, response);

                    return;
                }

                String userName = jwtUtilService.extractName(token);

                UserDetails userDetails = customUserDetailsService.loadUserByUsername(userName);

                Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();

                if (userName != null || SecurityContextHolder.getContext().getAuthentication() == null) {

                    if (!jwtUtilService.isTokenExpired(token)) {
                        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new
                                UsernamePasswordAuthenticationToken(userDetails, null, authorities);

                        SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);

                    }
                }

                filterChain.doFilter(request, response);
            }
            catch (MalformedJwtException | IllegalArgumentException | SignatureException e){

                handlerExceptionResolver.resolveException(request,response,null,e);
            }
        }
    }
