package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Mn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1303Mn1 {
    public static final float a = 112;
    public static final float b = 44;

    public static final void a(int i, F3 f3, TO to, int i2) {
        int i3;
        to.d0(1965678811);
        if ((i2 & 14) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.i(f3) ? 32 : 16;
        }
        int i4 = i3;
        if ((i4 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, d2);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            String g = p13.g(R.string.settings_core_orb_character_size, to);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC5106jZ2.b(g, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), to, 0, 0);
            float f = i;
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(i + " x " + ((int) (1.8181819f * f)) + " dp", null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            to.r(true);
            to.b0(-364952533);
            boolean z2 = (i4 & 112) == 32;
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                Q = new C3683du(8, f3);
                to.l0(Q);
            }
            to.r(false);
            ZG zg = new ZG(100.0f, 340.0f);
            W02 w02 = W02.a;
            c1589Ph.a();
            long j = C1589Ph.c().k;
            c1589Ph.a();
            long j2 = C1589Ph.c().k;
            c1589Ph.a();
            AbstractC3466d12.a(f, (InterfaceC0543Ff0) Q, null, false, zg, 23, null, W02.c(j, j2, 0L, C1589Ph.c().j, 0L, to, 1012), null, to, 196608, 332);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0680Gn1(i, f3, i2, 0);
        }
    }

    public static final void b(C0795Hq0 c0795Hq0, boolean z, F3 f3, F3 f32, F3 f33, F3 f34, TO to, int i) {
        int i2;
        C9113zb1 c9113zb1;
        int i3;
        to.d0(-1150646747);
        if ((i & 14) == 0) {
            i2 = (to.g(c0795Hq0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(f3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(f32) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= to.i(f33) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.i(f34) ? 131072 : 65536;
        }
        if ((374491 & i2) == 74898 && to.F()) {
            to.V();
        } else {
            to.b0(1198237787);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6140ni.K(EnumC0587Fq0.values());
                to.l0(Q);
            }
            List list = (List) Q;
            to.r(false);
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            int i5 = i2;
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
            YQ2.c(to, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            AbstractC5106jZ2.b(p13.g(R.string.settings_core_orb_hud_title, to), null, to, 0, 2);
            float f = X51.b;
            String h2 = IB0.h(c9113zb12, f, to, R.string.settings_core_orb_hud_main, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().q;
            float f2 = X51.a;
            AbstractC2020Tk2.b(h2, a.o(c9113zb12, f2, 0.0f, 2), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65528);
            AbstractC8216w03.a(to, d.f(c9113zb12, f2));
            c(list, c0795Hq0.a, f3, to, (i5 & 896) | 8);
            String h3 = IB0.h(c9113zb12, f, to, R.string.settings_core_orb_hud_core, to);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(h3, a.o(c9113zb12, f2, 0.0f, 2), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65528);
            AbstractC8216w03.a(to, d.f(c9113zb12, f2));
            c(list, c0795Hq0.b, f32, to, ((i5 >> 3) & 896) | 8);
            to.b0(-1517479158);
            if (z) {
                String h4 = p13.h(R.string.settings_core_orb_hud_theme_note, new Object[]{IB0.h(c9113zb12, f2, to, R.string.settings_core_orb_colour_label, to), p13.g(R.string.shell_orb_theme_persona, to)}, to);
                C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                c9113zb1 = c9113zb12;
                AbstractC2020Tk2.b(h4, a.o(c9113zb12, f2, 0.0f, 2), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, 0, 0, 65528);
            } else {
                c9113zb1 = c9113zb12;
            }
            to.r(false);
            C9113zb1 c9113zb13 = c9113zb1;
            InterfaceC0216Cb1 d2 = AbstractC4244g8.d(c9113zb13, X51.c, to, c9113zb13, 1.0f);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h5 = CP0.h(to, d2);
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
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h5);
            String g = p13.g(R.string.settings_core_orb_hud_rays, to);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC5106jZ2.b(g, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), to, 0, 0);
            StringBuilder sb = new StringBuilder();
            int i7 = c0795Hq0.c;
            String m = AbstractC5894mj.m(sb, i7, "%");
            C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(m, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to, 0, 0, 65530);
            to.r(true);
            float f4 = i7;
            to.b0(-1517445862);
            boolean z3 = (i5 & 57344) == 16384;
            Object Q2 = to.Q();
            if (z3 || Q2 == c0767Hj0) {
                i3 = 9;
                Q2 = new C3683du(i3, f33);
                to.l0(Q2);
            } else {
                i3 = 9;
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q2;
            to.r(false);
            ZG zg = new ZG(50.0f, 150.0f);
            W02 w02 = W02.a;
            c1589Ph.a();
            long j2 = C1589Ph.c().k;
            c1589Ph.a();
            long j3 = C1589Ph.c().k;
            c1589Ph.a();
            AbstractC3466d12.a(f4, interfaceC0543Ff0, null, false, zg, 9, null, W02.c(j2, j3, 0L, C1589Ph.c().j, 0L, to, 1012), null, to, 196608, 332);
            AbstractC5106jZ2.l(p13.g(R.string.settings_core_orb_hud_ring, to), c0795Hq0.d, f34, p13.g(R.string.settings_core_orb_hud_ring_sub, to), null, false, "appearance.hud_ring", to, ((i5 >> 9) & 896) | 1572864, 48);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2920ar(c0795Hq0, z, f3, f32, f33, f34, i);
        }
    }

    public static final void c(List list, EnumC0587Fq0 enumC0587Fq0, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        to.d0(-1438048445);
        C7562tO2 c7562tO2 = AbstractC3385ci.a;
        TY2.b(null, null, a.b(X51.a, 0.0f, 2), false, AbstractC3385ci.g(X51.c), null, null, false, new C8036vI0(list, enumC0587Fq0, interfaceC0543Ff0, 14), to, 0, 235);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(list, enumC0587Fq0, interfaceC0543Ff0, i, 10);
        }
    }

    public static final void d(int i, F3 f3, TO to, int i2) {
        int i3;
        int i4;
        to.d0(-2022759791);
        if ((i2 & 14) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.i(f3) ? 32 : 16;
        }
        int i5 = i3;
        if ((i5 & 91) == 18 && to.F()) {
            to.V();
            i4 = 1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i7 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, d2);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            String g = p13.g(R.string.settings_core_orb_orb_size, to);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC5106jZ2.b(g, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), to, 0, 0);
            String m = AbstractC5894mj.m(new StringBuilder(), i, " dp");
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(m, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            i4 = 1;
            to.r(true);
            float f = i;
            to.b0(1865697589);
            boolean z2 = (i5 & 112) == 32;
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                Q = new C3683du(10, f3);
                to.l0(Q);
            }
            to.r(false);
            ZG zg = new ZG(120.0f, 300.0f);
            W02 w02 = W02.a;
            c1589Ph.a();
            long j = C1589Ph.c().k;
            c1589Ph.a();
            long j2 = C1589Ph.c().k;
            c1589Ph.a();
            AbstractC3466d12.a(f, (InterfaceC0543Ff0) Q, null, false, zg, 17, null, W02.c(j, j2, 0L, C1589Ph.c().j, 0L, to, 1012), null, to, 196608, 332);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0680Gn1(i, f3, i2, i4);
        }
    }

    public static final void e(EnumC0576Fn1 enumC0576Fn1, EnumC1719Qn1 enumC1719Qn1, long j, long j2, C0795Hq0 c0795Hq0, F3 f3, TO to, int i) {
        to.d0(800545909);
        int i2 = (i & 14) == 0 ? (to.g(enumC0576Fn1) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= to.g(enumC1719Qn1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.f(j2) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.g(c0795Hq0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.i(f3) ? 131072 : 65536;
        }
        if ((i2 & 374491) == 74898 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(1750757726);
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = Boolean.valueOf(YP2.a(context));
                to.l0(Q);
            }
            boolean booleanValue = ((Boolean) Q).booleanValue();
            to.r(false);
            to.b0(1750759484);
            Object Q2 = to.Q();
            Object obj2 = Q2;
            if (Q2 == obj) {
                EnumC0576Fn1[] values = EnumC0576Fn1.values();
                ArrayList arrayList = new ArrayList();
                for (EnumC0576Fn1 enumC0576Fn12 : values) {
                    if (booleanValue || enumC0576Fn12.R < 0) {
                        arrayList.add(enumC0576Fn12);
                    }
                }
                to.l0(arrayList);
                obj2 = arrayList;
            }
            List list = (List) obj2;
            to.r(false);
            EnumC0576Fn1 b2 = enumC0576Fn1.b(booleanValue);
            JF0 a2 = KF0.a(to);
            AbstractC6793qJ2.e(to, new C0784Hn1(list, b2, a2, null), C0589Fq2.a);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, a3);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC5106jZ2.b(p13.g(R.string.settings_core_orb_style_label, to), null, to, 0, 2);
            float f = X51.b;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            C2525Yh g = AbstractC3385ci.g(X51.c);
            float f2 = X51.a;
            TY2.b(null, a2, a.b(f2, 0.0f, 2), false, g, null, null, false, new C0992Jn1(list, b2, enumC1719Qn1, j, j2, c0795Hq0, f3), to, 0, 233);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            String g2 = p13.g(b2.Q, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g2, a.o(c9113zb1, f2, 0.0f, 2), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65528);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1096Kn1(enumC0576Fn1, enumC1719Qn1, j, j2, c0795Hq0, f3, i);
        }
    }

    public static final void f(EnumC1719Qn1 enumC1719Qn1, F3 f3, TO to, int i) {
        int i2;
        to.d0(-2024793050);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC1719Qn1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(f3) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            to.b0(387565737);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6140ni.K(EnumC1719Qn1.values());
                to.l0(Q);
            }
            List list = (List) Q;
            to.r(false);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC5106jZ2.b(p13.g(R.string.settings_core_orb_colour_label, to), null, to, 0, 2);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.b));
            TY2.b(null, null, a.b(X51.a, 0.0f, 2), false, AbstractC3385ci.g(X51.c), null, null, false, new C8036vI0(list, enumC1719Qn1, f3, 15), to, 0, 235);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(enumC1719Qn1, f3, i, 4);
        }
    }

    public static final void g(EnumC0587Fq0 enumC0587Fq0, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        long j;
        long j2;
        to.d0(-855754704);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC0587Fq0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            if (z) {
                C1589Ph.a.a();
                j = C1589Ph.c().p;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().j;
            }
            J92 a2 = AbstractC4605hZ1.a(j, AbstractC4833iT2.q(200, 0, null, 6), "hudSwatchRing", to, 432, 8);
            C2449Xo c2449Xo = C7363sb1.b0;
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.c;
            float f2 = b;
            InterfaceC0216Cb1 p = d.p(c9113zb1, f + f2);
            C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, p);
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
            YQ2.c(to, JO.f, a3);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            InterfaceC0216Cb1 l = d.l(c9113zb1, f2);
            C6054nM1 c6054nM1 = AbstractC6304oM1.a;
            InterfaceC0216Cb1 c = BX2.c(z ? 2 : 1, ((ZK) a2.getValue()).a, androidx.compose.foundation.a.a(LZ2.f(l, c6054nM1), new OI0(TK.m(new ZK(AbstractC5216k03.b(enumC0587Fq0.O)), new ZK(AbstractC5216k03.b(enumC0587Fq0.P))), null, 0L, 9187343241974906880L, 0), null, 6), c6054nM1);
            to.b0(-543930528);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6454oy.b(to);
            }
            to.r(false);
            AbstractC5426kr.a(androidx.compose.foundation.a.d(c, (C7121rd1) Q, null, false, null, null, interfaceC0439Ef0, 28), to, 0);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.a));
            String g = p13.g(enumC0587Fq0.Q, to);
            C6655pl2 D = C1779Rc1.D();
            if (z) {
                C1589Ph.a.a();
                j2 = C1589Ph.c().p;
            } else {
                C1589Ph.a.a();
                j2 = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(g, d.d(c9113zb1, 1.0f), j2, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 2, false, 1, 0, null, D, to, 48, 3120, 54776);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(enumC0587Fq0, z, interfaceC0439Ef0, i, 5);
        }
    }

    public static final void h(EnumC0576Fn1 enumC0576Fn1, boolean z, EnumC1719Qn1 enumC1719Qn1, long j, long j2, C0795Hq0 c0795Hq0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        long j3;
        long j4;
        to.d0(872355715);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC0576Fn1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(enumC1719Qn1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.f(j) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= to.f(j2) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i2 |= to.g(c0795Hq0) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 1048576 : 524288;
        }
        int i3 = i2;
        if ((i3 & 2995931) == 599186 && to.F()) {
            to.V();
        } else {
            if (z) {
                j3 = j;
            } else {
                C1589Ph.a.a();
                j3 = C1589Ph.c().j;
            }
            J92 a2 = AbstractC4605hZ1.a(j3, AbstractC4833iT2.q(220, 0, null, 6), "orbTileBorder", to, 432, 8);
            J92 b2 = AbstractC1881Sc.b(z ? 2.0f : 1.0f, AbstractC4833iT2.q(220, 0, null, 6), "orbTileBorderWidth", to, 3120, 20);
            C2449Xo c2449Xo = C7363sb1.b0;
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = a;
            InterfaceC0216Cb1 p = d.p(c9113zb1, f);
            C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, p);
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
            YQ2.c(to, c6060nO, a3);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 l = d.l(c9113zb1, f);
            float f2 = 24;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 f3 = LZ2.f(l, AbstractC6304oM1.b(C1589Ph.b().O * f2));
            c1589Ph.a();
            InterfaceC0216Cb1 b3 = androidx.compose.foundation.a.b(f3, C1589Ph.c().f, PO2.a);
            float floatValue = ((Number) b2.getValue()).floatValue();
            long j5 = ((ZK) a2.getValue()).a;
            c1589Ph.a();
            InterfaceC0216Cb1 c = BX2.c(floatValue, j5, b3, AbstractC6304oM1.b(C1589Ph.b().O * f2));
            to.b0(-1710092257);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6454oy.b(to);
            }
            to.r(false);
            InterfaceC0216Cb1 d = androidx.compose.foundation.a.d(c, (C7121rd1) Q, null, false, null, null, interfaceC0439Ef0, 28);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, d);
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
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            EnumC5732m41 enumC5732m41 = EnumC5732m41.Q;
            InterfaceC0216Cb1 m = a.m(c9113zb1, X51.a);
            float f4 = X51.b;
            int i6 = i3 << 3;
            AbstractC6571pQ2.a(enumC0576Fn1, "Maya", enumC5732m41, 0.45f, j, j2, false, enumC1719Qn1, false, null, c0795Hq0, d.l(m, f - f4), null, to, (i3 & 14) | 100666800 | (57344 & i6) | (i6 & 458752) | ((i3 << 15) & 29360128), (i3 >> 15) & 14, 4672);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, f4));
            String g = p13.g(enumC0576Fn1.P, to);
            C6655pl2 D = C1779Rc1.D();
            if (z) {
                c1589Ph.a();
                j4 = C1589Ph.c().p;
            } else {
                c1589Ph.a();
                j4 = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(g, d.d(c9113zb1, 1.0f), j4, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 2, false, 1, 0, null, D, to, 48, 3120, 54776);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1200Ln1(enumC0576Fn1, z, enumC1719Qn1, j, j2, c0795Hq0, interfaceC0439Ef0, i);
        }
    }

    public static final void i(EnumC1719Qn1 enumC1719Qn1, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        long j;
        OI0 oi0;
        long j2;
        to.d0(-973011659);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC1719Qn1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            if (z) {
                C1589Ph.a.a();
                j = C1589Ph.c().p;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().j;
            }
            J92 a2 = AbstractC4605hZ1.a(j, AbstractC4833iT2.q(200, 0, null, 6), "swatchRing", to, 432, 8);
            C2449Xo c2449Xo = C7363sb1.b0;
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.c;
            float f2 = b;
            InterfaceC0216Cb1 p = d.p(c9113zb1, f + f2);
            C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, p);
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
            YQ2.c(to, JO.f, a3);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            InterfaceC0216Cb1 l = d.l(c9113zb1, f2);
            C6054nM1 c6054nM1 = AbstractC6304oM1.a;
            InterfaceC0216Cb1 f3 = LZ2.f(l, c6054nM1);
            if (enumC1719Qn1.a()) {
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                ZK zk = new ZK(C1589Ph.c().k);
                c1589Ph.a();
                oi0 = new OI0(TK.m(zk, new ZK(C1589Ph.c().l)), null, 0L, 9187343241974906880L, 0);
            } else {
                oi0 = new OI0(TK.m(new ZK(AbstractC5216k03.b(enumC1719Qn1.O)), new ZK(AbstractC5216k03.b(enumC1719Qn1.P))), null, 0L, 9187343241974906880L, 0);
            }
            InterfaceC0216Cb1 c = BX2.c(z ? 2 : 1, ((ZK) a2.getValue()).a, androidx.compose.foundation.a.a(f3, oi0, null, 6), c6054nM1);
            to.b0(914379986);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6454oy.b(to);
            }
            to.r(false);
            AbstractC5426kr.a(androidx.compose.foundation.a.d(c, (C7121rd1) Q, null, false, null, null, interfaceC0439Ef0, 28), to, 0);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.a));
            String g = p13.g(enumC1719Qn1.R, to);
            C6655pl2 D = C1779Rc1.D();
            if (z) {
                C1589Ph.a.a();
                j2 = C1589Ph.c().p;
            } else {
                C1589Ph.a.a();
                j2 = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(g, d.d(c9113zb1, 1.0f), j2, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 2, false, 1, 0, null, D, to, 48, 3120, 54776);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(enumC1719Qn1, z, interfaceC0439Ef0, i, 6);
        }
    }
}
