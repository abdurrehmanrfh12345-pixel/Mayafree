package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: ol2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6405ol2 extends AbstractC0112Bb1 implements OD0, Z00, InterfaceC7081rT1 {
    public String a0;
    public C6655pl2 b0;
    public InterfaceC0119Bd0 c0;
    public int d0;
    public boolean e0;
    public int f0;
    public int g0;
    public InterfaceC4296gL h0;
    public Map i0;
    public C2247Vp1 j0;
    public C6155nl2 k0;
    public C5905ml2 l0;

    @Override // defpackage.InterfaceC7081rT1
    public final void N(C6332oT1 c6332oT1) {
        C6155nl2 c6155nl2 = this.k0;
        if (c6155nl2 == null) {
            c6155nl2 = new C6155nl2(this, 0);
            this.k0 = c6155nl2;
        }
        C9119zd c9119zd = new C9119zd(6, this.a0, null);
        WA0[] wa0Arr = AbstractC9081zT1.a;
        c6332oT1.f(C8581xT1.u, Collections.singletonList(c9119zd));
        C5905ml2 c5905ml2 = this.l0;
        if (c5905ml2 != null) {
            boolean z = c5905ml2.c;
            AT1 at1 = C8581xT1.w;
            WA0[] wa0Arr2 = AbstractC9081zT1.a;
            WA0 wa0 = wa0Arr2[15];
            at1.a(c6332oT1, Boolean.valueOf(z));
            C9119zd c9119zd2 = new C9119zd(6, c5905ml2.b, null);
            AT1 at12 = C8581xT1.v;
            WA0 wa02 = wa0Arr2[14];
            at12.a(c6332oT1, c9119zd2);
        }
        c6332oT1.f(AbstractC6082nT1.j, new I0(null, new C6155nl2(this, 1)));
        c6332oT1.f(AbstractC6082nT1.k, new I0(null, new C6155nl2(this, 2)));
        c6332oT1.f(AbstractC6082nT1.l, new I0(null, new C5776mF1(this, 26)));
        AbstractC9081zT1.c(c6332oT1, c6155nl2);
    }

    public final C2247Vp1 Q0() {
        if (this.j0 == null) {
            this.j0 = new C2247Vp1(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0);
        }
        return this.j0;
    }

    public final C2247Vp1 R0(PW pw) {
        C2247Vp1 c2247Vp1;
        C5905ml2 c5905ml2 = this.l0;
        if (c5905ml2 != null && c5905ml2.c && (c2247Vp1 = c5905ml2.d) != null) {
            c2247Vp1.c(pw);
            return c2247Vp1;
        }
        C2247Vp1 Q0 = Q0();
        Q0.c(pw);
        return Q0;
    }

    @Override // defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return AbstractC5297kK2.a(R0(interfaceC5459kz0).d(interfaceC5459kz0.getLayoutDirection()).c());
    }

    @Override // defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return AbstractC5297kK2.a(R0(interfaceC5459kz0).d(interfaceC5459kz0.getLayoutDirection()).a());
    }

    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        if (this.Z) {
            C2247Vp1 R0 = R0(wd0);
            C0006Ab c0006Ab = R0.j;
            if (c0006Ab == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.j0 + ", textSubstitution=" + this.l0 + ')').toString());
            }
            InterfaceC2489Xy t = wd0.N.O.t();
            boolean z = R0.k;
            if (z) {
                long j = R0.l;
                t.o();
                t.e(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                C7494t72 c7494t72 = this.b0.a;
                C2224Vj2 c2224Vj2 = c7494t72.m;
                if (c2224Vj2 == null) {
                    c2224Vj2 = C2224Vj2.b;
                }
                C2224Vj2 c2224Vj22 = c2224Vj2;
                C4601hY1 c4601hY1 = c7494t72.n;
                if (c4601hY1 == null) {
                    c4601hY1 = C4601hY1.d;
                }
                C4601hY1 c4601hY12 = c4601hY1;
                AbstractC3213c10 abstractC3213c10 = c7494t72.p;
                if (abstractC3213c10 == null) {
                    abstractC3213c10 = C1770Ra0.a;
                }
                AbstractC3213c10 abstractC3213c102 = abstractC3213c10;
                AbstractC1321Ms b = c7494t72.a.b();
                if (b != null) {
                    c0006Ab.g(t, b, this.b0.a.a.c(), c4601hY12, c2224Vj22, abstractC3213c102, 3);
                } else {
                    InterfaceC4296gL interfaceC4296gL = this.h0;
                    long a = interfaceC4296gL != null ? interfaceC4296gL.a() : ZK.h;
                    if (a == 16) {
                        a = this.b0.b() != 16 ? this.b0.b() : ZK.b;
                    }
                    c0006Ab.f(t, a, c4601hY12, c2224Vj22, abstractC3213c102, 3);
                }
                if (z) {
                    t.k();
                }
            } catch (Throwable th) {
                if (z) {
                    t.k();
                }
                throw th;
            }
        }
    }

    @Override // defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return R0(interfaceC5459kz0).a(i, interfaceC5459kz0.getLayoutDirection());
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        long j2;
        boolean z;
        InterfaceC2143Up1 interfaceC2143Up1;
        C2247Vp1 R0 = R0(k61);
        HD0 layoutDirection = k61.getLayoutDirection();
        if (R0.g > 1) {
            W91 d = AbstractC4793iJ2.d(R0.m, layoutDirection, R0.b, R0.i, R0.c);
            R0.m = d;
            j2 = d.a(R0.g, j);
        } else {
            j2 = j;
        }
        C0006Ab c0006Ab = R0.j;
        if (c0006Ab == null || (interfaceC2143Up1 = R0.n) == null || interfaceC2143Up1.b() || layoutDirection != R0.o || (!JQ.c(j2, R0.p) && (JQ.i(j2) != JQ.i(R0.p) || JQ.h(j2) < c0006Ab.b() || c0006Ab.d.d))) {
            C0006Ab b = R0.b(j2, layoutDirection);
            R0.p = j2;
            long f = I03.f(j2, OX2.a(AbstractC5297kK2.a(b.d()), AbstractC5297kK2.a(b.b())));
            R0.l = f;
            R0.k = !EO2.a(R0.d, 3) && (((float) ((int) (f >> 32))) < b.d() || ((float) ((int) (f & 4294967295L))) < b.b());
            R0.j = b;
            z = true;
        } else {
            if (!JQ.c(j2, R0.p)) {
                C0006Ab c0006Ab2 = R0.j;
                long f2 = I03.f(j2, OX2.a(AbstractC5297kK2.a(Math.min(c0006Ab2.a.i.b(), c0006Ab2.d())), AbstractC5297kK2.a(c0006Ab2.b())));
                R0.l = f2;
                R0.k = !EO2.a(R0.d, 3) && (((float) ((int) (f2 >> 32))) < c0006Ab2.d() || ((float) ((int) (f2 & 4294967295L))) < c0006Ab2.b());
                R0.p = j2;
            }
            z = false;
        }
        InterfaceC2143Up1 interfaceC2143Up12 = R0.n;
        if (interfaceC2143Up12 != null) {
            interfaceC2143Up12.b();
        }
        C0006Ab c0006Ab3 = R0.j;
        long j3 = R0.l;
        if (z) {
            AbstractC4793iJ2.e(this, 2).f1();
            Map map = this.i0;
            if (map == null) {
                map = new LinkedHashMap(2);
            }
            map.put(S8.a, Integer.valueOf(Math.round(c0006Ab3.d.d(0))));
            C0683Go0 c0683Go0 = S8.b;
            C2124Uk2 c2124Uk2 = c0006Ab3.d;
            map.put(c0683Go0, Integer.valueOf(Math.round(c2124Uk2.d(c2124Uk2.g - 1))));
            this.i0 = map;
        }
        int i = (int) (j3 >> 32);
        int i2 = (int) (j3 & 4294967295L);
        int min = Math.min(i, 262142);
        int i3 = Reader.READ_DONE;
        int min2 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i, 262142);
        int d2 = I03.d(min2 == Integer.MAX_VALUE ? min : min2);
        if (i2 != Integer.MAX_VALUE) {
            i3 = Math.min(d2, i2);
        }
        return k61.o(i, i2, this.i0, new C2189Vb(f61.b(I03.a(min, min2, Math.min(d2, i2), i3)), 13));
    }

    @Override // defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return R0(interfaceC5459kz0).a(i, interfaceC5459kz0.getLayoutDirection());
    }
}
