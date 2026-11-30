package aspect;

import java.lang.reflect.Method;
import org.springframework.aop.MethodBeforeAdvice;

public class LoggingAspect implements MethodBeforeAdvice {

    @Override
    public void before(Method method, Object[] args, Object target) throws Throwable {
        System.out.println("=================================================");
        System.out.println("[AOP LOG] Method yang dipanggil : " + method.getName());
        System.out.println("[AOP LOG] Target Class          : " + target.getClass().getSimpleName());
        System.out.println("=================================================");
    }
}