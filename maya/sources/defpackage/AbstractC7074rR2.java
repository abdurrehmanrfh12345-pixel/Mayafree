package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: rR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7074rR2 {
    public static final void a(int i, TO to, boolean z) {
        int i2;
        C1854Rv0 b;
        int i3;
        int i4;
        long j;
        int i5 = 0;
        to.d0(-764594386);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            if (z) {
                C1854Rv0 c1854Rv0 = VZ2.a;
                if (c1854Rv0 == null) {
                    C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.LockOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i6 = AbstractC8936yt2.a;
                    L62 l62 = new L62(ZK.b);
                    C0622Fz a = AbstractC6454oy.a(12.0f, 13.0f);
                    a.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    a.n(0.9f, 2.0f, 2.0f, 2.0f);
                    a.n(2.0f, -0.9f, 2.0f, -2.0f);
                    a.n(-0.9f, -2.0f, -2.0f, -2.0f);
                    a.e();
                    a.l(18.0f, 8.0f);
                    a.i(-1.0f);
                    a.j(17.0f, 6.0f);
                    a.g(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
                    a.g(-2.28f, 0.0f, -4.27f, 1.54f, -4.84f, 3.75f);
                    a.g(-0.14f, 0.54f, 0.18f, 1.08f, 0.72f, 1.22f);
                    a.g(0.53f, 0.14f, 1.08f, -0.18f, 1.22f, -0.72f);
                    a.f(9.44f, 3.93f, 10.63f, 3.0f, 12.0f, 3.0f);
                    a.g(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
                    a.r(2.0f);
                    a.j(6.0f, 8.0f);
                    a.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    a.r(10.0f);
                    a.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    a.i(12.0f);
                    a.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    a.j(20.0f, 10.0f);
                    a.g(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    a.e();
                    a.l(18.0f, 19.0f);
                    a.g(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                    a.j(7.0f, 20.0f);
                    a.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                    a.r(-8.0f);
                    a.g(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                    a.i(10.0f);
                    a.g(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                    a.r(8.0f);
                    a.e();
                    C1750Qv0.a(c1750Qv0, a.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c1854Rv0 = c1750Qv0.b();
                    VZ2.a = c1854Rv0;
                }
                b = c1854Rv0;
            } else {
                b = TZ2.b();
            }
            if (z) {
                i3 = -1853508424;
                i4 = R.string.settings_core_unlocked;
            } else {
                i3 = -1853506730;
                i4 = R.string.settings_core_locked;
            }
            String f = AT0.f(to, i3, i4, to, false);
            if (z) {
                C1589Ph.a.a();
                j = C1589Ph.c().k;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().q;
            }
            AbstractC0699Gs0.a(b, f, a.q(d.l(C9113zb1.b, 20), 0.0f, 0.0f, 4, 0.0f, 11), j, to, 384, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B3(i, i5, z);
        }
    }

    public static final void b(IW1 iw1, TO to, int i) {
        to.d0(-595441074);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(-1666764402);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(-1666762631, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(EnumC0576Fn1.S, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-1666760519, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(EnumC1719Qn1.S, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(-1666758410, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(C0795Hq0.e, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(-1666755444, to, false);
        if (k4 == c0767Hj0) {
            k4 = IB0.f(190, c7562tO2, to);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(-1666753550, to, false);
        if (k5 == c0767Hj0) {
            k5 = IB0.f(190, c7562tO2, to);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
        Object k6 = AbstractC2628Zg2.k(-1666750578, to, false);
        if (k6 == c0767Hj0) {
            k6 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k6);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
        Object k7 = AbstractC2628Zg2.k(-1666748693, to, false);
        if (k7 == c0767Hj0) {
            k7 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k7;
        Object k8 = AbstractC2628Zg2.k(-1666746834, to, false);
        if (k8 == c0767Hj0) {
            k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k8);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k8;
        Object k9 = AbstractC2628Zg2.k(-1666744850, to, false);
        if (k9 == c0767Hj0) {
            k9 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k9);
        }
        InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k9;
        Object k10 = AbstractC2628Zg2.k(-1666742965, to, false);
        if (k10 == c0767Hj0) {
            k10 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k10);
        }
        InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k10;
        Object k11 = AbstractC2628Zg2.k(-1666741233, to, false);
        if (k11 == c0767Hj0) {
            k11 = AbstractC6217o03.g("maya", c7562tO2);
            to.l0(k11);
        }
        InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k11;
        Object k12 = AbstractC2628Zg2.k(-1666739282, to, false);
        if (k12 == c0767Hj0) {
            k12 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k12);
        }
        InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k12;
        Object k13 = AbstractC2628Zg2.k(-1666737266, to, false);
        if (k13 == c0767Hj0) {
            k13 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k13);
        }
        InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) k13;
        Object k14 = AbstractC2628Zg2.k(-1666735411, to, false);
        if (k14 == c0767Hj0) {
            k14 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
            to.l0(k14);
        }
        InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) k14;
        Object k15 = AbstractC2628Zg2.k(-1666733618, to, false);
        if (k15 == c0767Hj0) {
            k15 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k15);
        }
        InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) k15;
        Object k16 = AbstractC2628Zg2.k(-1666723445, to, false);
        if (k16 == c0767Hj0) {
            k16 = AbstractC6217o03.g(H30.N, c7562tO2);
            to.l0(k16);
        }
        InterfaceC1367Nd1 interfaceC1367Nd117 = (InterfaceC1367Nd1) k16;
        to.r(false);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-1666719606);
        Object Q3 = to.Q();
        if (Q3 == c0767Hj0) {
            Q3 = Boolean.valueOf(AbstractC3211c03.a(context));
            to.l0(Q3);
        }
        boolean booleanValue = ((Boolean) Q3).booleanValue();
        to.r(false);
        to.b0(-1666708995);
        Object Q4 = to.Q();
        if (Q4 == c0767Hj0) {
            Q4 = AbstractC6217o03.g(AbstractC4088fV2.c(context), c7562tO2);
            to.l0(Q4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd118 = (InterfaceC1367Nd1) Q4;
        Object k17 = AbstractC2628Zg2.k(-1666700750, to, false);
        if (k17 == c0767Hj0) {
            k17 = AbstractC6454oy.c(AbstractC3098bY2.a, c7562tO2, to);
        }
        InterfaceC1367Nd1 interfaceC1367Nd119 = (InterfaceC1367Nd1) k17;
        Object k18 = AbstractC2628Zg2.k(-1666694950, to, false);
        if (k18 == c0767Hj0) {
            C8363wb1 c8363wb1 = C8363wb1.a;
            k18 = AbstractC6454oy.c(C8363wb1.b >= 2, c7562tO2, to);
        }
        to.r(false);
        AbstractC6793qJ2.e(to, new C3(iw1, context, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd114, interfaceC1367Nd115, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd110, interfaceC1367Nd111, interfaceC1367Nd112, interfaceC1367Nd113, interfaceC1367Nd117, interfaceC1367Nd1, null), C0589Fq2.a);
        R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-646581608, to, new C3225c4(booleanValue, interfaceC1367Nd1, interfaceC1367Nd117, interfaceC1367Nd17, context, (AS) interfaceC7329sT, interfaceC1367Nd114, iw1, interfaceC1367Nd116, interfaceC1367Nd118, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd115, interfaceC1367Nd119, (InterfaceC1367Nd1) k18, interfaceC1367Nd111, interfaceC1367Nd112, interfaceC1367Nd113, interfaceC1367Nd110, interfaceC1367Nd16, interfaceC1367Nd19, interfaceC1367Nd18)), to, 196608, 31);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3476d4(iw1, i, 0);
        }
    }

    public static final void c(IW1 iw1, KU0 ku0, TO to, int i) {
        to.d0(469390504);
        R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1115966050, to, new C3726e4(0, iw1, ku0)), to, 196608, 31);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3977f4(iw1, ku0, i, 0);
        }
    }

    public static final void d(IW1 iw1, TO to, int i) {
        to.d0(948391985);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(1666545429);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(1666547284, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(1666549012, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(1666550772, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(1666552661, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(1666554516, to, false);
        if (k5 == c0767Hj0) {
            k5 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
        to.r(false);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        AbstractC6793qJ2.e(to, new C4228g4(iw1, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd1, null), C0589Fq2.a);
        R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(1639478951, to, new C6480p4((AS) interfaceC7329sT, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd15, interfaceC1367Nd14, interfaceC1367Nd16, context)), to, 196608, 31);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3476d4(iw1, i, 1);
        }
    }

    public static final void e(C6906qm c6906qm, boolean z, TO to, int i) {
        long j;
        TO to2;
        boolean z2;
        to.d0(-530444999);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        String str = c6906qm.a;
        to.b0(-386148124);
        boolean g = to.g(str);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = AbstractC6217o03.g(null, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        to.r(false);
        AbstractC6793qJ2.e(to, new C8979z4(c6906qm, null, interfaceC1367Nd1, context), c6906qm.a);
        if (z) {
            C1589Ph.a.a();
            j = C1589Ph.c().k;
        } else {
            C1589Ph.a.a();
            j = C1589Ph.c().j;
        }
        C9113zb1 c9113zb1 = C9113zb1.b;
        float f = 44;
        InterfaceC0216Cb1 l = d.l(c9113zb1, f);
        C6054nM1 c6054nM1 = AbstractC6304oM1.a;
        InterfaceC0216Cb1 f2 = LZ2.f(l, c6054nM1);
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        InterfaceC0216Cb1 c = BX2.c(z ? 2 : 1, j, androidx.compose.foundation.a.b(f2, C1589Ph.c().i, PO2.a), c6054nM1);
        I61 e = AbstractC5426kr.e(C7363sb1.S, false);
        int i2 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, c);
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
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        C4109fb c4109fb = (C4109fb) interfaceC1367Nd1.getValue();
        if (c4109fb != null) {
            to.b0(-1711892749);
            AbstractC4088fV2.b(c4109fb, null, LZ2.f(d.l(c9113zb1, f), c6054nM1), JR.a, to, 24632, 232);
            to.r(false);
            z2 = true;
            to2 = to;
        } else {
            to.b0(-1711656002);
            String upperCase = AbstractC8195vw.h(c6906qm.c, 1).toUpperCase(Locale.ROOT);
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(upperCase, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            to2 = to;
            to2.r(false);
            z2 = true;
        }
        to2.r(z2);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new A4(c6906qm, z, i, 0);
        }
    }

    public static final void f(KU0 ku0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-1101892246);
        if ((i & 14) == 0) {
            i2 = (to.i(ku0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(731430068, to, new B4(ku0, interfaceC0439Ef0, 0)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7475t3(ku0, interfaceC0439Ef0, i, 2);
        }
    }

    public static final void g(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        long j;
        long j2;
        int i3;
        to.d0(819475614);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
            i3 = 0;
        } else {
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            C6054nM1 b = AbstractC6304oM1.b(C1589Ph.b().O * 18);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 12;
            InterfaceC0216Cb1 f2 = LZ2.f(a.o(d.d(c9113zb1, 1.0f), f, 0.0f, 2), b);
            if (z) {
                c1589Ph.a();
                j = ZK.b(0.1f, C1589Ph.c().k);
            } else {
                c1589Ph.a();
                j = C1589Ph.c().i;
            }
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(f2, j, c2366Wt0);
            float f3 = z ? 2 : 1;
            if (z) {
                c1589Ph.a();
                j2 = C1589Ph.c().k;
            } else {
                c1589Ph.a();
                j2 = C1589Ph.c().j;
            }
            InterfaceC0216Cb1 c = BX2.c(f3, j2, b2, b);
            to.b0(187813296);
            boolean z2 = (i2 & 112) == 32;
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                Q = new D4(interfaceC0439Ef0, 0);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(c, false, null, null, (InterfaceC0439Ef0) Q, 7), f, 10);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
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
            YQ2.c(to, c6060nO, b3);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n2);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 l = d.l(c9113zb1, 44);
            c1589Ph.a();
            InterfaceC0216Cb1 f4 = LZ2.f(l, AbstractC6304oM1.b(C1589Ph.b().O * 14));
            c1589Ph.a();
            InterfaceC0216Cb1 b4 = androidx.compose.foundation.a.b(f4, ZK.b(0.16f, C1589Ph.c().k), c2366Wt0);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b4);
            if (!z3) {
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
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C1854Rv0 c1854Rv0 = AbstractC2787aJ2.c;
            if (c1854Rv0 == null) {
                C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Sync", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i6 = AbstractC8936yt2.a;
                L62 l62 = new L62(ZK.b);
                C0622Fz d = AbstractC5894mj.d(12.0f, 4.0f, 12.0f, 2.21f);
                d.g(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
                d.k(-2.8f, 2.79f);
                d.g(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
                d.k(2.79f, 2.79f);
                d.g(0.32f, 0.31f, 0.86f, 0.09f, 0.86f, -0.36f);
                d.j(12.0f, 6.0f);
                d.g(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
                d.g(0.0f, 0.79f, -0.15f, 1.56f, -0.44f, 2.25f);
                d.g(-0.15f, 0.36f, -0.04f, 0.77f, 0.23f, 1.04f);
                d.g(0.51f, 0.51f, 1.37f, 0.33f, 1.64f, -0.34f);
                d.g(0.37f, -0.91f, 0.57f, -1.91f, 0.57f, -2.95f);
                d.g(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
                d.e();
                d.l(12.0f, 18.0f);
                d.g(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
                d.g(0.0f, -0.79f, 0.15f, -1.56f, 0.44f, -2.25f);
                d.g(0.15f, -0.36f, 0.04f, -0.77f, -0.23f, -1.04f);
                d.g(-0.51f, -0.51f, -1.37f, -0.33f, -1.64f, 0.34f);
                d.f(4.2f, 9.96f, 4.0f, 10.96f, 4.0f, 12.0f);
                d.g(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
                d.r(1.79f);
                d.g(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
                d.k(2.79f, -2.79f);
                d.g(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
                d.k(-2.79f, -2.79f);
                d.g(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
                d.j(12.0f, 18.0f);
                d.e();
                C1750Qv0.a(c1750Qv0, d.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c1854Rv0 = c1750Qv0.b();
                AbstractC2787aJ2.c = c1854Rv0;
            }
            c1589Ph.a();
            AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 24), C1589Ph.c().k, to, 432, 0);
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i7 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
            if (!z3) {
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
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            String g = p13.g(R.string.settings_core_adv_follow_title, to);
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, I, to, 0, 3120, 55290);
            String g2 = p13.g(R.string.settings_core_adv_follow_sub, to);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, I2, to, 0, 3120, 55290);
            to.r(true);
            to.b0(2130814614);
            if (z) {
                AbstractC8216w03.a(to, d.p(c9113zb1, 8));
                C1854Rv0 q = M03.q();
                String g3 = p13.g(R.string.settings_core_selected, to);
                c1589Ph.a();
                AbstractC0699Gs0.a(q, g3, d.l(c9113zb1, 22), C1589Ph.c().k, to, 384, 0);
            }
            i3 = 0;
            to.r(false);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new E4(z, interfaceC0439Ef0, i, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(String str, String str2, boolean z, String str3, InterfaceC0439Ef0 interfaceC0439Ef0, String str4, String str5, String str6, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i, int i2) {
        int i3;
        String str7;
        String str8;
        String str9;
        String str10;
        int i4;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        String str11;
        String str12;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        C5276kF1 v;
        int i5;
        int i6;
        int i7;
        to.d0(-2011556658);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            if ((i2 & 8) == 0) {
                str7 = str3;
                if (to.g(str7)) {
                    i7 = 2048;
                    i3 |= i7;
                }
            } else {
                str7 = str3;
            }
            i7 = 1024;
            i3 |= i7;
        } else {
            str7 = str3;
        }
        if ((57344 & i) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            if ((i2 & 32) == 0) {
                str8 = str4;
                if (to.g(str8)) {
                    i6 = 131072;
                    i3 |= i6;
                }
            } else {
                str8 = str4;
            }
            i6 = 65536;
            i3 |= i6;
        } else {
            str8 = str4;
        }
        int i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
        } else if ((3670016 & i) == 0) {
            str9 = str5;
            i3 |= to.g(str9) ? 1048576 : 524288;
            if ((29360128 & i) != 0) {
                if ((i2 & 128) == 0) {
                    str10 = str6;
                    if (to.g(str10)) {
                        i5 = 8388608;
                        i3 |= i5;
                    }
                } else {
                    str10 = str6;
                }
                i5 = 4194304;
                i3 |= i5;
            } else {
                str10 = str6;
            }
            i4 = i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            if (i4 == 0) {
                i3 |= 100663296;
            } else if ((234881024 & i) == 0) {
                interfaceC0439Ef03 = interfaceC0439Ef02;
                i3 |= to.i(interfaceC0439Ef03) ? 67108864 : 33554432;
                if ((i3 & 191739611) == 38347922 || !to.F()) {
                    to.X();
                    if ((i & 1) != 0 || to.D()) {
                        String g = (i2 & 8) != 0 ? p13.g(R.string.settings_core_perm_granted, to) : str7;
                        String g2 = (i2 & 32) != 0 ? p13.g(R.string.settings_core_perm_grant, to) : str8;
                        if (i8 != 0) {
                            str9 = null;
                        }
                        if ((i2 & 128) != 0) {
                            str10 = p13.g(R.string.settings_core_perm_fix, to);
                        }
                        str11 = g;
                        str12 = g2;
                        if (i4 != 0) {
                            interfaceC0439Ef04 = null;
                            str13 = str9;
                            str14 = str10;
                            to.s();
                            C1589Ph.a.a();
                            AbstractC6028nG.f(a.q(d.d(C9113zb1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), AbstractC6304oM1.b(18), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(-1636130494, to, new C1843Rs1(str13, z, str11, interfaceC0439Ef0, str, str2, str12, interfaceC0439Ef04, str14)), to, 196614);
                            str15 = str11;
                            str16 = str12;
                            str17 = str13;
                        }
                    } else {
                        to.V();
                        str11 = str7;
                        str12 = str8;
                    }
                    str13 = str9;
                    str14 = str10;
                    interfaceC0439Ef04 = interfaceC0439Ef03;
                    to.s();
                    C1589Ph.a.a();
                    AbstractC6028nG.f(a.q(d.d(C9113zb1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), AbstractC6304oM1.b(18), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(-1636130494, to, new C1843Rs1(str13, z, str11, interfaceC0439Ef0, str, str2, str12, interfaceC0439Ef04, str14)), to, 196614);
                    str15 = str11;
                    str16 = str12;
                    str17 = str13;
                } else {
                    to.V();
                    str16 = str8;
                    str17 = str9;
                    str14 = str10;
                    interfaceC0439Ef04 = interfaceC0439Ef03;
                    str15 = str7;
                }
                v = to.v();
                if (v != null) {
                    v.d = new C8361wb(str, str2, z, str15, interfaceC0439Ef0, str16, str17, str14, interfaceC0439Ef04, i, i2);
                    return;
                }
                return;
            }
            interfaceC0439Ef03 = interfaceC0439Ef02;
            if ((i3 & 191739611) == 38347922) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            if ((i2 & 8) != 0) {
            }
            if ((i2 & 32) != 0) {
            }
            if (i8 != 0) {
            }
            if ((i2 & 128) != 0) {
            }
            str11 = g;
            str12 = g2;
            if (i4 != 0) {
            }
            str13 = str9;
            str14 = str10;
            interfaceC0439Ef04 = interfaceC0439Ef03;
            to.s();
            C1589Ph.a.a();
            AbstractC6028nG.f(a.q(d.d(C9113zb1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), AbstractC6304oM1.b(18), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(-1636130494, to, new C1843Rs1(str13, z, str11, interfaceC0439Ef0, str, str2, str12, interfaceC0439Ef04, str14)), to, 196614);
            str15 = str11;
            str16 = str12;
            str17 = str13;
            v = to.v();
            if (v != null) {
            }
        }
        str9 = str5;
        if ((29360128 & i) != 0) {
        }
        i4 = i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i4 == 0) {
        }
        interfaceC0439Ef03 = interfaceC0439Ef02;
        if ((i3 & 191739611) == 38347922) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if ((i2 & 8) != 0) {
        }
        if ((i2 & 32) != 0) {
        }
        if (i8 != 0) {
        }
        if ((i2 & 128) != 0) {
        }
        str11 = g;
        str12 = g2;
        if (i4 != 0) {
        }
        str13 = str9;
        str14 = str10;
        interfaceC0439Ef04 = interfaceC0439Ef03;
        to.s();
        C1589Ph.a.a();
        AbstractC6028nG.f(a.q(d.d(C9113zb1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), AbstractC6304oM1.b(18), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(-1636130494, to, new C1843Rs1(str13, z, str11, interfaceC0439Ef0, str, str2, str12, interfaceC0439Ef04, str14)), to, 196614);
        str15 = str11;
        str16 = str12;
        str17 = str13;
        v = to.v();
        if (v != null) {
        }
    }

    public static final void i(InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        int i3;
        to.d0(643798185);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
            i3 = i;
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            to.b0(2121313816);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC5717m03.i(0);
                to.l0(Q);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) Q;
            to.r(false);
            AbstractC6793qJ2.b(interfaceC9036zI0, new C4466h1(interfaceC9036zI0, c2663Zp1, 2), to);
            H2 h2 = new H2(5);
            to.b0(2121328836);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new C6136nh(7, c2663Zp1);
                to.l0(Q2);
            }
            to.r(false);
            C6315oP0 r = AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) Q2, to, 56);
            H2 h22 = new H2(7);
            to.b0(2121333658);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new C6136nh(8, c2663Zp1);
                to.l0(Q3);
            }
            to.r(false);
            C6315oP0 r2 = AbstractC2819aR2.r(h22, (InterfaceC0543Ff0) Q3, to, 56);
            to.b0(2121351147);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj0) {
                Q4 = AbstractC6217o03.g(null, C7562tO2.d0);
                to.l0(Q4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q4;
            to.r(false);
            AbstractC6793qJ2.e(to, new C2051Ts1(null, interfaceC1367Nd1, context), Integer.valueOf(c2663Zp1.h()));
            C5802mM o = AbstractC1416Np2.o(1495820063, to, new C8475x3(context, interfaceC0439Ef0, c2663Zp1, r, interfaceC1367Nd1, r2));
            i3 = i;
            R03.b(null, false, 0.0f, 0.0f, null, o, to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i3, 12, interfaceC0439Ef0);
        }
    }

    public static final void j(KU0 ku0, TO to, int i) {
        int i2;
        to.d0(843712574);
        if ((i & 14) == 0) {
            i2 = (to.i(ku0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-1732889088);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                boolean z = true;
                try {
                    z = context.getApplicationContext().getSharedPreferences("maya_lock", 0).getBoolean("auto_unlock", true);
                } catch (Exception unused) {
                }
                Q = AbstractC6217o03.g(Boolean.valueOf(z), C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(-1732886483, to, false);
            if (k == c0767Hj0) {
                k = Boolean.valueOf(C0900Iq1.a.h(context));
                to.l0(k);
            }
            boolean booleanValue = ((Boolean) k).booleanValue();
            to.r(false);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1750334284, to, new G4(booleanValue, ku0, interfaceC1367Nd1, context)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 0, ku0);
        }
    }

    public static final void k(IW1 iw1, TO to, int i) {
        to.d0(-2118740457);
        R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(378227981, to, new I4(iw1, 0)), to, 196608, 31);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3476d4(iw1, i, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(C2887ai2 c2887ai2, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        C2216Vh2 c2216Vh2;
        String str;
        String str2;
        C2663Zp1 c2663Zp1;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C2663Zp1 c2663Zp12;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C3138bi2 c3138bi2;
        AbstractC3639di2 abstractC3639di2;
        InterfaceC7329sT interfaceC7329sT;
        Context context;
        to.d0(-2019145565);
        if ((i & 14) == 0) {
            i2 = (to.g(c2887ai2) ? 4 : 2) | i;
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
            Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) Q).N;
            AbstractC3639di2 q = UG.q(c2887ai2);
            to.b0(-1747291475);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == obj) {
                Q2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(-1747287326, to, false);
            if (k == obj) {
                k = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-1747279815, to, false);
            if (k2 == obj) {
                k2 = AbstractC5717m03.i(0);
                to.l0(k2);
            }
            C2663Zp1 c2663Zp13 = (C2663Zp1) k2;
            to.r(false);
            InterfaceC0439Ef0 interfaceC0439Ef02 = null;
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C6864qb1.c0, to, 3080, 6);
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C6864qb1.d0, to, 3080, 6);
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C6864qb1.e0, to, 3080, 6);
            to.b0(-1747258328);
            boolean g = to.g(q) | ((i3 & 14) == 4);
            Object Q3 = to.Q();
            if (g || Q3 == obj) {
                Object c2467Xs1 = new C2467Xs1(q, c2887ai2, interfaceC1367Nd13, interfaceC1367Nd14, null);
                to.l0(c2467Xs1);
                Q3 = c2467Xs1;
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q3, q);
            C6315oP0 r = AbstractC2819aR2.r(new H2(6), new IS0(context2, c2887ai2, interfaceC0439Ef0, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd13), to, 8);
            C2216Vh2 c2216Vh22 = (C2216Vh2) interfaceC1367Nd13.getValue();
            if (c2216Vh22 == null) {
                if (q != null) {
                    c2216Vh22 = UG.p(q);
                } else {
                    c2216Vh2 = null;
                    String g2 = p13.g(R.string.settings_core_perm_termux_title, to);
                    C3138bi2 c3138bi22 = C3138bi2.f;
                    String f = !TX2.b(q, c3138bi22) ? AT0.f(to, -1747156648, R.string.settings_core_perm_termux_not_installed, to, false) : q instanceof C3388ci2 ? AT0.f(to, -1747153034, R.string.settings_core_perm_termux_wrong_build, to, false) : AT0.f(to, -1747150382, R.string.settings_core_perm_termux_default, to, false);
                    boolean b = TX2.b(q, C3138bi2.e);
                    String f2 = !TX2.b(q, c3138bi22) ? AT0.f(to, -1747143486, R.string.settings_core_get, to, false) : q instanceof C3388ci2 ? AT0.f(to, -1747140569, R.string.settings_core_perm_fix, to, false) : AT0.f(to, -1747138391, R.string.settings_core_perm_grant, to, false);
                    if (((String) interfaceC1367Nd14.getValue()) == null) {
                        str2 = (String) interfaceC1367Nd14.getValue();
                    } else if (c2663Zp13.h() != 0) {
                        str2 = "Testing: one command is on its way to Termux. This takes a few seconds.";
                    } else if (c2216Vh2 != null) {
                        str2 = c2216Vh2.a;
                    } else {
                        str = null;
                        String g3 = p13.g(R.string.settings_core_perm_test, to);
                        if (c2663Zp13.h() == 0) {
                            String str3 = c2216Vh2 != null ? c2216Vh2.b : null;
                            if (str3 == null) {
                                str3 = "";
                            }
                            if (str3.length() != 0) {
                                g3 = str3;
                            }
                        }
                        String str4 = g3;
                        if (c2663Zp13.h() != 0) {
                            c2663Zp1 = c2663Zp13;
                            interfaceC1367Nd1 = interfaceC1367Nd13;
                            interfaceC0439Ef02 = new V60((AS) interfaceC7329sT2, c2663Zp1, interfaceC1367Nd1, context2);
                        } else {
                            c2663Zp1 = c2663Zp13;
                            interfaceC1367Nd1 = interfaceC1367Nd13;
                            if (c2216Vh2 != null && c2216Vh2.c != 1) {
                                c2663Zp12 = c2663Zp1;
                                interfaceC1367Nd12 = interfaceC1367Nd1;
                                c3138bi2 = c3138bi22;
                                abstractC3639di2 = q;
                                interfaceC7329sT = interfaceC7329sT2;
                                context = context2;
                                interfaceC0439Ef02 = new C2571Ys1(c2216Vh2, q, c2887ai2, context2, interfaceC1367Nd14, interfaceC1367Nd16, interfaceC1367Nd15, r, interfaceC1367Nd12, (AS) interfaceC7329sT2, c2663Zp12);
                                h(g2, f, b, null, new C4659hn(abstractC3639di2, c2887ai2, context, interfaceC1367Nd14, interfaceC1367Nd16, interfaceC1367Nd15, r, interfaceC1367Nd12, (AS) interfaceC7329sT, c2663Zp12), f2, str, str4, interfaceC0439Ef02, to, 0, 8);
                                if (TX2.b(abstractC3639di2, c3138bi2)) {
                                    QJ2.b(0, to);
                                }
                            }
                        }
                        c2663Zp12 = c2663Zp1;
                        interfaceC1367Nd12 = interfaceC1367Nd1;
                        c3138bi2 = c3138bi22;
                        abstractC3639di2 = q;
                        interfaceC7329sT = interfaceC7329sT2;
                        context = context2;
                        h(g2, f, b, null, new C4659hn(abstractC3639di2, c2887ai2, context, interfaceC1367Nd14, interfaceC1367Nd16, interfaceC1367Nd15, r, interfaceC1367Nd12, (AS) interfaceC7329sT, c2663Zp12), f2, str, str4, interfaceC0439Ef02, to, 0, 8);
                        if (TX2.b(abstractC3639di2, c3138bi2)) {
                        }
                    }
                    str = str2;
                    String g32 = p13.g(R.string.settings_core_perm_test, to);
                    if (c2663Zp13.h() == 0) {
                    }
                    String str42 = g32;
                    if (c2663Zp13.h() != 0) {
                    }
                    c2663Zp12 = c2663Zp1;
                    interfaceC1367Nd12 = interfaceC1367Nd1;
                    c3138bi2 = c3138bi22;
                    abstractC3639di2 = q;
                    interfaceC7329sT = interfaceC7329sT2;
                    context = context2;
                    h(g2, f, b, null, new C4659hn(abstractC3639di2, c2887ai2, context, interfaceC1367Nd14, interfaceC1367Nd16, interfaceC1367Nd15, r, interfaceC1367Nd12, (AS) interfaceC7329sT, c2663Zp12), f2, str, str42, interfaceC0439Ef02, to, 0, 8);
                    if (TX2.b(abstractC3639di2, c3138bi2)) {
                    }
                }
            }
            c2216Vh2 = c2216Vh22;
            String g22 = p13.g(R.string.settings_core_perm_termux_title, to);
            C3138bi2 c3138bi222 = C3138bi2.f;
            String f3 = !TX2.b(q, c3138bi222) ? AT0.f(to, -1747156648, R.string.settings_core_perm_termux_not_installed, to, false) : q instanceof C3388ci2 ? AT0.f(to, -1747153034, R.string.settings_core_perm_termux_wrong_build, to, false) : AT0.f(to, -1747150382, R.string.settings_core_perm_termux_default, to, false);
            boolean b2 = TX2.b(q, C3138bi2.e);
            String f22 = !TX2.b(q, c3138bi222) ? AT0.f(to, -1747143486, R.string.settings_core_get, to, false) : q instanceof C3388ci2 ? AT0.f(to, -1747140569, R.string.settings_core_perm_fix, to, false) : AT0.f(to, -1747138391, R.string.settings_core_perm_grant, to, false);
            if (((String) interfaceC1367Nd14.getValue()) == null) {
            }
            str = str2;
            String g322 = p13.g(R.string.settings_core_perm_test, to);
            if (c2663Zp13.h() == 0) {
            }
            String str422 = g322;
            if (c2663Zp13.h() != 0) {
            }
            c2663Zp12 = c2663Zp1;
            interfaceC1367Nd12 = interfaceC1367Nd1;
            c3138bi2 = c3138bi222;
            abstractC3639di2 = q;
            interfaceC7329sT = interfaceC7329sT2;
            context = context2;
            h(g22, f3, b2, null, new C4659hn(abstractC3639di2, c2887ai2, context, interfaceC1367Nd14, interfaceC1367Nd16, interfaceC1367Nd15, r, interfaceC1367Nd12, (AS) interfaceC7329sT, c2663Zp12), f22, str, str422, interfaceC0439Ef02, to, 0, 8);
            if (TX2.b(abstractC3639di2, c3138bi2)) {
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(c2887ai2, interfaceC0439Ef0, i, 5);
        }
    }

    public static final void m(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, C2663Zp1 c2663Zp1) {
        int h = c2663Zp1.h() + 1;
        c2663Zp1.i(h);
        interfaceC1367Nd1.setValue(null);
        KX2.d(as, null, 0, new C2675Zs1(context, h, c2663Zp1, interfaceC1367Nd1, null), 3);
    }

    public static final void n(IW1 iw1, TO to, int i) {
        to.d0(1998271003);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-950318463);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(-950316479, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-950314620, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g("normal", c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(-950312543, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(-950310626, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        to.r(false);
        AbstractC6793qJ2.e(to, new J4(iw1, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd1, null), C0589Fq2.a);
        R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(351440741, to, new C6480p4(interfaceC1367Nd1, interfaceC1367Nd12, (AS) interfaceC7329sT, context, interfaceC1367Nd13, iw1, interfaceC1367Nd14, interfaceC1367Nd15)), to, 196608, 31);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3476d4(iw1, i, 3);
        }
    }

    public static final void o(int i, TO to) {
        to.d0(-1659799679);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC6802qM.b, to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:278:0x04ba, code lost:
    
        if (defpackage.TX2.b(r14.a, defpackage.C4905im.c) != false) goto L166;
     */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x09dc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(String str, String str2, boolean z, boolean z2, F3 f3, TO to, int i) {
        C6906qm c6906qm;
        Object singletonList;
        float f;
        EnumC2336Wl2 enumC2336Wl2;
        C9113zb1 c9113zb1;
        C9113zb1 c9113zb12;
        boolean z3;
        boolean z4;
        boolean z5;
        String str3;
        boolean z6;
        EnumC2336Wl2 enumC2336Wl22;
        boolean z7;
        C9113zb1 c9113zb13;
        float f2;
        InterfaceC1693Qh interfaceC1693Qh;
        String str4;
        EnumC2336Wl2 enumC2336Wl23;
        InterfaceC1693Qh interfaceC1693Qh2;
        float f4;
        boolean z8;
        int i2;
        String f5;
        EnumC2336Wl2 enumC2336Wl24;
        String f6;
        String str5 = str;
        boolean z9 = z2;
        to.d0(715795533);
        int i3 = (i & 14) == 0 ? (to.g(str5) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i3 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.h(z9) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= to.i(f3) ? 16384 : 8192;
        }
        if ((46811 & i3) == 9362 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(-953143362);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj0) {
                C4905im c4905im = C4905im.a;
                Q2 = AbstractC6217o03.g(C4905im.b, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(-953140334, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(I30.N, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-953137857, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-953135818, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-953133069, to, false);
            if (k4 == c0767Hj0) {
                k4 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-953127355, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
            to.r(false);
            EnumC2336Wl2 f7 = AbstractC4817iP2.f(to);
            C0362Dm c0362Dm = C0362Dm.a;
            InterfaceC1367Nd1 b = AbstractC6217o03.b(C0362Dm.d, to);
            to.b0(-953103319);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = AbstractC6217o03.g(M30.N, c7562tO2);
                to.l0(Q3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) Q3;
            to.r(false);
            AbstractC6793qJ2.e(to, new C6730q4(null, interfaceC1367Nd1, context), C0589Fq2.a);
            AbstractC6793qJ2.g(Integer.valueOf(((Number) interfaceC1367Nd15.getValue()).intValue()), (List) interfaceC1367Nd1.getValue(), (Set) b.getValue(), new C7229s4(null, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd17, context), to);
            C4905im c4905im2 = C4905im.a;
            List list = (List) interfaceC1367Nd1.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (TX2.b(((C6906qm) obj).b, str2)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C6906qm c6906qm2 = (C6906qm) next;
                if (z || !c6906qm2.g) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (!((C6906qm) next2).h) {
                    arrayList3.add(next2);
                }
            }
            List<C6906qm> k0 = SK.k0(arrayList3, AbstractC6467p03.a(C2085Ub.j0, C2085Ub.k0));
            String str6 = (z9 && (c6906qm = (C6906qm) SK.M(C4905im.c((List) interfaceC1367Nd1.getValue(), str5, str2, f7))) != null) ? c6906qm.a : null;
            List list2 = (List) interfaceC1367Nd1.getValue();
            to.b0(-953033951);
            boolean g = ((i3 & 896) == 256) | to.g(list2) | ((i3 & 112) == 32);
            Object Q4 = to.Q();
            if (g || Q4 == c0767Hj0) {
                GY gy = new GY(XT1.j(XT1.f(new C6390oi((List) interfaceC1367Nd1.getValue(), 1), new C8729y4(str2, 0, z)), G1.R).iterator());
                if (gy.hasNext()) {
                    Object next3 = gy.next();
                    if (gy.hasNext()) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(next3);
                        while (gy.hasNext()) {
                            arrayList4.add(gy.next());
                        }
                        Q4 = arrayList4;
                        to.l0(Q4);
                    } else {
                        singletonList = Collections.singletonList(next3);
                    }
                } else {
                    singletonList = H30.N;
                }
                Q4 = singletonList;
                to.l0(Q4);
            }
            List list3 = (List) Q4;
            to.r(false);
            C9113zb1 c9113zb14 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb14, 1.0f);
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            String str7 = str6;
            C2449Xo c2449Xo = C7363sb1.a0;
            C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            InterfaceC1693Qh interfaceC1693Qh3 = to.a;
            if (!(interfaceC1693Qh3 instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String g2 = p13.g(R.string.settings_core_adv_char_header, to);
            C1779Rc1 c1779Rc1 = C1779Rc1.T;
            C6655pl2 B = C1779Rc1.B();
            C1589Ph.a.a();
            EnumC2336Wl2 enumC2336Wl25 = f7;
            InterfaceC1693Qh interfaceC1693Qh4 = interfaceC1693Qh3;
            String str8 = str7;
            C2449Xo c2449Xo2 = c2449Xo;
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
            float f8 = 8;
            AbstractC8216w03.a(to, d.f(c9113zb14, f8));
            to.b0(-467004074);
            if (z9) {
                if (!k0.isEmpty()) {
                    Iterator it3 = k0.iterator();
                    while (it3.hasNext()) {
                        enumC2336Wl24 = enumC2336Wl25;
                        if (w((C6906qm) it3.next(), z9, enumC2336Wl24) == null) {
                            f6 = AT0.f(to, -466979027, R.string.settings_core_adv_char_free_note, to, false);
                            break;
                        }
                        enumC2336Wl25 = enumC2336Wl24;
                    }
                }
                enumC2336Wl24 = enumC2336Wl25;
                to.b0(-466976507);
                f6 = AbstractC4817iP2.e(EnumC2336Wl2.O, to);
                to.r(false);
                String str9 = f6;
                C6655pl2 y = c1779Rc1.y();
                C1589Ph.a.a();
                enumC2336Wl2 = enumC2336Wl24;
                f = f8;
                AbstractC2020Tk2.b(str9, a.n(c9113zb14, 12, 2), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, y, to, 48, 0, 65528);
                c9113zb1 = c9113zb14;
                AbstractC8216w03.a(to, d.f(c9113zb1, 6));
            } else {
                f = f8;
                enumC2336Wl2 = enumC2336Wl25;
                c9113zb1 = c9113zb14;
            }
            to.r(false);
            to.b0(-466966795);
            if (k0.isEmpty()) {
                String g3 = p13.g(R.string.settings_core_adv_char_none, to);
                C6655pl2 y2 = c1779Rc1.y();
                C1589Ph.a.a();
                c9113zb12 = c9113zb1;
                AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, y2, to, 0, 0, 65530);
                z3 = false;
            } else {
                c9113zb12 = c9113zb1;
                z3 = false;
            }
            to.r(z3);
            to.b0(-466903302);
            for (C6906qm c6906qm3 : k0) {
                if (z9) {
                    str3 = str8;
                    z6 = TX2.b(c6906qm3.a, str3);
                } else {
                    str3 = str8;
                    if (!TX2.b(c6906qm3.a, str5)) {
                        if (AbstractC2396Xa2.p(str)) {
                            C4905im c4905im3 = C4905im.a;
                        }
                        z6 = z3;
                    }
                    z6 = true;
                }
                boolean b2 = TX2.b(((Map) interfaceC1367Nd12.getValue()).get(c6906qm3.a), Boolean.TRUE);
                String str10 = (String) interfaceC1367Nd13.getValue();
                String str11 = c6906qm3.a;
                boolean b3 = TX2.b(str10, str11);
                boolean z10 = (b3 || ((Set) b.getValue()).contains(str11)) ? true : z3;
                if (b2 && !z10 && ((Set) interfaceC1367Nd17.getValue()).contains(str11)) {
                    enumC2336Wl22 = enumC2336Wl2;
                    if (w(c6906qm3, z9, enumC2336Wl22) == null) {
                        c9113zb13 = c9113zb12;
                        f2 = 1.0f;
                        z7 = true;
                        InterfaceC0216Cb1 d2 = d.d(c9113zb13, f2);
                        float f9 = 18;
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        boolean z11 = !z10;
                        C9113zb1 c9113zb15 = c9113zb13;
                        EnumC2336Wl2 enumC2336Wl26 = enumC2336Wl22;
                        boolean z12 = z6;
                        String str12 = str3;
                        C1779Rc1 c1779Rc12 = c1779Rc1;
                        float f10 = 10;
                        float f11 = 12;
                        InterfaceC0216Cb1 n2 = a.n(androidx.compose.foundation.a.e(LZ2.f(d2, AbstractC6304oM1.b(C1589Ph.b().O * f9)), z11, null, null, new C7479t4(c6906qm3, z2, enumC2336Wl22, f3, interfaceC1367Nd16, interfaceC1367Nd12, interfaceC7329sT, interfaceC1367Nd13, b, interfaceC1367Nd14, context, interfaceC1367Nd15), 6), f11, f10);
                        C2553Yo c2553Yo = C7363sb1.Y;
                        C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                        int i5 = to.P;
                        InterfaceC3431ct1 n3 = to.n();
                        InterfaceC0216Cb1 h2 = CP0.h(to, n2);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo02 = JO.b;
                        interfaceC1693Qh = interfaceC1693Qh4;
                        if (interfaceC1693Qh instanceof InterfaceC1693Qh) {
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
                        YQ2.c(to, c6060nO2, b4);
                        C6060nO c6060nO3 = JO.e;
                        YQ2.c(to, c6060nO3, n3);
                        C6060nO c6060nO4 = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                            AbstractC4244g8.n(i5, to, i5, c6060nO4);
                        }
                        C6060nO c6060nO5 = JO.d;
                        YQ2.c(to, c6060nO5, h2);
                        e(c6906qm3, z12, to, 8);
                        AbstractC8216w03.a(to, d.p(c9113zb15, f11));
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                        C2449Xo c2449Xo3 = c2449Xo2;
                        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo3, to, 0);
                        int i6 = to.P;
                        InterfaceC3431ct1 n4 = to.n();
                        InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
                        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo02);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, c6060nO2, a2);
                        YQ2.c(to, c6060nO3, n4);
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                            AbstractC4244g8.n(i6, to, i6, c6060nO4);
                        }
                        YQ2.c(to, c6060nO5, h3);
                        C6655pl2 v = c1779Rc12.v();
                        c1589Ph.a();
                        AbstractC2020Tk2.b(c6906qm3.c, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, v, to, 0, 3120, 55290);
                        if (z7) {
                            str4 = AT0.f(to, -1425670778, R.string.settings_core_adv_char_redo, to, false);
                        } else if (z10) {
                            to.b0(-1245857377);
                            InterfaceC1090Km interfaceC1090Km = b3 ? (InterfaceC1090Km) interfaceC1367Nd14.getValue() : null;
                            if (interfaceC1090Km instanceof C0882Im) {
                                to.b0(-1425657608);
                                C0882Im c0882Im = (C0882Im) interfaceC1090Km;
                                str4 = p13.h(R.string.settings_core_downloading_n_of_m, new Object[]{String.valueOf(c0882Im.a + 1), String.valueOf(c0882Im.b)}, to);
                                to.r(false);
                            } else {
                                str4 = AT0.f(to, -1425653212, R.string.settings_core_downloading, to, false);
                            }
                            to.r(false);
                        } else {
                            str4 = c6906qm3.d;
                            if (b2) {
                                to.b0(-1425649699);
                                to.r(false);
                            } else {
                                to.b0(-1425643739);
                                List m = TK.m(str4, p13.g(R.string.settings_core_adv_char_not_downloaded, to));
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj2 : m) {
                                    if (!AbstractC2396Xa2.p((String) obj2)) {
                                        arrayList5.add(obj2);
                                    }
                                }
                                str4 = SK.R(arrayList5, " · ", null, null, null, 62);
                                to.r(false);
                            }
                        }
                        C6655pl2 y3 = c1779Rc12.y();
                        C1589Ph c1589Ph2 = C1589Ph.a;
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(str4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, y3, to, 0, 3120, 55290);
                        to.r(true);
                        C8803yM1 b5 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                        int i7 = to.P;
                        InterfaceC3431ct1 n5 = to.n();
                        InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb15);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo03 = JO.b;
                        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo03);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, JO.f, b5);
                        YQ2.c(to, JO.e, n5);
                        C6060nO c6060nO6 = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                            AbstractC4244g8.n(i7, to, i7, c6060nO6);
                        }
                        YQ2.c(to, JO.d, h4);
                        z9 = z2;
                        a(0, to, w(c6906qm3, z9, enumC2336Wl26) == null);
                        AbstractC4817iP2.b(c6906qm3.f, null, to, 0);
                        if (w(c6906qm3, z9, enumC2336Wl26) != null) {
                            to.b0(-1244300402);
                            to.r(false);
                            enumC2336Wl23 = enumC2336Wl26;
                            interfaceC1693Qh2 = interfaceC1693Qh;
                            f4 = f;
                            z8 = true;
                            z3 = false;
                        } else {
                            int i8 = R.string.settings_core_retry;
                            if (b2) {
                                enumC2336Wl23 = enumC2336Wl26;
                                interfaceC1693Qh2 = interfaceC1693Qh;
                                float f12 = f;
                                if (z7) {
                                    to.b0(-1242481818);
                                    AbstractC8216w03.a(to, d.p(c9113zb15, f12));
                                    String g4 = p13.g(R.string.settings_core_retry, to);
                                    C6655pl2 y4 = c1779Rc12.y();
                                    c1589Ph2.a();
                                    long j = C1589Ph.c().k;
                                    c1589Ph2.a();
                                    f4 = f12;
                                    AbstractC2020Tk2.b(g4, a.n(androidx.compose.foundation.a.e(LZ2.f(c9113zb15, AbstractC6304oM1.b(C1589Ph.b().O * f9)), false, null, null, new C7729u4(f3, c6906qm3, interfaceC7329sT, interfaceC1367Nd13, b, interfaceC1367Nd14, context, interfaceC1367Nd15, 1), 7), f10, 6), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, y4, to, 0, 3072, 57336);
                                    z3 = false;
                                    to.r(false);
                                } else {
                                    z3 = false;
                                    f4 = f12;
                                    if (z12) {
                                        to.b0(-1241774646);
                                        AbstractC8216w03.a(to, d.p(c9113zb15, f4));
                                        C1854Rv0 q = M03.q();
                                        String g5 = p13.g(R.string.settings_core_selected, to);
                                        c1589Ph2.a();
                                        AbstractC0699Gs0.a(q, g5, d.l(c9113zb15, 20), C1589Ph.c().k, to, 384, 0);
                                        to.r(false);
                                    } else {
                                        to.b0(-1241347280);
                                        to.r(false);
                                    }
                                }
                                z8 = true;
                            } else {
                                to.b0(-1244217570);
                                InterfaceC1090Km interfaceC1090Km2 = (InterfaceC1090Km) interfaceC1367Nd14.getValue();
                                C0986Jm c0986Jm = interfaceC1090Km2 instanceof C0986Jm ? (C0986Jm) interfaceC1090Km2 : null;
                                if (z10) {
                                    to.b0(-1244074957);
                                    to.r(false);
                                    f5 = "…";
                                } else {
                                    if (c0986Jm == null || ((String) interfaceC1367Nd13.getValue()) != null) {
                                        i2 = -1425585604;
                                        i8 = R.string.settings_core_get;
                                    } else {
                                        i2 = -1425602786;
                                    }
                                    f5 = AT0.f(to, i2, i8, to, false);
                                }
                                float f13 = f;
                                AbstractC8216w03.a(to, d.p(c9113zb15, f13));
                                C6655pl2 y5 = c1779Rc12.y();
                                c1589Ph2.a();
                                long j2 = C1589Ph.c().k;
                                c1589Ph2.a();
                                InterfaceC0216Cb1 n6 = a.n(androidx.compose.foundation.a.e(LZ2.f(c9113zb15, AbstractC6304oM1.b(C1589Ph.b().O * f9)), z11, null, null, new C7729u4(f3, c6906qm3, interfaceC7329sT, interfaceC1367Nd13, b, interfaceC1367Nd14, context, interfaceC1367Nd15, 0), 6), f10, 6);
                                f4 = f13;
                                interfaceC1693Qh2 = interfaceC1693Qh;
                                enumC2336Wl23 = enumC2336Wl26;
                                AbstractC2020Tk2.b(f5, n6, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, y5, to, 0, 3072, 57336);
                                to.r(false);
                                z3 = false;
                                z8 = true;
                            }
                        }
                        to.r(z8);
                        to.r(z8);
                        c9113zb12 = c9113zb15;
                        f = f4;
                        enumC2336Wl2 = enumC2336Wl23;
                        c2449Xo2 = c2449Xo3;
                        str8 = str12;
                        c1779Rc1 = c1779Rc12;
                        str5 = str;
                        interfaceC1693Qh4 = interfaceC1693Qh2;
                    }
                } else {
                    enumC2336Wl22 = enumC2336Wl2;
                }
                z7 = z3;
                c9113zb13 = c9113zb12;
                f2 = 1.0f;
                InterfaceC0216Cb1 d22 = d.d(c9113zb13, f2);
                float f92 = 18;
                C1589Ph c1589Ph3 = C1589Ph.a;
                c1589Ph3.a();
                boolean z112 = !z10;
                C9113zb1 c9113zb152 = c9113zb13;
                EnumC2336Wl2 enumC2336Wl262 = enumC2336Wl22;
                boolean z122 = z6;
                String str122 = str3;
                C1779Rc1 c1779Rc122 = c1779Rc1;
                float f102 = 10;
                float f112 = 12;
                InterfaceC0216Cb1 n22 = a.n(androidx.compose.foundation.a.e(LZ2.f(d22, AbstractC6304oM1.b(C1589Ph.b().O * f92)), z112, null, null, new C7479t4(c6906qm3, z2, enumC2336Wl22, f3, interfaceC1367Nd16, interfaceC1367Nd12, interfaceC7329sT, interfaceC1367Nd13, b, interfaceC1367Nd14, context, interfaceC1367Nd15), 6), f112, f102);
                C2553Yo c2553Yo2 = C7363sb1.Y;
                C8803yM1 b42 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo2, to, 48);
                int i52 = to.P;
                InterfaceC3431ct1 n32 = to.n();
                InterfaceC0216Cb1 h22 = CP0.h(to, n22);
                KO.f.getClass();
                C0995Jo0 c0995Jo022 = JO.b;
                interfaceC1693Qh = interfaceC1693Qh4;
                if (interfaceC1693Qh instanceof InterfaceC1693Qh) {
                }
            }
            C1779Rc1 c1779Rc13 = c1779Rc1;
            EnumC2336Wl2 enumC2336Wl27 = enumC2336Wl2;
            float f14 = f;
            C9113zb1 c9113zb16 = c9113zb12;
            to.r(z3);
            InterfaceC1090Km interfaceC1090Km3 = (InterfaceC1090Km) interfaceC1367Nd14.getValue();
            C0986Jm c0986Jm2 = interfaceC1090Km3 instanceof C0986Jm ? (C0986Jm) interfaceC1090Km3 : null;
            if (c0986Jm2 == null || ((String) interfaceC1367Nd13.getValue()) != null) {
                c0986Jm2 = null;
            }
            to.b0(-466639210);
            if (c0986Jm2 == null) {
                z4 = z3;
            } else {
                C6655pl2 y6 = c1779Rc13.y();
                C1589Ph.a.a();
                AbstractC2020Tk2.b(c0986Jm2.a, a.o(c9113zb16, 12, 0.0f, 2), C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, y6, to, 48, 0, 65528);
                z4 = false;
            }
            to.r(z4);
            C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC1367Nd16.getValue();
            to.b0(-466631533);
            if (c1727Qp1 != null) {
                String str13 = (String) c1727Qp1.N;
                EnumC2336Wl2 enumC2336Wl28 = (EnumC2336Wl2) c1727Qp1.O;
                to.b0(-1678199676);
                Object Q5 = to.Q();
                if (Q5 == c0767Hj0) {
                    Q5 = new r(interfaceC1367Nd16, 5);
                    to.l0(Q5);
                }
                to.r(z4);
                AbstractC4072fR2.a(str13, enumC2336Wl28, enumC2336Wl27, (InterfaceC0439Ef0) Q5, to, 3072);
            }
            to.r(z4);
            to.b0(-466626833);
            if (!list3.isEmpty()) {
                AbstractC8216w03.a(to, d.f(c9113zb16, f14));
                String f15 = p13.f(R.plurals.settings_core_adv_char_elsewhere, list3.size(), new Object[]{SK.R(list3, ", ", null, null, null, 62)}, to);
                C6655pl2 y7 = c1779Rc13.y();
                C1589Ph.a.a();
                long j3 = C1589Ph.c().q;
                InterfaceC0216Cb1 o = a.o(c9113zb16, 12, 0.0f, 2);
                z5 = z4;
                AbstractC2020Tk2.b(f15, o, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, y7, to, 48, 0, 65528);
            } else {
                z5 = z4;
            }
            to.r(z5);
            to.r(true);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new KA(str, str2, z, z2, f3, i);
        }
    }

    public static final void q(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context, InterfaceC1367Nd1 interfaceC1367Nd14, C6906qm c6906qm) {
        if (((String) interfaceC1367Nd1.getValue()) != null) {
            return;
        }
        Set set = (Set) interfaceC1367Nd12.getValue();
        String str = c6906qm.a;
        if (set.contains(str)) {
            return;
        }
        interfaceC1367Nd1.setValue(str);
        interfaceC1367Nd13.setValue(null);
        KX2.d(interfaceC7329sT, null, 0, new C8479x4(c6906qm, null, interfaceC1367Nd13, interfaceC1367Nd1, interfaceC1367Nd14, context), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z2, boolean z3, TO to, int i, int i2) {
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        boolean z6;
        C5276kF1 v;
        to.d0(1108534686);
        if ((i & 14) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            z4 = z2;
            i3 |= to.h(z4) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 7168) == 0) {
                z5 = z3;
                i3 |= to.h(z5) ? 2048 : 1024;
                if ((i3 & 5851) == 1170 || !to.F()) {
                    boolean z7 = i5 != 0 ? false : z4;
                    boolean z8 = i4 != 0 ? false : z5;
                    int i6 = i3 << 3;
                    AbstractC5106jZ2.l(p13.g(R.string.settings_core_adv_floating_label, to), z, interfaceC0543Ff0, z7 ? AT0.f(to, -823346989, R.string.settings_core_adv_floating_sub_standin, to, false) : z8 ? AT0.f(to, -823344205, R.string.settings_core_adv_floating_sub_general, to, false) : AT0.f(to, -823341521, R.string.settings_core_adv_floating_sub_orb, to, false), null, false, "behaviour.floating_orb", to, (i6 & 112) | 1572864 | (i6 & 896), 48);
                    z6 = z7;
                    z5 = z8;
                } else {
                    to.V();
                    z6 = z4;
                }
                v = to.v();
                if (v != null) {
                    v.d = new C4(z, interfaceC0543Ff0, z6, z5, i, i2);
                    return;
                }
                return;
            }
            z5 = z3;
            if ((i3 & 5851) == 1170) {
            }
            if (i5 != 0) {
            }
            if (i4 != 0) {
            }
            int i62 = i3 << 3;
            AbstractC5106jZ2.l(p13.g(R.string.settings_core_adv_floating_label, to), z, interfaceC0543Ff0, z7 ? AT0.f(to, -823346989, R.string.settings_core_adv_floating_sub_standin, to, false) : z8 ? AT0.f(to, -823344205, R.string.settings_core_adv_floating_sub_general, to, false) : AT0.f(to, -823341521, R.string.settings_core_adv_floating_sub_orb, to, false), null, false, "behaviour.floating_orb", to, (i62 & 112) | 1572864 | (i62 & 896), 48);
            z6 = z7;
            z5 = z8;
            v = to.v();
            if (v != null) {
            }
        }
        z4 = z2;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z5 = z3;
        if ((i3 & 5851) == 1170) {
        }
        if (i5 != 0) {
        }
        if (i4 != 0) {
        }
        int i622 = i3 << 3;
        AbstractC5106jZ2.l(p13.g(R.string.settings_core_adv_floating_label, to), z, interfaceC0543Ff0, z7 ? AT0.f(to, -823346989, R.string.settings_core_adv_floating_sub_standin, to, false) : z8 ? AT0.f(to, -823344205, R.string.settings_core_adv_floating_sub_general, to, false) : AT0.f(to, -823341521, R.string.settings_core_adv_floating_sub_orb, to, false), null, false, "behaviour.floating_orb", to, (i622 & 112) | 1572864 | (i622 & 896), 48);
        z6 = z7;
        z5 = z8;
        v = to.v();
        if (v != null) {
        }
    }

    public static final void s(int i, C2663Zp1 c2663Zp1) {
        c2663Zp1.i(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(AbstractC3639di2 abstractC3639di2, C2887ai2 c2887ai2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C6315oP0 c6315oP0, InterfaceC1367Nd1 interfaceC1367Nd14, AS as, C2663Zp1 c2663Zp1, int i) {
        Object rk1;
        String d0;
        String str;
        String str2;
        String d02;
        C2216Vh2 c2216Vh2 = null;
        interfaceC1367Nd1.setValue(null);
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            return;
        }
        boolean z = true;
        if (C == 1) {
            C2112Uh2 c2112Uh2 = C2112Uh2.a;
            interfaceC1367Nd12.setValue(Boolean.valueOf(C2112Uh2.e(context)));
            interfaceC1367Nd13.setValue(Long.valueOf(SystemClock.elapsedRealtime()));
            try {
                c6315oP0.b("com.termux.permission.RUN_COMMAND");
                rk1 = C0589Fq2.a;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                File file = W5.a;
                C3138bi2 c3138bi2 = C3138bi2.b;
                d0 = UG.d0("tap", c3138bi2, 0L, c2887ai2, null);
                W5.c(d0);
                interfaceC1367Nd14.setValue(UG.p(c3138bi2));
                return;
            }
            return;
        }
        if (C == 6) {
            m(as, interfaceC1367Nd14, context, c2663Zp1);
            return;
        }
        if (((C2216Vh2) interfaceC1367Nd14.getValue()) == null && abstractC3639di2 != null) {
            File file2 = W5.a;
            d02 = UG.d0("tap", abstractC3639di2, 0L, c2887ai2, null);
            W5.c(d02);
        }
        C2112Uh2 c2112Uh22 = C2112Uh2.a;
        switch (AbstractC8195vw.C(i)) {
            case 0:
            case 1:
            case 6:
                if (!z) {
                    switch (AbstractC8195vw.C(i)) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            break;
                        case 7:
                            c2216Vh2 = new C2216Vh2("The line is copied and Termux was opened. In Termux: press and hold on the screen, tap Paste, then Enter. When that is done, tap Test.", 7, "Test");
                            break;
                        case 8:
                            c2216Vh2 = new C2216Vh2("Termux was opened. Leave it running in the background, then tap Test.", 7, "Test");
                            break;
                        default:
                            throw new RuntimeException();
                    }
                    if (c2216Vh2 != null) {
                        interfaceC1367Nd14.setValue(c2216Vh2);
                        return;
                    }
                    return;
                }
                switch (AbstractC8195vw.C(i)) {
                    case 0:
                    case 1:
                    case 6:
                        str = "";
                        break;
                    case 2:
                        str = "This phone would not open that page. Open Settings, then Apps, then Maya, then Permissions, by hand.";
                        break;
                    case 3:
                        str = "No browser opened. Type this address into one: f-droid.org/packages/com.termux";
                        break;
                    case 4:
                        str = "The download could not start from here. Get Termux from F-Droid instead: f-droid.org/packages/com.termux (not the Play Store version).";
                        break;
                    case 5:
                        str = "This phone would not open Termux's page. Open Settings, then Apps, then Termux, and uninstall it there.";
                        break;
                    case 7:
                        str = "That could not be done from here. Open Termux yourself and type this line, then Enter: ".concat("mkdir -p ~/.termux && echo 'allow-external-apps = true' >> ~/.termux/termux.properties && termux-reload-settings");
                        break;
                    case 8:
                        str = "Termux could not be opened from here. Open it yourself, then come back and tap Test.";
                        break;
                    default:
                        throw new RuntimeException();
                }
                interfaceC1367Nd1.setValue(str);
                return;
            case 2:
                z = C2112Uh2.d(context, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)));
                break;
            case 3:
                z = C2112Uh2.d(context, new Intent("android.intent.action.VIEW", Uri.parse("https://f-droid.org/packages/com.termux/")));
                break;
            case 4:
                C7892ui2 c7892ui2 = C7892ui2.a;
                C7892ui2.j(context, C2112Uh2.a(context));
                break;
            case 5:
                z = C2112Uh2.d(context, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", "com.termux", null)));
                break;
            case 7:
                z = C2112Uh2.g(context);
                break;
            case 8:
                C4395gj2 c4395gj2 = C4395gj2.a;
                z = C4395gj2.k(context);
                break;
            default:
                throw new RuntimeException();
        }
        File file3 = W5.a;
        switch (i) {
            case 1:
                str2 = "NONE";
                break;
            case 2:
                str2 = "ASK";
                break;
            case 3:
                str2 = "APP_SETTINGS";
                break;
            case 4:
                str2 = "GET_TERMUX";
                break;
            case 5:
                str2 = "DOWNLOAD_TERMUX";
                break;
            case 6:
                str2 = "REMOVE_TERMUX";
                break;
            case 7:
                str2 = "TEST";
                break;
            case 8:
                str2 = "PASTE_LINE";
                break;
            case 9:
                str2 = "OPEN_TERMUX";
                break;
            default:
                throw null;
        }
        W5.c("TERMUX cure " + str2 + " opened=" + z);
        if (!z) {
        }
    }

    public static final void u(String str, F3 f3, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        boolean z;
        Object obj;
        Object obj2;
        to.d0(-1523974403);
        int i2 = (i & 14) == 0 ? (to.g(str) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= to.i(f3) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            Object obj3 = OO.a;
            if (Q == obj3) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(2048144622);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == obj3) {
                Q2 = AbstractC6217o03.g(C4905im.b, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(2048147650, to, false);
            if (k == obj3) {
                k = AbstractC6217o03.g(I30.N, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(2048150127, to, false);
            if (k2 == obj3) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(2048152166, to, false);
            if (k3 == obj3) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(2048154915, to, false);
            if (k4 == obj3) {
                k4 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(2048156711, to, false);
            if (k5 == obj3) {
                k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(2048158453, to, false);
            if (k6 == obj3) {
                k6 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
            to.r(false);
            EnumC2336Wl2 f = AbstractC4817iP2.f(to);
            AbstractC6793qJ2.e(to, new Q4(context, interfaceC0543Ff0, interfaceC1367Nd16, interfaceC1367Nd1, null), C0589Fq2.a);
            AbstractC6793qJ2.f(Integer.valueOf(((Number) interfaceC1367Nd15.getValue()).intValue()), (List) interfaceC1367Nd1.getValue(), new S4(null, interfaceC1367Nd1, interfaceC1367Nd12, context), to);
            Object obj4 = (List) interfaceC1367Nd1.getValue();
            boolean booleanValue = ((Boolean) interfaceC1367Nd16.getValue()).booleanValue();
            to.b0(2048192107);
            boolean g = to.g(obj4) | to.h(booleanValue);
            Object Q3 = to.Q();
            if (g || Q3 == obj3) {
                List list = (List) interfaceC1367Nd1.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : list) {
                    if (((C6906qm) obj5).h) {
                        arrayList.add(obj5);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    C6906qm c6906qm = (C6906qm) next;
                    if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue() || !c6906qm.g) {
                        arrayList2.add(next);
                    }
                }
                z = false;
                Q3 = SK.k0(arrayList2, AbstractC6467p03.a(G1.S, G1.T));
                to.l0(Q3);
            } else {
                z = false;
            }
            List list2 = (List) Q3;
            to.r(z);
            to.b0(2048207444);
            boolean g2 = to.g(list2);
            Object Q4 = to.Q();
            Object obj6 = Q4;
            if (g2 || Q4 == obj3) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj7 : list2) {
                    if (((C6906qm) obj7).i) {
                        arrayList3.add(obj7);
                    }
                }
                to.l0(arrayList3);
                obj6 = arrayList3;
            }
            List list3 = (List) obj6;
            to.r(false);
            to.b0(2048209493);
            boolean g3 = to.g(list2);
            Object Q5 = to.Q();
            if (g3 || Q5 == obj3) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj8 : list2) {
                    if (!((C6906qm) obj8).i) {
                        arrayList4.add(obj8);
                    }
                }
                to.l0(arrayList4);
                obj = arrayList4;
            } else {
                obj = Q5;
            }
            List list4 = (List) obj;
            to.r(false);
            C5802mM o = AbstractC1416Np2.o(862743393, to, new V4(str, f, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, f3, (AS) interfaceC7329sT, interfaceC1367Nd17, context, interfaceC1367Nd15));
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 q = a.q(d.d(c9113zb1, 1.0f), 0.0f, 4, 0.0f, 0.0f, 13);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, q);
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String g4 = p13.g(R.string.settings_core_adv_wp_who, to);
            C6655pl2 B = C1779Rc1.B();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            float f2 = 12;
            AbstractC2020Tk2.b(g4, a.o(c9113zb1, f2, 0.0f, 2), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 48, 0, 65528);
            AbstractC8216w03.a(to, d.f(c9113zb1, 6));
            boolean p = AbstractC2396Xa2.p(str);
            to.b0(816702036);
            boolean z2 = (i3 & 112) == 32;
            Object Q6 = to.Q();
            if (z2 || Q6 == obj3) {
                obj2 = obj3;
                Q6 = new C4475h3(1, f3);
                to.l0(Q6);
            } else {
                obj2 = obj3;
            }
            to.r(false);
            g(p, (InterfaceC0439Ef0) Q6, to, 0);
            String g5 = p13.g(R.string.settings_core_adv_wp_own, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            Object obj9 = obj2;
            AbstractC2020Tk2.b(g5, a.p(c9113zb1, f2, f2, f2, 2), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65528);
            to.b0(816714369);
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                o.i((C6906qm) it2.next(), to, 56);
            }
            to.r(false);
            to.b0(816715584);
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                o.i((C6906qm) it3.next(), to, 56);
            }
            to.r(false);
            InterfaceC1090Km interfaceC1090Km = (InterfaceC1090Km) interfaceC1367Nd14.getValue();
            C0986Jm c0986Jm = interfaceC1090Km instanceof C0986Jm ? (C0986Jm) interfaceC1090Km : null;
            if (c0986Jm == null || ((String) interfaceC1367Nd13.getValue()) != null) {
                c0986Jm = null;
            }
            to.b0(816719462);
            if (c0986Jm != null) {
                C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(c0986Jm.a, a.o(c9113zb1, f2, 0.0f, 2), C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 48, 0, 65528);
            }
            to.r(false);
            C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC1367Nd17.getValue();
            to.b0(816727139);
            if (c1727Qp1 != null) {
                String str2 = (String) c1727Qp1.N;
                EnumC2336Wl2 enumC2336Wl2 = (EnumC2336Wl2) c1727Qp1.O;
                to.b0(-1023796140);
                Object Q7 = to.Q();
                if (Q7 == obj9) {
                    Q7 = new r(interfaceC1367Nd17, 6);
                    to.l0(Q7);
                }
                to.r(false);
                AbstractC4072fR2.a(str2, enumC2336Wl2, f, (InterfaceC0439Ef0) Q7, to, 3072);
            }
            to.r(false);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) str, (Object) f3, (Object) interfaceC0543Ff0, i, 2);
        }
    }

    public static final void v(String str, String str2, boolean z, boolean z2, C6906qm c6906qm, String str3, boolean z3, U4 u4, TO to, int i) {
        C6060nO c6060nO;
        long j;
        C6060nO c6060nO2;
        C6060nO c6060nO3;
        C6060nO c6060nO4;
        float f;
        float f2;
        boolean z4;
        boolean z5;
        boolean z6;
        to.d0(990624377);
        C9113zb1 c9113zb1 = C9113zb1.b;
        InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        InterfaceC0216Cb1 f3 = LZ2.f(d, AbstractC6304oM1.b(C1589Ph.b().O * 18));
        to.b0(101124958);
        boolean z7 = (((i & 29360128) ^ 12582912) > 8388608 && to.g(u4)) || (i & 12582912) == 8388608;
        Object Q = to.Q();
        if (z7 || Q == OO.a) {
            Q = new D4(u4, 1);
            to.l0(Q);
        }
        to.r(false);
        float f4 = 8;
        float f5 = 12;
        InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(f3, z2, null, null, (InterfaceC0439Ef0) Q, 6), f5, f4);
        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i2 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, n);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z8 = to.a instanceof InterfaceC1693Qh;
        if (!z8) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        C6060nO c6060nO5 = JO.f;
        YQ2.c(to, c6060nO5, b);
        C6060nO c6060nO6 = JO.e;
        YQ2.c(to, c6060nO6, n2);
        C6060nO c6060nO7 = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO7);
        }
        C6060nO c6060nO8 = JO.d;
        YQ2.c(to, c6060nO8, h);
        if (c6906qm != null) {
            to.b0(-941024133);
            e(c6906qm, z, to, ((i >> 3) & 112) | 8);
            to.r(false);
            c6060nO3 = c6060nO5;
            c6060nO2 = c6060nO6;
            f = f5;
            c6060nO4 = c6060nO7;
            f2 = f4;
            z4 = z8;
            z5 = true;
        } else {
            to.b0(-940942758);
            InterfaceC0216Cb1 l = d.l(c9113zb1, 44);
            C6054nM1 c6054nM1 = AbstractC6304oM1.a;
            InterfaceC0216Cb1 f6 = LZ2.f(l, c6054nM1);
            c1589Ph.a();
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(f6, C1589Ph.c().i, PO2.a);
            float f7 = z ? 2 : 1;
            if (z) {
                c1589Ph.a();
                c6060nO = c6060nO5;
                j = C1589Ph.c().k;
            } else {
                c6060nO = c6060nO5;
                c1589Ph.a();
                j = C1589Ph.c().j;
            }
            InterfaceC0216Cb1 c = BX2.c(f7, j, b2, c6054nM1);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c);
            if (!z8) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO9 = c6060nO;
            YQ2.c(to, c6060nO9, e);
            YQ2.c(to, c6060nO6, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO7);
            }
            YQ2.c(to, c6060nO8, h2);
            C1854Rv0 e2 = AbstractC9086zU2.e();
            c1589Ph.a();
            c6060nO2 = c6060nO6;
            c6060nO3 = c6060nO9;
            c6060nO4 = c6060nO7;
            f = f5;
            f2 = f4;
            z4 = z8;
            z5 = true;
            AbstractC0699Gs0.a(e2, null, d.l(c9113zb1, 20), C1589Ph.c().q, to, 432, 0);
            to.r(true);
            to.r(false);
        }
        AbstractC8216w03.a(to, d.p(c9113zb1, f));
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), z5);
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i4 = to.P;
        InterfaceC3431ct1 n4 = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
        if (!z4) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO3, a);
        YQ2.c(to, c6060nO2, n4);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
            AbstractC4244g8.n(i4, to, i4, c6060nO4);
        }
        YQ2.c(to, c6060nO8, h3);
        C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
        c1589Ph.a();
        AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, I, to, i & 14, 3120, 55290);
        C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
        c1589Ph.a();
        AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, I2, to, (i >> 3) & 14, 3120, 55290);
        to.r(z5);
        to.b0(246792030);
        if (c6906qm != null) {
            a((i >> 18) & 14, to, z3);
            z6 = false;
            AbstractC4817iP2.b(c6906qm.f, null, to, 0);
            AbstractC8216w03.a(to, d.p(c9113zb1, f2));
        } else {
            z6 = false;
        }
        to.r(z6);
        if (AbstractC2396Xa2.p(str3) ^ z5) {
            to.b0(-939206634);
            C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(str3, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, (i >> 15) & 14, 0, 65530);
            to.r(false);
        } else if (z) {
            to.b0(-939090539);
            C1854Rv0 q = M03.q();
            String g = p13.g(R.string.settings_core_selected, to);
            c1589Ph.a();
            AbstractC0699Gs0.a(q, g, d.l(c9113zb1, 20), C1589Ph.c().k, to, 384, 0);
            to.r(false);
        } else {
            to.b0(-938847406);
            to.r(false);
        }
        to.r(z5);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new W4(str, str2, z, z2, c6906qm, str3, z3, u4, i);
        }
    }

    public static final EnumC2336Wl2 w(C6906qm c6906qm, boolean z, EnumC2336Wl2 enumC2336Wl2) {
        Set set = AbstractC1508Om2.a;
        EnumC2336Wl2 b = AbstractC1508Om2.b(c6906qm.f);
        EnumC2336Wl2 enumC2336Wl22 = EnumC2336Wl2.N;
        if (z && b != enumC2336Wl22) {
            enumC2336Wl22 = EnumC2336Wl2.O;
        }
        if (enumC2336Wl22.compareTo(b) >= 0) {
            b = enumC2336Wl22;
        }
        if (enumC2336Wl2.a(b)) {
            return null;
        }
        return b;
    }

    public static C5186jt2 x(C5186jt2 c5186jt2, C5186jt2 c5186jt22) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(c5186jt2.a.a);
        for (Map.Entry entry : c5186jt22.a.a.entrySet()) {
            String str = (String) entry.getKey();
            VC1 vc1 = (VC1) entry.getValue();
            VC1 vc12 = (VC1) linkedHashMap.get(str);
            if (vc12 != null) {
                long j = vc1.e;
                long j2 = vc12.e;
                if (j > j2) {
                    String str2 = vc1.b;
                    String str3 = vc12.b;
                    if (!AbstractC2396Xa2.o(str2, str3)) {
                        vc1 = VC1.a(vc1, 0L, SK.l0(SK.d0(vc12.f, Collections.singletonList(new WC1(str3, vc12.c, j2))), 5), 31);
                    }
                }
                vc1 = vc12;
            }
            linkedHashMap.put(str, vc1);
        }
        HashSet hashSet = new HashSet();
        List list = c5186jt2.b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((C4686ht2) it.next()).a));
        }
        HashSet hashSet2 = new HashSet();
        List list2 = c5186jt2.c;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            hashSet2.add(Long.valueOf(((C4435gt2) it2.next()).a));
        }
        HashSet hashSet3 = new HashSet();
        List list3 = c5186jt2.d;
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            hashSet3.add(Long.valueOf(((C4935it2) it3.next()).a));
        }
        UC1 uc1 = new UC1(linkedHashMap);
        ArrayList arrayList = new ArrayList();
        for (Object obj : c5186jt22.b) {
            if (!hashSet.contains(Long.valueOf(((C4686ht2) obj).a))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(C4686ht2.a((C4686ht2) it4.next(), "", 0, 247));
        }
        ArrayList d0 = SK.d0(arrayList2, list);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : c5186jt22.c) {
            if (!hashSet2.contains(Long.valueOf(((C4435gt2) obj2).a))) {
                arrayList3.add(obj2);
            }
        }
        ArrayList d02 = SK.d0(arrayList3, list2);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : c5186jt22.d) {
            if (!hashSet3.contains(Long.valueOf(((C4935it2) obj3).a))) {
                arrayList4.add(obj3);
            }
        }
        return C5186jt2.a(c5186jt2, uc1, d0, d02, SK.k0(SK.d0(arrayList4, list3), new Z52(14)), null, 48);
    }
}
