package com.huang.interceptor;

import com.huang.entity.vo.TokenPayload;
import com.huang.properties.AdminJwtProperty;
import com.huang.utils.BaseContextUtil;
import com.huang.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 管理端的登录拦截器
 */
@Component
public class AdminLoginInterceptor implements HandlerInterceptor {
    @Autowired
    private AdminJwtProperty property;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 拿到token
        String token = request.getHeader(property.getTokenName());
        if(token != null) {
            // 解析token,获得id和角色
            try{
                Claims claims = JwtUtil.parseJWT(property.getSecretKey(), token);
                Integer id = claims.get("id", Integer.class);
                Byte role = claims.get("role", Byte.class);
                // 将token中获得的数据存入ThreadLocal
                TokenPayload payload = new TokenPayload(id, role);
                BaseContextUtil.setData(payload);
                // 由于管理端需要使用后置通知记录一些aop日志，而后置通知执行时，LocalThread以及在下面的代码中被清除了
                // 所以，在这里还需要将负载设置到请求当中
                request.setAttribute("payload", payload);
            }catch(ExpiredJwtException e) {
                // jwt解析失败，过期或不匹配
                e.printStackTrace();
                response.setStatus(401);
                return false;
            }
            return true;
        }
        // 获取token失败
        response.setStatus(401);
        return false;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        BaseContextUtil.removeData(); // 防止内存泄露
    }
}
