package defpackage;

import androidx.compose.foundation.layout.d;
import java.util.Arrays;
import java.util.Set;

/* renamed from: Ga, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0626Ga extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0626Ga(long j, Object obj, int i) {
        super(2);
        this.O = i;
        this.P = j;
        this.Q = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        double e;
        double f;
        Object obj3;
        boolean z;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    long j = this.P;
                    if (j != 9205357640488583168L) {
                        to.b0(1828881000);
                        InterfaceC0216Cb1 k = d.k((InterfaceC0216Cb1) this.Q, OZ.b(j), OZ.a(j), 0.0f, 0.0f, 12);
                        I61 e2 = AbstractC5426kr.e(C7363sb1.P, false);
                        int i = to.P;
                        InterfaceC3431ct1 n = to.n();
                        InterfaceC0216Cb1 h = CP0.h(to, k);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo0 = JO.b;
                        if (!(to.a instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo0);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, JO.f, e2);
                        YQ2.c(to, JO.e, n);
                        C6060nO c6060nO = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                            AbstractC4244g8.n(i, to, i, c6060nO);
                        }
                        YQ2.c(to, JO.d, h);
                        AbstractC1042Ka.b(null, to, 0, 1);
                        to.r(true);
                        to.r(false);
                    } else {
                        to.b0(1829217412);
                        AbstractC1042Ka.b((InterfaceC0216Cb1) this.Q, to, 0, 0);
                        to.r(false);
                    }
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.a(C6655pl2.a(C7562tO2.M(15.0f, C3370ce0.W, 0.0f), this.P, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), AbstractC1416Np2.o(-348911399, to2, new K8((InterfaceC1063Kf0) this.Q)), to2, 48);
                }
                return C0589Fq2.a;
            case 2:
                float floatValue = ((Number) obj).floatValue();
                long longValue = ((Number) obj2).longValue();
                long longValue2 = ((Number) ((C7416so2) this.Q).l.a()).longValue();
                C0689Gp2 c = ((C7416so2) this.Q).u.c();
                long longValue3 = ((Number) ((C7416so2) this.Q).m.a()).longValue();
                long longValue4 = ((Number) ((C7416so2) this.Q).o.a()).longValue();
                long max = Math.max(longValue3, c.d);
                long f2 = BU2.f(longValue2, 1L);
                double d = f2 / 700;
                float f3 = c.e;
                float f4 = c.a;
                float k2 = BU2.k(f3, 1.0E-6f, f4);
                if (floatValue >= f4) {
                    e = c.b;
                } else {
                    if (floatValue >= k2) {
                        f = BU2.f(longValue4, f2);
                        long m = BU2.m((long) f, 250L, max);
                        C0481Ep2 c0481Ep2 = (C0481Ep2) ((C7416so2) this.Q).v.a();
                        long min = (c0481Ep2.a || floatValue < Math.max(c0481Ep2.b, ((C7416so2) this.Q).u.c().a)) ? m : Math.min(m, BU2.m(c0481Ep2.c, 250L, 800L));
                        C7416so2 c7416so2 = (C7416so2) this.Q;
                        obj3 = c7416so2.i0;
                        long j2 = this.P;
                        synchronized (obj3) {
                            z = j2 == c7416so2.j0;
                            if (z) {
                                long max2 = floatValue >= c7416so2.u.c().a ? min : Math.max(min, c7416so2.o0);
                                c7416so2.N.c(max2);
                                c7416so2.l0 = max2;
                            }
                        }
                        if (z) {
                            C7416so2 c7416so22 = (C7416so2) this.Q;
                            String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(floatValue)}, 1));
                            String str = min < m ? " early=true" : "";
                            StringBuilder n2 = AbstractC8195vw.n("p=", format, " took_ms=", longValue);
                            n2.append(str);
                            c7416so22.k0 = n2.toString();
                        }
                        return C0589Fq2.a;
                    }
                    long j3 = c.c;
                    e = ((max - j3) * (1.0d - (BU2.e(floatValue, 0.0f) / k2))) + j3;
                }
                f = e * d;
                long m2 = BU2.m((long) f, 250L, max);
                C0481Ep2 c0481Ep22 = (C0481Ep2) ((C7416so2) this.Q).v.a();
                if (c0481Ep22.a) {
                }
                C7416so2 c7416so23 = (C7416so2) this.Q;
                obj3 = c7416so23.i0;
                long j22 = this.P;
                synchronized (obj3) {
                }
            default:
                C5461kz2 c5461kz2 = (C5461kz2) obj;
                ((Number) obj2).longValue();
                Set set = C5711lz2.a;
                long j4 = c5461kz2.u;
                long j5 = this.P;
                ((QG1) this.Q).N = j4 != j5;
                return C5461kz2.a(c5461kz2, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, j5, 0, 0L, 0L, 0L, null, 0L, 0L, 267386879);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0626Ga(Object obj, long j, int i) {
        super(2);
        this.O = i;
        this.Q = obj;
        this.P = j;
    }
}
