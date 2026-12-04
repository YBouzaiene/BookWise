package aspects;

import metier.BookingToken;

public aspect TokenLimitAspect {
    private int count = 0;

    pointcut instanciation() : call(metier.BookingToken.new(..));

    BookingToken around() : instanciation() {
        if (++count > 3) {
            throw new RuntimeException("Limite atteinte : max 3 instances de BookingToken");
        }
        return proceed();
    }
}