package studio.lingye.story.intercepter;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import studio.lingye.story.annotation.SkipToken;
import studio.lingye.story.constant.SystemConstant;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.manager.TokenManager;
import studio.lingye.story.util.MessageCode;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class ApiInterceptor implements HandlerInterceptor {

    private final static Logger logger = LoggerFactory.getLogger(ApiInterceptor.class);

    @Autowired
    private TokenManager tokenManager;

    private static boolean signParam(String paramName) {
        if (paramName.toLowerCase().endsWith("file") ||
                paramName.equals("sign") ||
                paramName.equals("callback") ||
                paramName.equals("_")) {
            return false;
        }
        return true;
    }

    public static boolean signValue(String value) {
        if (StringUtils.isBlank(value)) {
            return false;
        }
        if (value.toLowerCase().equals("<null>")) {
            return false;
        }
        return true;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        checkToken(request, handler);
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {

    }

    private void checkToken(HttpServletRequest request, Object handler) {
        if(handler.getClass().isAssignableFrom(HandlerMethod.class)) {
            //获得注解对象
            boolean b = ((HandlerMethod) handler).hasMethodAnnotation(SkipToken.class);
            if (!b ) {
                String token = request.getHeader(SystemConstant.HEADER_TOKEN);
                String userId = request.getParameter(SystemConstant.PARAMS_USER_ID);
                if (StringUtils.isBlank(token) || StringUtils.isBlank(userId) ) {
                    throw new CodeMessageException(MessageCode.PARAM_MISSING_FAILED, "token");
                }
                if (!tokenManager.checkToken(token, userId)) {
                    throw new CodeMessageException(MessageCode.REQUEST_INVALID, "token");
                }
            }
        }
    }

}
