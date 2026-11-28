package defpackage;

import androidx.compose.foundation.layout.a;

/* renamed from: Nt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1429Nt {
    public static final C9169zp1 a;
    public static final C9169zp1 b;
    public static final float c;
    public static final float d;

    static {
        float f = 24;
        float f2 = 8;
        a = new C9169zp1(f, f2, f, f2);
        float f3 = 16;
        a.c(f3, f2, f, f2);
        float f4 = 12;
        b = new C9169zp1(f4, f2, f4, f2);
        a.c(f4, f2, f3, f2);
        c = 58;
        d = 40;
        float f5 = AbstractC1978Ta0.a;
    }

    public static C1325Mt a(long j, long j2, long j3, long j4, TO to, int i) {
        return c((C4547hL) to.l(AbstractC4798iL.a)).a(j, (i & 2) != 0 ? ZK.h : j2, (i & 4) != 0 ? ZK.h : j3, (i & 8) != 0 ? ZK.h : j4);
    }

    public static C1845Rt b() {
        return new C1845Rt(AbstractC1978Ta0.a, AbstractC1978Ta0.i, AbstractC1978Ta0.f, AbstractC1978Ta0.g, AbstractC1978Ta0.d);
    }

    public static C1325Mt c(C4547hL c4547hL) {
        C1325Mt c1325Mt = c4547hL.K;
        if (c1325Mt != null) {
            return c1325Mt;
        }
        float f = AbstractC1978Ta0.a;
        C1325Mt c1325Mt2 = new C1325Mt(AbstractC4798iL.c(c4547hL, 26), AbstractC4798iL.c(c4547hL, AbstractC1978Ta0.h), ZK.b(0.12f, AbstractC4798iL.c(c4547hL, AbstractC1978Ta0.c)), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, AbstractC1978Ta0.e)));
        c4547hL.K = c1325Mt2;
        return c1325Mt2;
    }

    public static C1325Mt d(C4547hL c4547hL) {
        C1325Mt c1325Mt = c4547hL.L;
        if (c1325Mt != null) {
            return c1325Mt;
        }
        long j = ZK.g;
        float f = AbstractC4414go1.a;
        C1325Mt c1325Mt2 = new C1325Mt(j, AbstractC4798iL.c(c4547hL, 26), j, ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)));
        c4547hL.L = c1325Mt2;
        return c1325Mt2;
    }

    public static C1325Mt e(long j, long j2, TO to, int i) {
        long j3 = ZK.h;
        return d((C4547hL) to.l(AbstractC4798iL.a)).a(j3, j, j3, (i & 8) != 0 ? j3 : j2);
    }
}
