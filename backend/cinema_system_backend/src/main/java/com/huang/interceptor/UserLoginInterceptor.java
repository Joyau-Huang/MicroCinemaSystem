package com.huang.interceptor;

import com.huang.entity.vo.TokenPayload;
import com.huang.properties.UserJwtProperty;
import com.huang.utils.BaseContextUtil;
import com.huang.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class UserLoginInterceptor implements HandlerInterceptor {
    @Autowired
    private UserJwtProperty userJwtProperty;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader(userJwtProperty.getUserTokenName());
        if(token == null) {
            response.setStatus(401);
            return false;
        }
       try{
           // 解析
           Claims claims = JwtUtil.parseJWT(userJwtProperty.getUserSecretKey(), token);
           Integer id = claims.get("id", Integer.class);
           // 用户角色直接使用0表示
           BaseContextUtil.setData(new TokenPayload(id, Byte.valueOf("0")));
       }catch (Exception e){
           response.setStatus(401);
           e.printStackTrace();
           return false;
       }
        return true;
    }


    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        BaseContextUtil.removeData();
    }
}
