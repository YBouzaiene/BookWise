package aspects;

import java.util.logging.Logger;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class log1Aspect {
    private static final Logger LOG = Logger.getLogger(log1Aspect.class.getName());

    @Pointcut("call(* metier.CustomerAccount.retirer(..))")
    public void log() {}

    @Before("log()")
    public void avant() { LOG.info("Avant (aspect avec annotations)...."); }

    @After("log()")
    public void apres() { LOG.info("Apres (aspect avec annotations)....."); }
}