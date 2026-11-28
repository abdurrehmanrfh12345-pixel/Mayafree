package defpackage;

import android.content.Context;
import android.util.Base64;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public abstract class YO2 {
    public static final int[] a = {63, 145, 34, 122, 196, 8, 94, 179, 17, 215, 108, 154, 64, 226, 133, 29};
    public static C1854Rv0 b;
    public static C1854Rv0 c;

    public static final void a(long j, TO to, int i) {
        int i2;
        to.d0(-1352596946);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            AbstractC5426kr.a(a.b(d.m(C9113zb1.b, 16, 32), j, PO2.a), to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new KC(j, i, 8);
        }
    }

    public static final void b(int i, TO to) {
        to.d0(-585588587);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1943561121, to, new C6718q1((Context) to.l(AndroidCompositionLocals_androidKt.b), 13)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 20);
        }
    }

    public static final void c(String str, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-3545043);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C5802mM o = AbstractC1416Np2.o(-99256738, to, new C4909in(str, 24));
            float f = AbstractC2186Va0.a;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().k;
            long j2 = ZK.d;
            c1589Ph.a();
            long j3 = C1589Ph.c().i;
            c1589Ph.a();
            int i4 = i3 >> 3;
            AbstractC6028nG.d(z, interfaceC0439Ef0, o, null, false, null, null, null, AbstractC2186Va0.a(j3, C1589Ph.c().q, j, j2, to, 3452), null, null, null, to, (i4 & 14) | 384 | (i4 & 112), 0, 3832);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3313cQ(str, z, interfaceC0439Ef0, i, 4);
        }
    }

    public static final void d(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, C5802mM c5802mM, TO to, int i) {
        int i2;
        long j;
        InterfaceC0216Cb1 b2;
        to.d0(1530301105);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 l = d.l(c9113zb1, 68);
            if (JZ2.i()) {
                b2 = JZ2.g(c9113zb1, z ? EnumC6528pG.R : EnumC6528pG.Q, 20);
            } else {
                InterfaceC0216Cb1 f = LZ2.f(c9113zb1, AbstractC6304oM1.b(20));
                if (z) {
                    C1589Ph.a.a();
                    j = ZK.b(0.25f, C1589Ph.c().k);
                } else {
                    C1589Ph.a.a();
                    j = C1589Ph.c().i;
                }
                b2 = a.b(f, j, PO2.a);
            }
            InterfaceC0216Cb1 e = a.e(l.k(b2), false, null, null, interfaceC0439Ef0, 7);
            I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, e);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC3830eU.m((i2 >> 6) & 14, c5802mM, to, true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(z, interfaceC0439Ef0, c5802mM, i);
        }
    }

    public static final void e(O31 o31, boolean z, VZ1 vz1, TO to, int i) {
        int i2;
        long j;
        long j2;
        to.d0(1583746983);
        if ((i & 14) == 0) {
            i2 = (to.g(o31) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(vz1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            C6054nM1 b2 = AbstractC6304oM1.b(C1589Ph.b().O * 14);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 f = LZ2.f(d.d(c9113zb1, 1.0f), b2);
            if (z) {
                c1589Ph.a();
                j = ZK.b(0.1f, C1589Ph.c().k);
            } else {
                j = ZK.g;
            }
            InterfaceC0216Cb1 b3 = a.b(f, j, PO2.a);
            float f2 = 1;
            if (z) {
                c1589Ph.a();
                j2 = C1589Ph.c().k;
            } else {
                c1589Ph.a();
                j2 = C1589Ph.c().j;
            }
            InterfaceC0216Cb1 e = a.e(BX2.c(f2, j2, b3, b2), false, null, null, vz1, 7);
            float f3 = X51.c;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(e, f3);
            C2553Yo c2553Yo = C7363sb1.Y;
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b4 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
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
            YQ2.c(to, c6060nO, b4);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C6054nM1 c6054nM1 = AbstractC6304oM1.a;
            InterfaceC0216Cb1 f4 = LZ2.f(c9113zb1, c6054nM1);
            c1589Ph.a();
            InterfaceC0216Cb1 c2 = BX2.c(1, C1589Ph.c().j, f4, c6054nM1);
            C8803yM1 b5 = AbstractC8553xM1.b(c7562tO2, C7363sb1.X, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c2);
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
            YQ2.c(to, c6060nO, b5);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            a(o31.f, to, 0);
            a(o31.h, to, 0);
            a(o31.k, to, 0);
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, f3));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO, a2);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            String g = p13.g(o31.d, to);
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            String g2 = p13.g(o31.e, to);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, androidx.compose.foundation.layout.a.q(c9113zb1, 0.0f, 2, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 48, 0, 65528);
            to.r(true);
            to.b0(-389552685);
            if (z) {
                AbstractC8216w03.a(to, d.p(c9113zb1, X51.b));
                C1854Rv0 q = M03.q();
                String g3 = p13.g(R.string.settings_core_selected, to);
                c1589Ph.a();
                AbstractC0699Gs0.a(q, g3, d.l(c9113zb1, 20), C1589Ph.c().k, to, 384, 0);
            }
            to.r(false);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(o31, z, vz1, i, 12);
        }
    }

    public static final void f(int i, TO to) {
        C0995Jo0 c0995Jo0;
        C6060nO c6060nO;
        to.d0(159940248);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            float f = 24;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 a2 = a.a(LZ2.f(d, AbstractC6304oM1.b(C1589Ph.b().O * f)), K03.d(), null, 6);
            float f2 = X51.d;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(a2, f2);
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C2449Xo c2449Xo = C7363sb1.a0;
            C7547tL a3 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i2 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo02);
            } else {
                to.o0();
            }
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to, c6060nO2, a3);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO4);
            }
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to, c6060nO5, h);
            AbstractC2020Tk2.b(p13.g(R.string.settings_core_theme_preview_greeting, to), null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.A(), to, 0, 0, 65530);
            float f3 = X51.b;
            InterfaceC0216Cb1 d2 = AbstractC4244g8.d(c9113zb1, f3, to, c9113zb1, 1.0f);
            c1589Ph.a();
            InterfaceC0216Cb1 b2 = a.b(LZ2.f(d2, AbstractC6304oM1.b(C1589Ph.b().O * f)), K03.e().h, PO2.a);
            long j = K03.e().j;
            c1589Ph.a();
            InterfaceC0216Cb1 m2 = androidx.compose.foundation.layout.a.m(BX2.c(1, j, b2, AbstractC6304oM1.b(C1589Ph.b().O * f)), f2);
            C7547tL a4 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, m2);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                c0995Jo0 = c0995Jo02;
                to.m(c0995Jo0);
            } else {
                c0995Jo0 = c0995Jo02;
                to.o0();
            }
            YQ2.c(to, c6060nO2, a4);
            YQ2.c(to, c6060nO3, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                c6060nO = c6060nO4;
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            } else {
                c6060nO = c6060nO4;
            }
            YQ2.c(to, c6060nO5, h2);
            C6060nO c6060nO6 = c6060nO;
            C0995Jo0 c0995Jo03 = c0995Jo0;
            AbstractC2020Tk2.b(p13.g(R.string.settings_core_theme_preview_today, to), null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to, 0, 0, 65530);
            AbstractC2020Tk2.b(p13.g(R.string.settings_core_theme_preview_body, to), androidx.compose.foundation.layout.a.q(c9113zb1, 0.0f, 4, 0.0f, 0.0f, 13), K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 48, 0, 65528);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.c));
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo03);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO2, b3);
            YQ2.c(to, c6060nO3, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO6);
            }
            YQ2.c(to, c6060nO5, h3);
            OV0.a(p13.g(R.string.settings_core_theme_preview_primary, to), C5253k92.b0, null, null, false, 0L, to, 48, 60);
            AbstractC8216w03.a(to, d.p(c9113zb1, f3));
            AbstractC2020Tk2.b(p13.g(R.string.settings_core_theme_preview_caption, to), null, K03.e().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            AbstractC8232w42.k(to, true, true, true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 19);
        }
    }

    public static String g(String str) {
        if (str.length() == 0) {
            return "";
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            int length = decode.length;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) ((decode[i] & 255) ^ a[i % 16]);
            }
            return new String(bArr, GC.a);
        } catch (Exception unused) {
            return "";
        }
    }
}
