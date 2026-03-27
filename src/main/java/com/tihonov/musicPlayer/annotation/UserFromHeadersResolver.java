package com.tihonov.musicPlayer.annotation;

import com.tihonov.musicPlayer.model.User;
import com.tihonov.musicPlayer.security.JwtTokenUtil;
import com.tihonov.musicPlayer.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

@Component
public class UserFromHeadersResolver implements HandlerMethodArgumentResolver {

    private final JwtTokenUtil tokenUtil;
    private final UserService userService;

    @Autowired
    public UserFromHeadersResolver(JwtTokenUtil tokenUtil, UserService userService) {
        this.tokenUtil = tokenUtil;
        this.userService = userService;
    }

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.getParameterAnnotation(UserFromHeaders.class) != null
                && parameter.getParameterType().equals(User.class);
    }

    @Override
    public Object resolveArgument(MethodParameter parameter,
                                  ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest,
                                  WebDataBinderFactory binderFactory) throws Exception {

        HttpServletRequest request = (HttpServletRequest) webRequest.getNativeRequest();
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
            Long userId = tokenUtil.extractUserIdFromToken(token);
            if (userId != null) {
                return userService.findById(userId);
            }
        }

        return null;
    }
}