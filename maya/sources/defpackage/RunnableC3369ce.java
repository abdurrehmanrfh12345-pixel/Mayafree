package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.function.IntConsumer;

/* renamed from: ce, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3369ce implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ RunnableC3369ce(Object obj, int i, int i2) {
        this.N = i2;
        this.P = obj;
        this.O = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScheduledFuture scheduledFuture;
        C5731m40 c5731m40;
        switch (this.N) {
            case 0:
                ((IntConsumer) this.P).accept(this.O);
                return;
            case 1:
                C2673Zs c2673Zs = (C2673Zs) this.P;
                int i = c2673Zs.l;
                int i2 = this.O;
                if (i == i2) {
                    return;
                }
                int i3 = c2673Zs.h;
                c2673Zs.l = (i2 / i3) * i3;
                return;
            case 2:
                C5231k40 c5231k40 = (C5231k40) this.P;
                boolean z = c5231k40.i;
                C5731m40 c5731m402 = c5231k40.j;
                if (z) {
                    String str = c5731m402.a;
                    return;
                }
                switch (AbstractC8195vw.C(c5731m402.C)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        c5731m402.k.offer(Integer.valueOf(this.O));
                        c5731m402.c();
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(AbstractC3830eU.s(c5731m402.C)));
                }
            case 3:
                EF1 ef1 = (EF1) this.P;
                int i4 = ef1.a0;
                int i5 = this.O;
                ef1.a0 = i5;
                if (i4 != i5) {
                    if (i5 != 3) {
                        if (i5 != 2 || (scheduledFuture = ef1.T) == null || !scheduledFuture.cancel(false) || (c5731m40 = ef1.B) == null) {
                            return;
                        }
                        EF1.q(c5731m40);
                        return;
                    }
                    if (ef1.x == null) {
                        ef1.t(false);
                        return;
                    }
                    ef1.U = true;
                    C0358Dl c0358Dl = ef1.n;
                    if (c0358Dl == null || c0358Dl.X) {
                        return;
                    }
                    ef1.r(c0358Dl, 4, null);
                    return;
                }
                return;
            default:
                ((HX2) this.P).b(this.O);
                return;
        }
    }
}
