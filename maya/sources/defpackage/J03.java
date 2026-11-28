package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class J03 {
    public static final void a(int i, long j, TO to, InterfaceC0439Ef0 interfaceC0439Ef0, C1854Rv0 c1854Rv0, InterfaceC0216Cb1 interfaceC0216Cb1, String str, boolean z) {
        int i2;
        long j2;
        to.d0(-355947560);
        if ((i & 14) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(c1854Rv0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.h(z) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.f(j) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((374491 & i3) == 74898 && to.F()) {
            to.V();
        } else {
            if (z) {
                j2 = j;
            } else {
                C1589Ph.a.a();
                j2 = C1589Ph.c().r;
            }
            J92 a = AbstractC4605hZ1.a(j2, null, "tabTint", to, 384, 10);
            to.b0(383340880);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6454oy.b(to);
            }
            to.r(false);
            InterfaceC0216Cb1 k = interfaceC0216Cb1.k(d.b);
            C3356ca2 c3356ca2 = AbstractC9049zL1.a;
            InterfaceC0216Cb1 d = a.d(k, (C7121rd1) Q, AbstractC9049zL1.a(32, ZK.h, false), false, null, null, interfaceC0439Ef0, 28);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.e, C7363sb1.b0, to, 54);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            long j3 = ((ZK) a.getValue()).a;
            C9113zb1 c9113zb1 = C9113zb1.b;
            int i5 = i3 >> 3;
            AbstractC0699Gs0.a(c1854Rv0, str, d.l(c9113zb1, 22), j3, to, (i5 & 14) | 384 | (i5 & 112), 0);
            AbstractC8216w03.a(to, d.f(c9113zb1, 3));
            AbstractC2020Tk2.b(str, null, ((ZK) a.getValue()).a, 0L, null, z ? C3370ce0.T : C3370ce0.S, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, (i3 >> 6) & 14, 0, 65498);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6339oV0(interfaceC0216Cb1, c1854Rv0, str, z, j, interfaceC0439Ef0, i);
        }
    }

    public static final void b(String str, C6585pU0 c6585pU0, TO to, int i) {
        int i2;
        to.d0(-831971218);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c6585pU0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 12;
            InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(JZ2.g(d.f(androidx.compose.foundation.layout.a.p(XT2.c(d.d(c9113zb1, 1.0f)), f, 6, f, 10), 68), EnumC6528pG.P, 28), 8, 0.0f, 2);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AM1 am1 = AM1.a;
            InterfaceC0216Cb1 a = am1.a(true);
            C1854Rv0 c = AbstractC3082bU2.c();
            String g = p13.g(R.string.shell_common_home, to);
            boolean equals = str.equals("home");
            to.b0(1620443684);
            int i4 = i2 & 112;
            boolean z = i4 == 32;
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (z || Q == c0767Hj0) {
                Q = new C4475h3(6, c6585pU0);
                to.l0(Q);
            }
            to.r(false);
            c(0, to, (InterfaceC0439Ef0) Q, c, a, g, equals);
            InterfaceC0216Cb1 a2 = am1.a(true);
            C1854Rv0 c2 = AbstractC7835uU1.c();
            String g2 = p13.g(R.string.shell_home_tab_scan, to);
            boolean equals2 = str.equals("scanner");
            to.b0(1620448775);
            boolean z2 = i4 == 32;
            Object Q2 = to.Q();
            if (z2 || Q2 == c0767Hj0) {
                Q2 = new C4475h3(7, c6585pU0);
                to.l0(Q2);
            }
            to.r(false);
            c(0, to, (InterfaceC0439Ef0) Q2, c2, a2, g2, equals2);
            AbstractC8216w03.a(to, d.p(c9113zb1, 72));
            InterfaceC0216Cb1 a3 = am1.a(true);
            C1854Rv0 d = AbstractC3082bU2.d();
            String g3 = p13.g(R.string.shell_common_memories, to);
            boolean equals3 = str.equals("yaadein");
            to.b0(1620455367);
            boolean z3 = i4 == 32;
            Object Q3 = to.Q();
            if (z3 || Q3 == c0767Hj0) {
                Q3 = new C4475h3(8, c6585pU0);
                to.l0(Q3);
            }
            to.r(false);
            c(0, to, (InterfaceC0439Ef0) Q3, d, a3, g3, equals3);
            InterfaceC0216Cb1 a4 = am1.a(true);
            C1854Rv0 p = M03.p();
            String g4 = p13.g(R.string.shell_common_chat, to);
            boolean equals4 = str.equals("chat");
            to.b0(1620460388);
            boolean z4 = i4 == 32;
            Object Q4 = to.Q();
            if (z4 || Q4 == c0767Hj0) {
                Q4 = new C4475h3(9, c6585pU0);
                to.l0(Q4);
            }
            to.r(false);
            c(0, to, (InterfaceC0439Ef0) Q4, p, a4, g4, equals4);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(str, c6585pU0, i, 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [Cb1] */
    public static final void c(int i, TO to, InterfaceC0439Ef0 interfaceC0439Ef0, C1854Rv0 c1854Rv0, InterfaceC0216Cb1 interfaceC0216Cb1, String str, boolean z) {
        int i2;
        to.d0(2085718049);
        if ((i & 14) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(c1854Rv0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.h(z) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 k = interfaceC0216Cb1.k(d.b);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, k);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z2 = to.a instanceof InterfaceC1693Qh;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C9113zb1 g = z ? JZ2.g(c9113zb1, EnumC6528pG.R, 18) : c9113zb1;
            to.b0(1446485693);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6454oy.b(to);
            }
            to.r(false);
            InterfaceC0216Cb1 n2 = androidx.compose.foundation.layout.a.n(a.d(g, (C7121rd1) Q, null, false, null, null, interfaceC0439Ef0, 28), 8, 6);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, n2);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            long e2 = z ? EnumC6528pG.R.a().d : AbstractC2772aG.e();
            int i5 = i2 >> 3;
            AbstractC0699Gs0.a(c1854Rv0, str, d.l(c9113zb1, 22), e2, to, (i5 & 14) | 384 | (i5 & 112), 0);
            AbstractC2020Tk2.b(str, null, e2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, C6655pl2.a(C7562tO2.M(11.5f, C3370ce0.W, 0.3f), 0L, 0L, null, null, null, null, C7404sl2.c, null, 0, 0L, null, null, 16777087), to, (i2 >> 6) & 14, 3456, 53242);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8277wG(interfaceC0216Cb1, c1854Rv0, str, z, interfaceC0439Ef0, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x025a, code lost:
    
        if (r5 == r2) goto L86;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String str, long j, C6585pU0 c6585pU0, TO to, int i) {
        int i2;
        C0767Hj0 c0767Hj0;
        to.d0(817406492);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c6585pU0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            to.b0(1595832446);
            if (JZ2.i()) {
                b(str, c6585pU0, to, ((i2 >> 3) & 112) | (i2 & 14));
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C6589pV0(str, j, c6585pU0, i, 0);
                    return;
                }
                return;
            }
            to.r(false);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 f = d.f(d.d(c9113zb1, 1.0f), 64);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j2 = C1589Ph.c().g;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 b = a.b(f, j2, c2366Wt0);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, a);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 f2 = d.f(d.d(c9113zb1, 1.0f), 1);
            c1589Ph.a();
            int i4 = i2;
            AbstractC5426kr.a(a.b(f2, C1589Ph.c().j, c2366Wt0), to, 0);
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            InterfaceC0216Cb1 k = d.k(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true));
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g, C7363sb1.Y, to, 54);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, k);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, b2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AM1 am1 = AM1.a;
            InterfaceC0216Cb1 a2 = am1.a(true);
            C1854Rv0 c = AbstractC3082bU2.c();
            String g = p13.g(R.string.shell_common_home, to);
            boolean equals = str.equals("home");
            to.b0(-2071856092);
            int i6 = i4 & 896;
            boolean z2 = i6 == 256;
            Object Q = to.Q();
            C0767Hj0 c0767Hj02 = OO.a;
            if (z2 || Q == c0767Hj02) {
                Q = new C4475h3(10, c6585pU0);
                to.l0(Q);
            }
            to.r(false);
            int i7 = (i4 << 9) & 57344;
            a(i7, j, to, (InterfaceC0439Ef0) Q, c, a2, g, equals);
            InterfaceC0216Cb1 a3 = am1.a(true);
            C1854Rv0 c2 = AbstractC7835uU1.c();
            String g2 = p13.g(R.string.shell_home_tab_scan, to);
            boolean equals2 = str.equals("scanner");
            to.b0(-2071849721);
            boolean z3 = i6 == 256;
            Object Q2 = to.Q();
            if (z3 || Q2 == c0767Hj02) {
                Q2 = new C4475h3(11, c6585pU0);
                to.l0(Q2);
            }
            to.r(false);
            a(i7, j, to, (InterfaceC0439Ef0) Q2, c2, a3, g2, equals2);
            AbstractC8216w03.a(to, d.p(c9113zb1, 72));
            InterfaceC0216Cb1 a4 = am1.a(true);
            C1854Rv0 d2 = AbstractC3082bU2.d();
            String g3 = p13.g(R.string.shell_common_memories, to);
            boolean equals3 = str.equals("yaadein");
            to.b0(-2071840025);
            boolean z4 = i6 == 256;
            Object Q3 = to.Q();
            if (z4) {
                c0767Hj0 = c0767Hj02;
            } else {
                c0767Hj0 = c0767Hj02;
            }
            Q3 = new C4475h3(12, c6585pU0);
            to.l0(Q3);
            to.r(false);
            a(i7, j, to, (InterfaceC0439Ef0) Q3, d2, a4, g3, equals3);
            InterfaceC0216Cb1 a5 = am1.a(true);
            C1854Rv0 p = M03.p();
            String g4 = p13.g(R.string.shell_common_chat, to);
            boolean equals4 = str.equals("chat");
            to.b0(-2071833724);
            boolean z5 = i6 == 256;
            Object Q4 = to.Q();
            if (z5 || Q4 == c0767Hj0) {
                Q4 = new C4475h3(13, c6585pU0);
                to.l0(Q4);
            }
            to.r(false);
            a(i7, j, to, (InterfaceC0439Ef0) Q4, p, a5, g4, equals4);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C6589pV0(str, j, c6585pU0, i, 1);
        }
    }

    public static float e(String str, String str2, String str3) {
        Locale locale = Locale.ROOT;
        String lowerCase = str3.toLowerCase(locale);
        String lowerCase2 = str.toLowerCase(locale);
        if (lowerCase2.equals(lowerCase)) {
            return 1.0f;
        }
        List d0 = AbstractC1564Pa2.d0(lowerCase2, new char[]{' '}, 0, 6);
        if (!d0.isEmpty()) {
            Iterator it = d0.iterator();
            while (it.hasNext()) {
                if (TX2.b((String) it.next(), lowerCase)) {
                    return 0.95f;
                }
            }
        }
        if (AbstractC2396Xa2.u(lowerCase2, lowerCase, false)) {
            return 0.9f;
        }
        Locale locale2 = Locale.ROOT;
        if (AbstractC2396Xa2.u(str2.toLowerCase(locale2), lowerCase, false)) {
            return 0.9f;
        }
        String lowerCase3 = str2.toLowerCase(locale2);
        if (!AbstractC1564Pa2.x(AbstractC1564Pa2.l0(lowerCase3, '@', lowerCase3), lowerCase, false) || lowerCase.length() < 3) {
            return AbstractC8824yR2.l(new WW(str3, 8), str);
        }
        return 0.8f;
    }
}
