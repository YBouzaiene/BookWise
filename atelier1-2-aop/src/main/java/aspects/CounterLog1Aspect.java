package aspects;

import java.util.logging.Logger;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

/** Annotations, point de jonction CALL, sans target. */
@Aspect
public class CounterLog1Aspect {
    private static final Logger LOG = Logger.getLogger(CounterLog1Aspect.class.getName());

    @Pointcut("call(* metier.SlotCounter.incrementer(..)) || call(* metier.SlotCounter.decrementer(..))")
    public void logCounter() {}

    @Before("logCounter()")
    public void avant() { LOG.info("Avant l'appel (CounterLog1Aspect)"); }

    @After("logCounter()")
    public void apres() { LOG.info("Apres l'appel (CounterLog1Aspect)"); }
}