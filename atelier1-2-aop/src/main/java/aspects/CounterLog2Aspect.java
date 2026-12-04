package aspects;

import java.util.logging.Logger;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import metier.SlotCounter;

/** Annotations, point de jonction EXECUTION, avec target : affiche val avant/apres. */
@Aspect
public class CounterLog2Aspect {
    private static final Logger LOG = Logger.getLogger(CounterLog2Aspect.class.getName());

    @Pointcut("(execution(* metier.SlotCounter.incrementer(..)) || execution(* metier.SlotCounter.decrementer(..))) && target(c)")
    public void logCounter(SlotCounter c) {}

    @Before("logCounter(c)")
    public void avant(SlotCounter c) { LOG.info("val AVANT = " + c.getVal()); }

    @After("logCounter(c)")
    public void apres(SlotCounter c) { LOG.info("val APRES = " + c.getVal()); }
}