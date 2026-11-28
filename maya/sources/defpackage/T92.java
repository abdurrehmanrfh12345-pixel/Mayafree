package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class T92 implements S92 {
    public final C0970Ji N = new AtomicInteger(0);

    public final boolean c(int i) {
        return (i & this.N.get()) != 0;
    }

    public final void g(int i) {
        C0970Ji c0970Ji;
        int i2;
        do {
            c0970Ji = this.N;
            i2 = c0970Ji.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!c0970Ji.compareAndSet(i2, i2 | i));
    }
}
