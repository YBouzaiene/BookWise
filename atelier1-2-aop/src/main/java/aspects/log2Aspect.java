package aspects;

import java.util.logging.Logger;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import metier.CustomerAccount;

@Aspect
public class log2Aspect {
    private static final Logger LOG = Logger.getLogger(log2Aspect.class.getName());

    @Pointcut("call(* metier.CustomerAccount.retirer(..)) && target(c)")
    public void log(CustomerAccount c) {}

    @Before("log(c)")
    public void avant(CustomerAccount c) {
        LOG.info("Avant (aspect avec annotations target).... " + c.getSolde());
    }

    @After("log(c)")
    public void apres(CustomerAccount c) {
        LOG.info("Apres (aspect avec annotations target)..... " + c.getSolde());
    }
}