package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.List;

/* loaded from: classes.dex */
public abstract class NM0 {
    public static final C0021Ae2 a = new C0021Ae2(C7294sK0.V);

    public static final void a(C8060vO0 c8060vO0, int i, List list, int i2, C5807mN0 c5807mN0, long j, String str, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i3, int i4) {
        to.d0(603190449);
        C9113zb1 c9113zb1 = C9113zb1.b;
        InterfaceC0543Ff0 interfaceC0543Ff02 = (i4 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? YG0.Z : interfaceC0543Ff0;
        int ordinal = (7 - c8060vO0.c(BU2.l(i, 0, c8060vO0.a - 1)).ordinal()) % 4;
        to.b0(-1306819675);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC6209nz0.a(0.0f);
            to.l0(Q);
        }
        C1569Pc c1569Pc = (C1569Pc) Q;
        Object k = AbstractC2628Zg2.k(-1306818191, to, false);
        if (k == c0767Hj0) {
            k = AbstractC5967n03.i(j);
            to.l0(k);
        }
        C2918aq1 c2918aq1 = (C2918aq1) k;
        Object k2 = AbstractC2628Zg2.k(-1306816309, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC5717m03.i(0);
            to.l0(k2);
        }
        C2663Zp1 c2663Zp1 = (C2663Zp1) k2;
        to.r(false);
        AbstractC6793qJ2.e(to, new AM0((Context) to.l(AndroidCompositionLocals_androidKt.b), null), C0589Fq2.a);
        AbstractC6793qJ2.e(to, new DM0(j, c5807mN0, c1569Pc, c2918aq1, c2663Zp1, null), Long.valueOf(j));
        C2945ax0 a2 = BX2.a(BX2.e(0, to, "ludo-glow"), 0.25f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(650, 0, null, 6), 2, 4), "ludo-glow-a", to, 29112, 0);
        InterfaceC0216Cb1 f = LZ2.f(a.e(d.d(c9113zb1, 1.0f), 1.0f), AbstractC6304oM1.b(14));
        to.b0(-1306784050);
        boolean z = (((i3 & 3670016) ^ 1572864) > 1048576 && to.g(str)) || (i3 & 1572864) == 1048576;
        Object Q2 = to.Q();
        if (z || Q2 == c0767Hj0) {
            Q2 = new J8(str, 25);
            to.l0(Q2);
        }
        to.r(false);
        InterfaceC0216Cb1 b = AbstractC6832qT1.b(f, false, (InterfaceC0543Ff0) Q2);
        I61 e = AbstractC5426kr.e(C7363sb1.O, false);
        int i5 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, b);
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
        YQ2.c(to, JO.f, e);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
            AbstractC4244g8.n(i5, to, i5, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        InterfaceC0216Cb1 e2 = a.e(d.d(c9113zb1, 1.0f), 1.0f);
        Object[] objArr = {list, Integer.valueOf(i2), Integer.valueOf(ordinal), c8060vO0};
        EM0 em0 = new EM0(list, i2, ordinal, c8060vO0, interfaceC0543Ff02, null);
        HA1 ha1 = AbstractC8372wd2.a;
        FY2.a(e2.k(new SuspendPointerInputElement(null, null, objArr, em0, 3)), new HM0(c8060vO0, j, c1569Pc, c5807mN0, i2, list, i, ordinal, c2918aq1, c2663Zp1, a2), to, 0);
        to.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new IM0(c8060vO0, i, list, i2, c5807mN0, j, str, c9113zb1, interfaceC0543Ff02, i3, i4);
        }
    }

    public static final void b(int i, long j, PM0 pm0, boolean z, String str, float f, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i2) {
        int i3;
        float f2;
        to.d0(-1936163373);
        if ((i2 & 14) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.f(j) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.g(pm0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= to.h(z) ? 2048 : 1024;
        }
        if ((i2 & 57344) == 0) {
            i3 |= to.g(str) ? 16384 : 8192;
        }
        int i4 = i3 | 196608;
        if ((3670016 & i2) == 0) {
            i4 |= to.i(interfaceC0439Ef0) ? 1048576 : 524288;
        }
        if ((2995931 & i4) == 599186 && to.F()) {
            to.V();
            f2 = f;
        } else {
            float f3 = 64;
            to.b0(1534132478);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6209nz0.a(0.0f);
                to.l0(Q);
            }
            C1569Pc c1569Pc = (C1569Pc) Q;
            Object k = AbstractC2628Zg2.k(1534133928, to, false);
            if (k == c0767Hj0) {
                k = AbstractC5717m03.i(i);
                to.l0(k);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k;
            Object k2 = AbstractC2628Zg2.k(1534135658, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC5967n03.i(j);
                to.l0(k2);
            }
            to.r(false);
            AbstractC6793qJ2.f(Long.valueOf(j), Integer.valueOf(i), new LM0(j, i, c1569Pc, (C2918aq1) k2, c2663Zp1, null), to);
            float floatValue = z ? ((Number) BX2.a(BX2.e(0, to, "dice"), 0.9f, 1.06f, AbstractC4833iT2.m(AbstractC4833iT2.q(700, 0, null, 6), 2, 4), "dice-p", to, 29112, 0).Q.getValue()).floatValue() : 1.0f;
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f4 = f3 * floatValue;
            int i5 = i4;
            InterfaceC0216Cb1 e = androidx.compose.foundation.a.e(LZ2.f(RX2.f(d.l(c9113zb1, f4), ((Number) c1569Pc.d()).floatValue() * 720.0f), AbstractC6304oM1.b(0.2f * f3)), z, null, null, interfaceC0439Ef0, 6);
            to.b0(1534177479);
            boolean z2 = (i5 & 57344) == 16384;
            Object Q2 = to.Q();
            if (z2 || Q2 == c0767Hj0) {
                Q2 = new J8(str, 26);
                to.l0(Q2);
            }
            to.r(false);
            InterfaceC0216Cb1 b = AbstractC6832qT1.b(e, false, (InterfaceC0543Ff0) Q2);
            I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            InterfaceC0216Cb1 l = d.l(c9113zb1, f4);
            to.b0(224970244);
            boolean z3 = (i5 & 896) == 256;
            Object Q3 = to.Q();
            if (z3 || Q3 == c0767Hj0) {
                Q3 = new C80(13, pm0, c2663Zp1);
                to.l0(Q3);
            }
            to.r(false);
            FY2.a(l, (InterfaceC0543Ff0) Q3, to, 0);
            to.r(true);
            f2 = f3;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new MM0(i, j, pm0, z, str, f2, interfaceC0439Ef0, i2);
        }
    }

    public static final void c(FM0 fm0, InterfaceC2712a10 interfaceC2712a10, float f, int i, int i2, long j) {
        float f2 = i;
        float f3 = i2;
        C7891ui1 c7891ui1 = (C7891ui1) fm0.j(Float.valueOf(f2), Float.valueOf(f3));
        C7891ui1 c7891ui12 = (C7891ui1) fm0.j(Float.valueOf(f2 + 1.0f), Float.valueOf(f3 + 1.0f));
        long j2 = c7891ui1.a;
        float e = C7891ui1.e(j2);
        long j3 = c7891ui12.a;
        long a2 = HO2.a(Math.min(e, C7891ui1.e(j3)), Math.min(C7891ui1.f(j2), C7891ui1.f(j3)));
        InterfaceC2712a10.b0(interfaceC2712a10, j, a2, KZ2.a(f, f), 0.0f, null, 120);
        InterfaceC2712a10.b0(interfaceC2712a10, ZK.b(0.35f, AbstractC5557lN0.b), a2, KZ2.a(f, f), 0.0f, new C2500Ya2(f * 0.03f, 0.0f, 0, 0, null, 30), 104);
    }

    public static final void d(InterfaceC2712a10 interfaceC2712a10, long j, float f, long j2) {
        C0526Fb a2 = TS2.a();
        for (int i = 0; i < 10; i++) {
            double d = ((i * 3.141592653589793d) / 5) - 1.5707963267948966d;
            double d2 = i % 2 == 0 ? f : 0.45f * f;
            float e = C7891ui1.e(j) + ((float) (Math.cos(d) * d2));
            float f2 = C7891ui1.f(j) + ((float) (Math.sin(d) * d2));
            if (i == 0) {
                a2.i(e, f2);
            } else {
                a2.h(e, f2);
            }
        }
        a2.e();
        InterfaceC2712a10.O(interfaceC2712a10, a2, j2, null, 60);
    }
}
