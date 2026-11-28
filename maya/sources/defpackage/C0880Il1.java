package defpackage;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* renamed from: Il1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0880Il1 extends AY1 {
    public final /* synthetic */ int d = 0;

    public /* synthetic */ C0880Il1(Class cls) {
        super(cls);
    }

    @Override // defpackage.AY1
    public final AbstractC5277kF2 c() {
        switch (this.d) {
            case 0:
                return new AbstractC5277kF2((UUID) this.a, (C5777mF2) this.b, (Set) this.c);
            default:
                C5777mF2 c5777mF2 = (C5777mF2) this.b;
                if (!c5777mF2.q) {
                    return new AbstractC5277kF2((UUID) this.a, c5777mF2, (Set) this.c);
                }
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited".toString());
        }
    }

    public C0880Il1(Class cls, long j, TimeUnit timeUnit) {
        super(cls);
        C5777mF2 c5777mF2 = (C5777mF2) this.b;
        long millis = timeUnit.toMillis(j);
        c5777mF2.getClass();
        if (millis < 900000) {
            C7363sb1.m().getClass();
        }
        long f = BU2.f(millis, 900000L);
        long f2 = BU2.f(millis, 900000L);
        if (f < 900000) {
            C7363sb1.m().getClass();
        }
        c5777mF2.h = BU2.f(f, 900000L);
        if (f2 < 300000) {
            C7363sb1.m().getClass();
        }
        if (f2 > c5777mF2.h) {
            C7363sb1.m().getClass();
        }
        c5777mF2.i = BU2.m(f2, 300000L, c5777mF2.h);
    }
}
