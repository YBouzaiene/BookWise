package aspects;

import metier.SlotCounter;

public aspect CounterPatchAspect {
    pointcut patchDec(SlotCounter c, int pas)
        : call(* metier.SlotCounter.decrementer(..)) && args(pas) && target(c);

    void around(SlotCounter c, int pas) : patchDec(c, pas) {
        if (c.getVal() < pas) {
            throw new RuntimeException("Decrementation impossible [val=" + c.getVal() + ", pas=" + pas + "]");
        }
        proceed(c, pas);
    }
}