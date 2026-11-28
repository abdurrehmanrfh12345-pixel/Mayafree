package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class JT2 {
    public static C1854Rv0 a;

    /* JADX WARN: Removed duplicated region for block: B:62:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(boolean z, KU0 ku0, C8584xU0 c8584xU0, TO to, int i) {
        int i2;
        boolean z2;
        int i3 = 0;
        to.d0(-123780800);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(ku0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c8584xU0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            Context applicationContext = ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            InterfaceC1367Nd1 b = AbstractC6217o03.b(C0030Ah.T, to);
            to.b0(1760543561);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(1760545353, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1760547145, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            to.r(false);
            to.b0(1760548458);
            if (!z) {
                g(ku0, to, (i2 >> 3) & 14);
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C2880ah(z, ku0, c8584xU0, i, 0);
                    return;
                }
                return;
            }
            to.r(false);
            if (((Boolean) to.l(AbstractC3242c80.a)).booleanValue()) {
                C5276kF1 v2 = to.v();
                if (v2 != null) {
                    v2.d = new C2880ah(z, ku0, c8584xU0, i, 1);
                    return;
                }
                return;
            }
            if (((Number) b.getValue()).intValue() >= 0) {
                C4625he1 c4625he1 = C6444ov1.a;
                if (C6444ov1.e(applicationContext) != null) {
                    z2 = true;
                    if (!((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                        Object h = AbstractC4244g8.h(1760561508, 1760562158, to);
                        if (h == c0767Hj0) {
                            h = new C3131bh(interfaceC1367Nd13, interfaceC1367Nd1, i3);
                            to.l0(h);
                        }
                        to.r(false);
                        f((InterfaceC0439Ef0) h, to, 6);
                        to.r(false);
                    } else if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue() || !z2) {
                        to.b0(1760564655);
                        if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                            Object h2 = AbstractC4244g8.h(-1257057583, 1760566144, to);
                            if (h2 == c0767Hj0) {
                                h2 = new C3381ch(interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd1, 0);
                                to.l0(h2);
                            }
                            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) h2;
                            Object k3 = AbstractC2628Zg2.k(1760568348, to, false);
                            if (k3 == c0767Hj0) {
                                k3 = new r(interfaceC1367Nd12, 15);
                                to.l0(k3);
                            }
                            to.r(false);
                            b(interfaceC0439Ef0, (InterfaceC0439Ef0) k3, to, 54);
                            to.r(false);
                        } else {
                            Object h3 = AbstractC4244g8.h(1760569584, 1760570203, to);
                            if (h3 == c0767Hj0) {
                                h3 = new r(interfaceC1367Nd12, 16);
                                to.l0(h3);
                            }
                            to.r(false);
                            c((InterfaceC0439Ef0) h3, to, 6);
                            to.r(false);
                        }
                        to.r(false);
                    } else if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                        to.b0(1760579317);
                        e(0, to);
                        to.r(false);
                    } else {
                        to.b0(-1256848581);
                        String g = p13.g(R.string.settings_safety_applock_confirm_heading, to);
                        to.b0(1760575710);
                        Object Q2 = to.Q();
                        if (Q2 == c0767Hj0) {
                            Q2 = new C6975r3(interfaceC1367Nd1, 5);
                            to.l0(Q2);
                        }
                        to.r(false);
                        FT2.a((InterfaceC0543Ff0) Q2, null, g, c8584xU0, false, to, 6 | ((i2 << 3) & 7168), 18);
                        to.r(false);
                    }
                }
            }
            z2 = false;
            if (!((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
            }
        }
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new C2880ah(z, ku0, c8584xU0, i, 2);
        }
    }

    public static final void b(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        to.d0(1528792694);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(2094445706);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = C2313Wg.b.s(applicationContext);
                to.l0(Q2);
            }
            C2313Wg c2313Wg = (C2313Wg) Q2;
            Object k = AbstractC2628Zg2.k(2094447430, to, false);
            if (k == c0767Hj0) {
                k = AbstractC5717m03.i(1);
                to.l0(k);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k;
            Object k2 = AbstractC2628Zg2.k(2094449031, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(2094450671, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(2094452550, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC5717m03.i(0);
                to.l0(k4);
            }
            C2663Zp1 c2663Zp12 = (C2663Zp1) k4;
            Object k5 = AbstractC2628Zg2.k(2094454436, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(2094457181, to, false);
            if (k6 == c0767Hj0) {
                k6 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(2094459751, to, false);
            if (k7 == c0767Hj0) {
                k7 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k7;
            Object k8 = AbstractC2628Zg2.k(2094461543, to, false);
            if (k8 == c0767Hj0) {
                k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k8);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k8;
            Object k9 = AbstractC2628Zg2.k(2094463303, to, false);
            if (k9 == c0767Hj0) {
                k9 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k9);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k9;
            to.r(false);
            AbstractC6793qJ2.f(Integer.valueOf(c2663Zp1.h()), Integer.valueOf(c2663Zp12.h()), new C3882eh(c2663Zp1, applicationContext, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, null), to);
            H2 h2 = new H2(6);
            to.b0(2094480559);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new C6136nh(0, c2663Zp12);
                to.l0(Q3);
            }
            to.r(false);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1065254164, to, new C5886mh(c2313Wg, interfaceC0439Ef02, c2663Zp1, interfaceC1367Nd1, (AS) interfaceC7329sT, applicationContext, context, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, c2663Zp12, AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) Q3, to, 56), interfaceC0439Ef0)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7475t3(interfaceC0439Ef0, interfaceC0439Ef02, i, 4);
        }
    }

    public static final void c(InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-960005832);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(1976988930, to, new C8725y3(interfaceC0439Ef0, 2)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 1, interfaceC0439Ef0);
        }
    }

    public static final void d(EnumC7496t80 enumC7496t80, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        TO to2 = to;
        to2.d0(1874401636);
        if ((i & 14) == 0) {
            i2 = (to2.g(enumC7496t80) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 32;
        if ((i & 112) == 0) {
            i2 |= to2.i(interfaceC0543Ff0) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C2525Yh g = AbstractC3385ci.g(10);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7547tL a2 = AbstractC7047rL.a(g, C7363sb1.a0, to2, 6);
            int i5 = to2.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to2.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to2, JO.f, a2);
            YQ2.c(to2, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to2, i5, c6060nO);
            }
            YQ2.c(to2, JO.d, h);
            to2.b0(-1986934965);
            Iterator it = TK.m(new C1727Qp1(EnumC7496t80.Q, Integer.valueOf(R.string.settings_safety_applock_relock_every)), new C1727Qp1(EnumC7496t80.R, Integer.valueOf(R.string.settings_safety_applock_relock_1m)), new C1727Qp1(EnumC7496t80.S, Integer.valueOf(R.string.settings_safety_applock_relock_5m))).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
                EnumC7496t80 enumC7496t802 = (EnumC7496t80) c1727Qp1.N;
                String g2 = p13.g(((Number) c1727Qp1.O).intValue(), to2);
                boolean z = enumC7496t80 == enumC7496t802;
                to2.b0(1960531147);
                boolean g3 = ((i4 & 112) == i3) | to2.g(enumC7496t802);
                Object Q = to.Q();
                if (g3 || Q == OO.a) {
                    Q = new D1(8, interfaceC0543Ff0, enumC7496t802);
                    to2.l0(Q);
                }
                to2.r(false);
                AbstractC5106jZ2.f(g2, null, z, (InterfaceC0439Ef0) Q, null, false, null, null, false, null, "app_lock.relock", to, 48, 6, 1008);
                to2 = to;
                i3 = i3;
            }
            TO to3 = to2;
            to3.r(false);
            String g4 = p13.g(R.string.settings_safety_applock_relock_note, to3);
            C6655pl2 D = C1779Rc1.D();
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, 0, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(enumC7496t80, interfaceC0543Ff0, i, 5);
        }
    }

    public static final void e(int i, TO to) {
        to.d0(432076323);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(-19156853);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = C2313Wg.b.s(applicationContext);
                to.l0(Q2);
            }
            C2313Wg c2313Wg = (C2313Wg) Q2;
            Object k = AbstractC2628Zg2.k(-19155129, to, false);
            if (k == c0767Hj0) {
                k = AbstractC5717m03.i(0);
                to.l0(k);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k;
            Object k2 = AbstractC2628Zg2.k(-19153304, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-19151672, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-19150032, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-19147867, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(-19145122, to, false);
            if (k6 == c0767Hj0) {
                k6 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(-19142552, to, false);
            if (k7 == c0767Hj0) {
                k7 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k7;
            Object k8 = AbstractC2628Zg2.k(-19140760, to, false);
            if (k8 == c0767Hj0) {
                k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k8);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k8;
            Object k9 = AbstractC2628Zg2.k(-19139000, to, false);
            if (k9 == c0767Hj0) {
                k9 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k9);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k9;
            to.r(false);
            AbstractC6793qJ2.e(to, new C6636ph(applicationContext, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, null), Integer.valueOf(c2663Zp1.h()));
            H2 h2 = new H2(6);
            to.b0(-19123376);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new C6136nh(1, c2663Zp1);
                to.l0(Q3);
            }
            to.r(false);
            C6315oP0 r = AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) Q3, to, 56);
            to.b0(-19120065);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-411820408, to, new C8475x3(interfaceC1367Nd12, (AS) interfaceC7329sT, applicationContext, context, interfaceC1367Nd1, interfaceC1367Nd13, 1)), to, 196608, 31);
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C7211s(i, 7);
                    return;
                }
                return;
            }
            to.r(false);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(260247917, to, new C8975z3(c2313Wg, c2663Zp1, interfaceC1367Nd13, interfaceC1367Nd1, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd18, r, applicationContext, 1)), to, 196608, 31);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C7211s(i, 8);
        }
    }

    public static final void f(InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(564751567);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(1223204377, to, new C8725y3(interfaceC0439Ef0, 4)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 2, interfaceC0439Ef0);
        }
    }

    public static final void g(KU0 ku0, TO to, int i) {
        int i2;
        to.d0(-1649563435);
        if ((i & 14) == 0) {
            i2 = (to.i(ku0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-797039029, to, new C8725y3(ku0, 6)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 3, ku0);
        }
    }

    public static final void h(EnumC6882qg enumC6882qg, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        TO to2 = to;
        to2.d0(-228425568);
        if ((i & 14) == 0) {
            i2 = (to2.g(enumC6882qg) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 32;
        if ((i & 112) == 0) {
            i2 |= to2.i(interfaceC0543Ff0) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C2525Yh g = AbstractC3385ci.g(10);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7547tL a2 = AbstractC7047rL.a(g, C7363sb1.a0, to2, 6);
            int i5 = to2.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to2.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to2, JO.f, a2);
            YQ2.c(to2, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to2, i5, c6060nO);
            }
            YQ2.c(to2, JO.d, h);
            to2.b0(-1993421066);
            Iterator it = TK.m(new C7420sp2(EnumC6882qg.P, Integer.valueOf(R.string.settings_safety_applock_vmode_a), Integer.valueOf(R.string.settings_safety_applock_vmode_a_note)), new C7420sp2(EnumC6882qg.Q, Integer.valueOf(R.string.settings_safety_applock_vmode_b), Integer.valueOf(R.string.settings_safety_applock_vmode_b_note)), new C7420sp2(EnumC6882qg.R, Integer.valueOf(R.string.settings_safety_applock_vmode_c), Integer.valueOf(R.string.settings_safety_applock_vmode_c_note))).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C7420sp2 c7420sp2 = (C7420sp2) it.next();
                EnumC6882qg enumC6882qg2 = (EnumC6882qg) c7420sp2.N;
                int intValue = ((Number) c7420sp2.O).intValue();
                int intValue2 = ((Number) c7420sp2.P).intValue();
                String g2 = p13.g(intValue, to2);
                String g3 = p13.g(intValue2, to2);
                boolean z = enumC6882qg == enumC6882qg2;
                to2.b0(755015068);
                boolean g4 = to2.g(enumC6882qg2) | ((i4 & 112) == i3);
                Object Q = to.Q();
                if (g4 || Q == OO.a) {
                    Q = new D1(9, interfaceC0543Ff0, enumC6882qg2);
                    to2.l0(Q);
                }
                to2.r(false);
                AbstractC5106jZ2.f(g2, g3, z, (InterfaceC0439Ef0) Q, null, false, null, null, false, null, "app_lock.voice_mode", to, 0, 6, 1008);
                to2 = to;
                i3 = i3;
            }
            TO to3 = to2;
            to3.r(false);
            to3.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(enumC6882qg, interfaceC0543Ff0, i, 6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(EnumC4110fb0 enumC4110fb0, EnumC2943aw2 enumC2943aw2, boolean z, boolean z2, boolean z3, int i, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, TO to, int i2) {
        int i3;
        boolean z4;
        boolean z5;
        String str;
        boolean z6;
        to.d0(-483530429);
        if ((i2 & 14) == 0) {
            i3 = (to.g(enumC4110fb0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.g(enumC2943aw2) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= to.h(z2) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= to.h(z3) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= to.e(i) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 1048576 : 524288;
        }
        if ((29360128 & i2) == 0) {
            i3 |= to.i(interfaceC0439Ef02) ? 8388608 : 4194304;
        }
        if ((234881024 & i2) == 0) {
            i3 |= to.i(interfaceC0439Ef03) ? 67108864 : 33554432;
        }
        int i4 = i3;
        if ((i4 & 191739611) == 38347922 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            to.b0(85634380);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = C2313Wg.b.s(applicationContext);
                to.l0(Q);
            }
            C2313Wg c2313Wg = (C2313Wg) Q;
            to.r(false);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q2).N;
            to.b0(85637617);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = AbstractC6217o03.g(null, C7562tO2.d0);
                to.l0(Q3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q3;
            to.r(false);
            String g = p13.g(R.string.settings_safety_applock_finger_title, to);
            String g2 = p13.g(R.string.settings_safety_applock_finger_test_sub, to);
            String g3 = p13.g(R.string.settings_safety_common_cancel, to);
            C2525Yh g4 = AbstractC3385ci.g(0);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7547tL a2 = AbstractC7047rL.a(g4, C7363sb1.a0, to, 6);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            if (i >= 0) {
                z4 = false;
                if (c2313Wg.a.getBoolean("fingerprint", false)) {
                    z5 = true;
                    String g5 = p13.g(R.string.settings_safety_applock_m_finger_long, to);
                    int i6 = enumC4110fb0 != null ? -1 : AbstractC8635xh.a[enumC4110fb0.ordinal()];
                    AbstractC5106jZ2.l(g5, z5, new C0858Ig(c2313Wg, interfaceC0439Ef0, (AS) interfaceC7329sT, interfaceC1367Nd1, context, g, g2, g3), p13.g(i6 == 1 ? i6 != 2 ? R.string.settings_safety_applock_finger_ok : R.string.settings_safety_applock_finger_no_hw : R.string.settings_safety_applock_finger_none, to), null, (!z5 || enumC4110fb0 == EnumC4110fb0.N) ? true : z4, "", to, 1572864, 16);
                    str = (String) interfaceC1367Nd1.getValue();
                    to.b0(-726728783);
                    if (str != null) {
                        AbstractC8216w03.a(to, d.f(c9113zb1, 6));
                        AbstractC5106jZ2.a(str, null, EnumC2685Zv.O, to, 384, 2);
                    }
                    to.r(false);
                    AbstractC5106jZ2.g(null, to, 0);
                    boolean z7 = i < 0 && c2313Wg.a.getBoolean("voice_unlock", false);
                    AbstractC5106jZ2.l(p13.g(R.string.settings_safety_applock_m_voice_long, to), z7, new C7885uh(c2313Wg, interfaceC0439Ef0, 0), p13.g(enumC2943aw2 == null ? FT2.l(enumC2943aw2) : R.string.settings_safety_applock_checking, to), null, !z7 || enumC2943aw2 == EnumC2943aw2.N, "", to, 1572864, 16);
                    to.b0(-726705840);
                    if (enumC2943aw2 == EnumC2943aw2.O) {
                        AbstractC6028nG.g(interfaceC0439Ef02, AbstractC4244g8.d(c9113zb1, 6, to, c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC8301wM.h, to, ((i4 >> 21) & 14) | 805306416, 508);
                    }
                    to.r(false);
                    to.b0(-726696940);
                    if (enumC2943aw2 == EnumC2943aw2.R || !z) {
                        z6 = false;
                    } else {
                        AbstractC6028nG.g(interfaceC0439Ef03, AbstractC4244g8.d(c9113zb1, 6, to, c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC1416Np2.o(-392423777, to, new C8135vh(z3, 0)), to, ((i4 >> 24) & 14) | 805306416, 508);
                        z6 = false;
                    }
                    to.r(z6);
                    String h2 = IB0.h(c9113zb1, 6, to, R.string.settings_safety_applock_voice_clone_note, to);
                    C6655pl2 D = C1779Rc1.D();
                    C1589Ph.a.a();
                    boolean z8 = z6;
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, 0, 0, 65530);
                    AbstractC5106jZ2.g(null, to, z8 ? 1 : 0);
                    boolean z9 = (i >= 0 || !c2313Wg.a.getBoolean("face_unlock", z8)) ? z8 ? 1 : 0 : true;
                    AbstractC5106jZ2.l(p13.g(R.string.settings_safety_applock_m_face_long, to), z9, new C7885uh(c2313Wg, interfaceC0439Ef0, 1), p13.g(!z2 ? R.string.settings_safety_applock_face_ok : R.string.settings_safety_applock_face_none, to), null, (!z9 || z2) ? true : z8 ? 1 : 0, "", to, 1572864, 16);
                    to.r(true);
                }
            } else {
                z4 = false;
            }
            z5 = z4;
            String g52 = p13.g(R.string.settings_safety_applock_m_finger_long, to);
            if (enumC4110fb0 != null) {
            }
            AbstractC5106jZ2.l(g52, z5, new C0858Ig(c2313Wg, interfaceC0439Ef0, (AS) interfaceC7329sT, interfaceC1367Nd1, context, g, g2, g3), p13.g(i6 == 1 ? i6 != 2 ? R.string.settings_safety_applock_finger_ok : R.string.settings_safety_applock_finger_no_hw : R.string.settings_safety_applock_finger_none, to), null, (!z5 || enumC4110fb0 == EnumC4110fb0.N) ? true : z4, "", to, 1572864, 16);
            str = (String) interfaceC1367Nd1.getValue();
            to.b0(-726728783);
            if (str != null) {
            }
            to.r(false);
            AbstractC5106jZ2.g(null, to, 0);
            if (i < 0) {
            }
            AbstractC5106jZ2.l(p13.g(R.string.settings_safety_applock_m_voice_long, to), z7, new C7885uh(c2313Wg, interfaceC0439Ef0, 0), p13.g(enumC2943aw2 == null ? FT2.l(enumC2943aw2) : R.string.settings_safety_applock_checking, to), null, !z7 || enumC2943aw2 == EnumC2943aw2.N, "", to, 1572864, 16);
            to.b0(-726705840);
            if (enumC2943aw2 == EnumC2943aw2.O) {
            }
            to.r(false);
            to.b0(-726696940);
            if (enumC2943aw2 == EnumC2943aw2.R) {
            }
            z6 = false;
            to.r(z6);
            String h22 = IB0.h(c9113zb1, 6, to, R.string.settings_safety_applock_voice_clone_note, to);
            C6655pl2 D2 = C1779Rc1.D();
            C1589Ph.a.a();
            boolean z82 = z6;
            AbstractC2020Tk2.b(h22, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D2, to, 0, 0, 65530);
            AbstractC5106jZ2.g(null, to, z82 ? 1 : 0);
            if (i >= 0) {
            }
            AbstractC5106jZ2.l(p13.g(R.string.settings_safety_applock_m_face_long, to), z9, new C7885uh(c2313Wg, interfaceC0439Ef0, 1), p13.g(!z2 ? R.string.settings_safety_applock_face_ok : R.string.settings_safety_applock_face_none, to), null, (!z9 || z2) ? true : z82 ? 1 : 0, "", to, 1572864, 16);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8385wh(enumC4110fb0, enumC2943aw2, z, z2, z3, i, interfaceC0439Ef0, interfaceC0439Ef02, interfaceC0439Ef03, i2);
        }
    }

    public static final void j(C2663Zp1 c2663Zp1) {
        AbstractC4244g8.o(1, c2663Zp1);
        C0030Ah c0030Ah = C0030Ah.N;
        M92 m92 = C0030Ah.S;
        m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
    }

    public static final C2559Yp1 k(float f) {
        int i = S2.b;
        return new C2559Yp1(f);
    }

    public static final int l(String str, boolean z, boolean z2) {
        if (z || !str.equals("whiteboard")) {
            return (z && z2 && !str.equals("whiteboard")) ? 2 : 1;
        }
        return 3;
    }
}
