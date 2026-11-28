package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class LZ2 {
    public static final void a(String str, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1854927297);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().p;
            C6655pl2 B = C1779Rc1.B();
            InterfaceC0216Cb1 f = f(C9113zb1.b, AbstractC6304oM1.b(10));
            c1589Ph.a();
            InterfaceC0216Cb1 b = a.b(f, C1589Ph.c().i, PO2.a);
            to.b0(-2101536943);
            boolean z = (i3 & 112) == 32;
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new D4(interfaceC0439Ef0, 18);
                to.l0(Q);
            }
            to.r(false);
            AbstractC2020Tk2.b(str, androidx.compose.foundation.layout.a.n(a.e(b, false, null, null, (InterfaceC0439Ef0) Q, 7), 12, 7), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, i3 & 14, 0, 65528);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C9080zT0(str, interfaceC0439Ef0, i, 4);
        }
    }

    public static final void b(int i, TO to) {
        to.d0(2101441185);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(652627088);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = B02.g.i(context);
                to.l0(Q);
            }
            B02 b02 = (B02) Q;
            to.r(false);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q2).N;
            to.b0(652630446);
            Object Q3 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q3 == c0767Hj0) {
                Q3 = AbstractC6217o03.g(b02.a(), c7562tO2);
                to.l0(Q3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q3;
            Object k = AbstractC2628Zg2.k(652632355, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(H30.N, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(652634961, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(652637065, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(652642353, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(652644488, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(652646225, to, false);
            if (k6 == c0767Hj0) {
                k6 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k6);
            }
            to.r(false);
            AS as = (AS) interfaceC7329sT;
            AbstractC6793qJ2.e(to, new F02(as, interfaceC1367Nd16, interfaceC1367Nd13, b02, interfaceC1367Nd12, interfaceC1367Nd14, interfaceC1367Nd1, null), C0589Fq2.a);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-2146404373, to, new I02(interfaceC1367Nd1, b02, interfaceC1367Nd16, interfaceC1367Nd14, interfaceC1367Nd13, interfaceC1367Nd12, (InterfaceC1367Nd1) k6, as, interfaceC1367Nd15)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 13);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a3, code lost:
    
        if (defpackage.TX2.b(r39.Q(), java.lang.Integer.valueOf(r11)) == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(C6965r02 c6965r02, C8036vI0 c8036vI0, GR0 gr0, TO to, int i) {
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        to.d0(-869222836);
        if ((i & 14) == 0) {
            i2 = (to.g(c6965r02) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c8036vI0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(gr0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O) {
                i3 = i2;
            } else {
                i3 = i2;
            }
            AbstractC4244g8.n(i6, to, i6, c6060nO3);
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i7 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
            int i8 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b2);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            String str = c6965r02.a;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            int i9 = i3;
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
            float f = 8;
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            if (TX2.b(c6965r02.d, "store")) {
                i4 = 1318268322;
                i5 = R.string.settings_safety_skills_badge_store;
                z = false;
            } else {
                z = false;
                i4 = 1318271043;
                i5 = R.string.settings_safety_skills_badge_custom;
            }
            String f2 = AT0.f(to, i4, i5, to, z);
            c1589Ph.a();
            long j = C1589Ph.c().q;
            C6655pl2 D = C1779Rc1.D();
            float f3 = 6;
            InterfaceC0216Cb1 f4 = f(c9113zb1, AbstractC6304oM1.b(f3));
            c1589Ph.a();
            AbstractC2020Tk2.b(f2, androidx.compose.foundation.layout.a.n(a.b(f4, C1589Ph.c().i, PO2.a), f3, 2), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, 0, 0, 65528);
            to.r(true);
            c1589Ph.a();
            AbstractC2020Tk2.b(c6965r02.b, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            to.r(true);
            c1589Ph.a();
            AbstractC6028nG.h(c6965r02.f, c8036vI0, null, null, false, AbstractC5285kH2.e(0L, C1589Ph.c().l, 0L, 0L, 0L, 0L, to, 65533), null, to, i9 & 112, 92);
            AbstractC8216w03.a(to, d.p(c9113zb1, f3));
            c1589Ph.a();
            long j2 = C1589Ph.c().q;
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            InterfaceC0216Cb1 f5 = f(c9113zb1, AbstractC6304oM1.b(f));
            to.b0(-188506665);
            boolean z3 = (i9 & 896) == 256;
            Object Q = to.Q();
            if (z3 || Q == OO.a) {
                Q = new D4(gr0, 17);
                to.l0(Q);
            }
            to.r(false);
            AbstractC2020Tk2.b("", androidx.compose.foundation.layout.a.m(a.e(f5, false, null, null, (InterfaceC0439Ef0) Q, 7), f3), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 6, 0, 65528);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(c6965r02, c8036vI0, gr0, i, 16);
        }
    }

    public static final void d(TB tb, EnumC7360sa2 enumC7360sa2, C6468p1 c6468p1, TO to, int i) {
        int i2;
        boolean z;
        to.d0(-64278055);
        if ((i & 14) == 0) {
            i2 = (to.g(tb) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(enumC7360sa2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c6468p1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(tb.a, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
            c1589Ph.a();
            AbstractC2020Tk2.b(tb.b, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, 8));
            int ordinal = enumC7360sa2.ordinal();
            if (ordinal == 0) {
                to.b0(342547006);
                a(p13.g(R.string.settings_safety_skills_install, to), c6468p1, to, (i3 >> 3) & 112);
                to.r(false);
            } else if (ordinal == 1) {
                to.b0(342557448);
                c1589Ph.a();
                AbstractC2020Tk2.b("", null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, 6, 0, 65530);
                to.r(false);
            } else if (ordinal == 2) {
                to.b0(342550589);
                a(p13.g(R.string.settings_safety_skills_update, to), c6468p1, to, (i3 >> 3) & 112);
                to.r(false);
            } else if (ordinal != 3) {
                to.b0(2029410034);
                to.r(false);
                z = true;
                to.r(z);
            } else {
                to.b0(342554069);
                c1589Ph.a();
                AbstractC2020Tk2.b("…", null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 6, 0, 65530);
                to.r(false);
            }
            z = true;
            to.r(z);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(tb, enumC7360sa2, c6468p1, i, 17);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0080, code lost:
    
        if (r8 >= 60000) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0091, code lost:
    
        if (r8 >= 60000) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int e(int i, String str, long j, boolean z, boolean z2) {
        if (z) {
            return 1;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (i == 1008 && z2 && AbstractC1564Pa2.x(lowerCase, "requested entity was not found", false)) {
            return 7;
        }
        if (AbstractC1564Pa2.x(lowerCase, "maximum concurrent", false) || AbstractC1564Pa2.x(lowerCase, "concurrent session", false)) {
            return 4;
        }
        if (AbstractC1564Pa2.x(lowerCase, "quota", false) || AbstractC1564Pa2.x(lowerCase, "resource_exhausted", false) || AbstractC1564Pa2.x(lowerCase, "rate limit", false) || AbstractC1564Pa2.x(lowerCase, "exhausted", false) || AbstractC1564Pa2.x(lowerCase, "billing", false)) {
            return 5;
        }
        if (i == 1008 && (AbstractC1564Pa2.x(lowerCase, "operation was aborted", false) || AbstractC1564Pa2.x(lowerCase, "client inactivity", false))) {
            return j >= 60000 ? 2 : 3;
        }
        if (i != 1000) {
            if (i == 1007 || i == 1008) {
                return 6;
            }
        } else if (lowerCase.equals("client closing")) {
            return 1;
        }
    }

    public static final InterfaceC0216Cb1 f(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1) {
        return androidx.compose.ui.graphics.a.b(interfaceC0216Cb1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, interfaceC5352kY1, true, 124927);
    }

    public static final InterfaceC0216Cb1 g(InterfaceC0216Cb1 interfaceC0216Cb1) {
        return androidx.compose.ui.graphics.a.b(interfaceC0216Cb1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 126975);
    }

    public static int h(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (AbstractC1564Pa2.x(lowerCase, "api key not valid", false) || AbstractC1564Pa2.x(lowerCase, "api key expired", false) || AbstractC1564Pa2.x(lowerCase, "invalid api key", false)) {
            return 1;
        }
        if (AbstractC1564Pa2.x(lowerCase, "denied access", false) || AbstractC1564Pa2.x(lowerCase, "permission_denied", false) || (AbstractC1564Pa2.x(lowerCase, "consumer", false) && (AbstractC1564Pa2.x(lowerCase, "disabled", false) || AbstractC1564Pa2.x(lowerCase, "suspended", false)))) {
            return 3;
        }
        return (AbstractC1564Pa2.x(lowerCase, "authentication credentials", false) || AbstractC1564Pa2.x(lowerCase, "unregistered callers", false) || AbstractC1564Pa2.x(lowerCase, "unauthenticated", false)) ? 2 : 4;
    }

    public static long i(int i, int i2, boolean z) {
        DE1.N.getClass();
        long j = DE1.O.j(0L, 1001L);
        if (i2 == 2 || i2 == 7) {
            return 0L;
        }
        long j2 = i2 == 4 ? 5000L : 1000L;
        if (i < 1) {
            i = 1;
        }
        int i3 = i - 1;
        if (i3 > 20) {
            i3 = 20;
        }
        long j3 = j2 << i3;
        long j4 = z ? 15000L : 60000L;
        if (j3 > j4 || j3 < 0) {
            j3 = j4;
        }
        return j3 + BU2.m(j, 0L, 1000L);
    }
}
