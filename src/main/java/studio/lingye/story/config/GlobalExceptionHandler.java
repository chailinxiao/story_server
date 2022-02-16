package studio.lingye.story.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 业务异常
     * @param e
     * @return
     */
    @ExceptionHandler(value = CodeMessageException.class)
    @ResponseBody
    public ResponseResult exceptionHandler(CodeMessageException e){
        ResponseResult ret = ResponseResult.error(e.getCode(), e.getMessage());
        return ret;
    }

    /**
     * 上传文件超过限制
     * @param e
     * @return
     */
    @ExceptionHandler(value = MaxUploadSizeExceededException.class)
    @ResponseBody
    public ResponseResult exceptionHandler(MaxUploadSizeExceededException e){
        long size = ((MaxUploadSizeExceededException) e).getMaxUploadSize() / 1048576L;
        ResponseResult ret = ResponseResult.error(MessageCode.MAX_UPLOAD_SIZE_EXCEEDED, size);
        return ret;
    }

    /**
     * 缺少参数
     * @param e
     * @return
     */
    @ExceptionHandler(value = MissingServletRequestParameterException.class)
    @ResponseBody
    public ResponseResult exceptionHandler(MissingServletRequestParameterException e){
        ResponseResult ret = ResponseResult.error(MessageCode.PARAM_MISSING_FAILED, e.getParameterName());
        return ret;
    }

    /**
     * 参数不匹配
     * @param e
     * @return
     */
    @ExceptionHandler(value = MethodArgumentTypeMismatchException.class)
    @ResponseBody
    public ResponseResult exceptionHandler(MethodArgumentTypeMismatchException e){
        ResponseResult ret = ResponseResult.error(MessageCode.PARAM_VALIDATE_FAILED, e.getName());
        return ret;
    }

    /**
     * 参数错误
     * @param e
     * @return
     */
    @ExceptionHandler(value = BindException.class)
    @ResponseBody
    public ResponseResult exceptionHandler(BindException e){
        ResponseResult ret = ResponseResult.error(MessageCode.PARAM_VALIDATE_FAILED, e.getMessage());
        return ret;
    }

//    /**
//     * 参数无效
//     * @param e
//     * @return
//     */
//    @ExceptionHandler(value = ConstraintViolationException.class)
//    @ResponseBody
//    public ResponseResult exceptionHandler(ConstraintViolationException e){
//        ResponseResult ret = ResponseResultUtil.error(MessageCode.PARAM_INVALID);
//        return ret;
//    }

    /**
     * 请求无效
     * @param e
     * @return
     */
    @ExceptionHandler(value = IllegalArgumentException.class)
    @ResponseBody
    public ResponseResult exceptionHandler(IllegalArgumentException e){
        ResponseResult ret = ResponseResult.error(MessageCode.REQUEST_INVALID);
        return ret;
    }

    /**
     * 内部错误
     * @param e
     * @return
     */
    @ExceptionHandler(value = Exception.class)
    @ResponseBody
    public ResponseResult exceptionHandler(Exception e){
        logger.error("", e);
        ResponseResult ret = ResponseResult.error(MessageCode.SYSTEM_INTERNAL_ERROR);
        return ret;
    }
}
