package defpackage;

import androidx.compose.foundation.gestures.a;

/* loaded from: classes.dex */
public final class FQ1 {
    public InterfaceC8069vQ1 a;
    public InterfaceC1307Mo1 b;
    public GV c;
    public EnumC2135Un1 d;
    public boolean e;
    public C1583Pf1 f;
    public int g = 1;
    public ZP1 h = a.a;
    public final CQ1 i = new CQ1(this);
    public final C6428or1 j = new C6428or1(this, 17);

    public FQ1(InterfaceC8069vQ1 interfaceC8069vQ1, InterfaceC1307Mo1 interfaceC1307Mo1, GV gv, EnumC2135Un1 enumC2135Un1, boolean z, C1583Pf1 c1583Pf1) {
        this.a = interfaceC8069vQ1;
        this.b = interfaceC1307Mo1;
        this.c = gv;
        this.d = enumC2135Un1;
        this.e = z;
        this.f = c1583Pf1;
    }

    public static final long a(FQ1 fq1, ZP1 zp1, long j, int i) {
        long j2;
        C1895Sf1 c1895Sf1 = fq1.f.a;
        C1895Sf1 c1895Sf12 = null;
        C1895Sf1 c1895Sf13 = (c1895Sf1 == null || !c1895Sf1.Z) ? null : (C1895Sf1) RP2.c(c1895Sf1);
        long j3 = 0;
        long s0 = c1895Sf13 != null ? c1895Sf13.s0(i, j) : 0L;
        long h = C7891ui1.h(j, s0);
        long d = fq1.d(fq1.g(zp1.a(fq1.f(fq1.d(C7891ui1.a(h, 0.0f, fq1.d == EnumC2135Un1.O ? 1 : 2))))));
        long h2 = C7891ui1.h(h, d);
        C1895Sf1 c1895Sf14 = fq1.f.a;
        if (c1895Sf14 != null && c1895Sf14.Z) {
            c1895Sf12 = (C1895Sf1) RP2.c(c1895Sf14);
        }
        C1895Sf1 c1895Sf15 = c1895Sf12;
        if (c1895Sf15 != null) {
            j2 = d;
            j3 = c1895Sf15.Q(i, d, h2);
        } else {
            j2 = d;
        }
        return C7891ui1.i(C7891ui1.i(s0, j2), j3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object, TG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, CS cs) {
        C9069zQ1 c9069zQ1;
        int i;
        TG1 tg1;
        if (cs instanceof C9069zQ1) {
            c9069zQ1 = (C9069zQ1) cs;
            int i2 = c9069zQ1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9069zQ1.T = i2 - Integer.MIN_VALUE;
                Object obj = c9069zQ1.R;
                Object obj2 = EnumC7579tT.N;
                i = c9069zQ1.T;
                if (i != 0) {
                    LX2.c(obj);
                    ?? obj3 = new Object();
                    obj3.N = j;
                    EnumC2407Xd1 enumC2407Xd1 = EnumC2407Xd1.N;
                    InterfaceC0959Jf0 bq1 = new BQ1(this, obj3, j, null);
                    c9069zQ1.Q = obj3;
                    c9069zQ1.T = 1;
                    if (e(enumC2407Xd1, bq1, c9069zQ1) == obj2) {
                        return obj2;
                    }
                    tg1 = obj3;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    tg1 = c9069zQ1.Q;
                    LX2.c(obj);
                }
                return new C1224Lt2(tg1.N);
            }
        }
        c9069zQ1 = new C9069zQ1(this, cs);
        Object obj4 = c9069zQ1.R;
        Object obj22 = EnumC7579tT.N;
        i = c9069zQ1.T;
        if (i != 0) {
        }
        return new C1224Lt2(tg1.N);
    }

    public final float c(float f) {
        return this.e ? f * (-1) : f;
    }

    public final long d(long j) {
        return this.e ? C7891ui1.j(-1.0f, j) : j;
    }

    public final Object e(EnumC2407Xd1 enumC2407Xd1, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        Object e = this.a.e(enumC2407Xd1, new EQ1(this, interfaceC0959Jf0, null), cs);
        return e == EnumC7579tT.N ? e : C0589Fq2.a;
    }

    public final float f(long j) {
        return this.d == EnumC2135Un1.O ? C7891ui1.e(j) : C7891ui1.f(j);
    }

    public final long g(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        return this.d == EnumC2135Un1.O ? HO2.a(f, 0.0f) : HO2.a(0.0f, f);
    }
}
