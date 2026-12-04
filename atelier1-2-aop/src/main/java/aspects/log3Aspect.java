package aspects;

import java.util.logging.Logger;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import metier.CustomerAccount;

@Aspect
public class log3Aspect {
    private static final Logger LOG = Logger.getLogger(log3Aspect.class.getName());

    @Pointcut("execution(* metier.CustomerAccount.retirer(..))")
    public void logOperation() {}

    @Around("logOperation()")
    public Object aroundHello(ProceedingJoinPoint joinPoint) throws Throwable {
        CustomerAccount c = (CustomerAccount) joinPoint.getTarget();
        LOG.info("in around before " + joinPoint.getSignature().getName() + " solde=" + c.getSolde());
        Object ret = joinPoint.proceed();
        LOG.info("in around after " + joinPoint.getSignature().getName() + " solde=" + c.getSolde());
        return ret;
    }
}