package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: v03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7966v03 {
    public static final void a(V90 v90, C1727Qp1 c1727Qp1, InterfaceC0439Ef0 interfaceC0439Ef0, C4494h72 c4494h72, TO to, int i) {
        int i2;
        String str;
        String str2;
        to.d0(671822517);
        if ((i & 14) == 0) {
            i2 = (to.g(v90) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(c1727Qp1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(c4494h72) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            to.b0(1518676679);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            String str3 = "";
            if (Q == c0767Hj0) {
                if (v90 == null || (str2 = v90.b) == null) {
                    str2 = c1727Qp1 != null ? (String) c1727Qp1.N : "";
                }
                Q = AbstractC6217o03.g(str2, c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(1518679338, to, false);
            if (k == c0767Hj0) {
                if (v90 != null && (str = v90.c) != null) {
                    str3 = str;
                } else if (c1727Qp1 != null) {
                    str3 = (String) c1727Qp1.O;
                }
                k = AbstractC6217o03.g(str3, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1518682185, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(1518683976, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(String.valueOf(v90 != null ? v90.d : 5), c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(1518686619, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6454oy.c(v90 != null ? v90.e : true, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(1518688793, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6454oy.c(v90 != null ? v90.f : true, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(1518691070, to, false);
            if (k6 == c0767Hj0) {
                k6 = AbstractC6454oy.c(v90 != null ? v90.g : true, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(1518693370, to, false);
            if (k7 == c0767Hj0) {
                k7 = AbstractC6454oy.c(v90 != null ? v90.h : true, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k7;
            to.r(false);
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(517554941, to, new JS0(c4494h72, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd18)), null, AbstractC1416Np2.o(944109439, to, new C5476l3(interfaceC0439Ef0, 23)), null, AbstractC1416Np2.o(1370663937, to, new RM1(v90, 9)), AbstractC1416Np2.o(-563542462, to, new JS0(interfaceC1367Nd13, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd18, interfaceC1367Nd16, interfaceC1367Nd17)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i2 >> 6) & 14) | 1772592, 0, 16276);
            if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                to.b0(1518843421);
                Object Q2 = to.Q();
                if (Q2 == c0767Hj0) {
                    Q2 = new C6348oX1(interfaceC1367Nd13, 17);
                    to.l0(Q2);
                }
                InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q2;
                Object k8 = AbstractC2628Zg2.k(1518845169, to, false);
                if (k8 == c0767Hj0) {
                    k8 = new C5726m3(interfaceC1367Nd1, interfaceC1367Nd12, 20);
                    to.l0(k8);
                }
                to.r(false);
                K03.a(interfaceC0439Ef02, (InterfaceC0543Ff0) k8, false, to, 54, 4);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) v90, (Object) c1727Qp1, interfaceC0439Ef0, (InterfaceC0751Hf0) c4494h72, i, 19);
        }
    }

    public static final void b(List list, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, Double d, Integer num, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        to.d0(2131595938);
        if (list.size() < 2) {
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new DP0(list, z, interfaceC0216Cb1, d, num, interfaceC0543Ff0, i, 0);
                return;
            }
            return;
        }
        long j = j(z);
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        long b = ZK.b(0.55f, C1589Ph.c().j);
        c1589Ph.a();
        FY2.a(AbstractC8372wd2.a(interfaceC0216Cb1, Integer.valueOf(list.size()), new FP0(interfaceC0543Ff0, list, null)), new GP0(list, d, ZK.b(0.5f, C1589Ph.c().q), j, num, b), to, 0);
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new DP0(list, z, interfaceC0216Cb1, d, num, interfaceC0543Ff0, i, 1);
        }
    }

    public static final void c(IW1 iw1, TO to, int i) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        boolean z;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        to.d0(2019942676);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(232919153);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = C3354ca0.e.l(context);
            to.l0(Q2);
        }
        C3354ca0 c3354ca0 = (C3354ca0) Q2;
        Object k = AbstractC2628Zg2.k(232921416, to, false);
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g("91", c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(232924326, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(232926095, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC5894mj.f(to);
        }
        C6986r52 c6986r52 = (C6986r52) k3;
        Object k4 = AbstractC2628Zg2.k(232928112, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(232930246, to, false);
        if (k5 == c0767Hj0) {
            k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
        Object k6 = AbstractC2628Zg2.k(232932070, to, false);
        if (k6 == c0767Hj0) {
            k6 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k6);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
        Object k7 = AbstractC2628Zg2.k(232936636, to, false);
        if (k7 == c0767Hj0) {
            k7 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k7;
        Object k8 = AbstractC2628Zg2.k(232942254, to, false);
        if (k8 == c0767Hj0) {
            k8 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k8);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k8;
        Object k9 = AbstractC2628Zg2.k(232944230, to, false);
        if (k9 == c0767Hj0) {
            k9 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k9);
        }
        to.r(false);
        AS as = (AS) interfaceC7329sT;
        AbstractC6793qJ2.e(to, new Y62(iw1, interfaceC1367Nd13, as, c6986r52, c3354ca0, null), C0589Fq2.a);
        AbstractC5106jZ2.e(p13.g(R.string.settings_safety_sos_country_code, to), "sos.country_code", AbstractC1416Np2.o(-2081388426, to, new Q6(interfaceC1367Nd14, interfaceC1367Nd13, as, iw1, 16)), to, 432);
        AbstractC5106jZ2.e(IB0.h(C9113zb1.b, 16, to, R.string.settings_safety_sos_contacts_title, to), "sos.contacts", AbstractC1416Np2.o(-682080467, to, new C7818uQ0(c6986r52, (InterfaceC1367Nd1) k9, interfaceC1367Nd15, interfaceC1367Nd16, as, c3354ca0, interfaceC1367Nd19, interfaceC1367Nd18, interfaceC1367Nd17)), to, 432);
        to.b0(233114819);
        if (((Boolean) interfaceC1367Nd17.getValue()).booleanValue()) {
            to.b0(233116922);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new C6348oX1(interfaceC1367Nd17, 20);
                to.l0(Q3);
            }
            to.r(false);
            C0858Ig c0858Ig = new C0858Ig(as, interfaceC1367Nd17, interfaceC1367Nd18, interfaceC1367Nd16, context, c3354ca0, interfaceC1367Nd19, c6986r52);
            interfaceC1367Nd12 = interfaceC1367Nd18;
            interfaceC1367Nd1 = interfaceC1367Nd16;
            z = false;
            K03.a((InterfaceC0439Ef0) Q3, c0858Ig, true, to, 390, 0);
        } else {
            interfaceC1367Nd1 = interfaceC1367Nd16;
            z = false;
            interfaceC1367Nd12 = interfaceC1367Nd18;
        }
        to.r(z);
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            V90 v90 = (V90) interfaceC1367Nd15.getValue();
            C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC1367Nd12.getValue();
            to.b0(233156775);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj0) {
                Q4 = new C3131bh(interfaceC1367Nd1, interfaceC1367Nd12, 15);
                to.l0(Q4);
            }
            to.r(z);
            a(v90, c1727Qp1, (InterfaceC0439Ef0) Q4, new C4494h72(as, c3354ca0, interfaceC1367Nd1, interfaceC1367Nd12, c6986r52), to, 384);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3476d4(iw1, i, 11);
        }
    }

    public static final void d(ArrayList arrayList, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        to.d0(1853809341);
        if (arrayList.size() < 2) {
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new HP0(arrayList, z, interfaceC0216Cb1, i, 0);
                return;
            }
            return;
        }
        FY2.a(interfaceC0216Cb1, new C1537Ou(arrayList, j(z), 5), to, (i >> 6) & 14);
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new HP0(arrayList, z, interfaceC0216Cb1, i, 1);
        }
    }

    public static final void e(String str, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        to.d0(459321241);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            to.b0(891378573);
            boolean z2 = ((i3 & 896) == 256) | ((i3 & 112) == 32);
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                Q = new C3512dD(interfaceC0543Ff0, z, 2);
                to.l0(Q);
            }
            to.r(false);
            C5802mM o = AbstractC1416Np2.o(363609546, to, new C4909in(str, 23));
            float f = AbstractC2186Va0.a;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().k;
            c1589Ph.a();
            AbstractC6028nG.d(z, (InterfaceC0439Ef0) Q, o, null, false, null, null, null, AbstractC2186Va0.a(0L, 0L, j, C1589Ph.c().p, to, 3455), null, null, null, to, ((i3 >> 3) & 14) | 384, 0, 3832);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(str, z, interfaceC0543Ff0, i, 9);
        }
    }

    public static final void f(V90 v90, InterfaceC0439Ef0 interfaceC0439Ef0, C6614pb1 c6614pb1, TO to, int i) {
        int i2;
        to.d0(-1767603644);
        if ((i & 14) == 0) {
            i2 = (to.g(v90) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c6614pb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C2553Yo c2553Yo = C7363sb1.Y;
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
            int i3 = to.P;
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            int i4 = i2;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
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
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            String str = v90.b;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
            to.b0(1893911918);
            if (v90.e) {
                AbstractC8216w03.a(to, d.p(c9113zb1, 6));
                AbstractC2020Tk2.b("🆘", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 6, 0, 65534);
            }
            to.r(false);
            to.r(true);
            String g = p13.g(R.string.settings_safety_sos_channel_call, to);
            String g2 = p13.g(R.string.settings_safety_sos_channel_sms, to);
            String g3 = p13.g(R.string.settings_safety_sos_channel_wa, to);
            if (!v90.h) {
                g = null;
            }
            if (!v90.f) {
                g2 = null;
            }
            if (!v90.g) {
                g3 = null;
            }
            String R = SK.R(AbstractC6140ni.v(new String[]{g, g2, g3}), "·", null, null, null, 62);
            String h4 = p13.h(R.string.settings_safety_sos_priority_short, new Object[]{String.valueOf(v90.d)}, to);
            StringBuilder sb = new StringBuilder();
            AbstractC3637di0.o(sb, v90.c, "  ·  ", h4, "  ·  ");
            sb.append(R);
            String sb2 = sb.toString();
            c1589Ph.a();
            AbstractC2020Tk2.b(sb2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            to.r(true);
            RX2.c(interfaceC0439Ef0, null, false, null, null, null, null, null, null, AbstractC2804aO.c, to, ((i4 >> 3) & 14) | 805306368, 510);
            RX2.c(c6614pb1, null, false, null, null, null, null, null, null, AbstractC2804aO.d, to, ((i4 >> 6) & 14) | 805306368, 510);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0((Object) v90, interfaceC0439Ef0, (InterfaceC0751Hf0) c6614pb1, i, 18);
        }
    }

    public static final void g(InterfaceC7329sT interfaceC7329sT, C6986r52 c6986r52, C3354ca0 c3354ca0) {
        KX2.d(interfaceC7329sT, null, 0, new C4994j72(c6986r52, c3354ca0, null), 3);
    }

    public static final int h(float f, int i, int i2) {
        if (i2 <= 1 || i <= 0) {
            return 0;
        }
        int i3 = i2 - 1;
        return BU2.l((int) (BU2.k(f / i, 0.0f, 1.0f) * i3), 0, i3);
    }

    public static final boolean i(int i, int i2) {
        return i == i2;
    }

    public static final long j(boolean z) {
        if (z) {
            C1589Ph.a.a();
            return C1589Ph.c().n;
        }
        C1589Ph.a.a();
        return C1589Ph.c().o;
    }
}
