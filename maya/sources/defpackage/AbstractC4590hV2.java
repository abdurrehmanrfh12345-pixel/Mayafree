package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: hV2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4590hV2 {
    public static final void a(int i, TO to) {
        to.d0(183058837);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(1775142789);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6217o03.g(AbstractC4088fV2.c(context), C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            C9113zb1 c9113zb1 = C9113zb1.b;
            FillElement fillElement = d.c;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            ZK zk = new ZK(C1589Ph.c().f);
            c1589Ph.a();
            InterfaceC0216Cb1 n = a.n(FY2.e(XT2.b(androidx.compose.foundation.a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6)), FY2.d(0, to, 0, 1)), 18, 16);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i2 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC5106jZ2.k(M03.h0(), p13.g(R.string.settings_core_hub_battery_title, to), null, p13.g(R.string.settings_core_hub_battery_sub, to), 0L, null, false, "battery.saver", AbstractC1416Np2.o(12287242, to, new F4(1, interfaceC1367Nd1, context)), to, 113246208, 116);
            float f = 12;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(AX2.a(), p13.g(R.string.settings_core_battery_keep_title, to), null, p13.g(R.string.settings_core_battery_keep_sub, to), 0L, null, false, "battery.keep", AbstractC1416Np2.o(2005736129, to, new F4(2, interfaceC1367Nd1, context)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(AbstractC7606tZ2.b(), p13.g(R.string.settings_core_battery_changes_title, to), null, p13.g(R.string.settings_core_battery_changes_sub, to), 0L, null, false, "battery.changes", BM.a, to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, 24));
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 12);
        }
    }

    public static final void b(IW1 iw1, TO to, int i) {
        to.d0(-542608312);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        C6675pq2 g = AbstractC4817iP2.g(to);
        to.b0(208280058);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(iw1.j(), c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(208282375, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(208284268, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(208286183, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(208288036, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(208289639, to, false);
        if (k5 == c0767Hj0) {
            k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
        Object k6 = AbstractC2628Zg2.k(208291444, to, false);
        if (k6 == c0767Hj0) {
            k6 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k6);
        }
        to.r(false);
        AbstractC5106jZ2.e(p13.g(R.string.settings_voice_images_title, to), "optional.images", AbstractC1416Np2.o(209488426, to, new C0546Fg(interfaceC1367Nd1, interfaceC1367Nd13, iw1, interfaceC1367Nd12, interfaceC1367Nd14, g, (AS) interfaceC7329sT, interfaceC1367Nd15, interfaceC1367Nd16, (InterfaceC1367Nd1) k6, context)), to, 432);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3476d4(iw1, i, 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b0, code lost:
    
        if (defpackage.TX2.b(r69.Q(), java.lang.Integer.valueOf(r1)) == false) goto L99;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(C5188ju0 c5188ju0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2) {
        C5188ju0 c5188ju02;
        int i3;
        C6060nO c6060nO;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C9113zb1 c9113zb1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        Object obj;
        C9113zb1 c9113zb12;
        float f;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        int i4;
        C5188ju0 c5188ju03;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        to.d0(1498023886);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            c5188ju02 = c5188ju0;
        } else if ((i & 14) == 0) {
            c5188ju02 = c5188ju0;
            i3 = (to.g(c5188ju02) ? 4 : 2) | i;
        } else {
            c5188ju02 = c5188ju0;
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i6 = i3;
        if ((i6 & 731) == 146 && to.F()) {
            to.V();
            c5188ju03 = c5188ju02;
        } else {
            C5188ju0 c5188ju04 = i5 != 0 ? null : c5188ju02;
            to.b0(254676646);
            Object Q = to.Q();
            Object obj2 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == obj2) {
                if (c5188ju04 == null || (str5 = c5188ju04.b) == null) {
                    str5 = "";
                }
                Q = AbstractC6217o03.g(str5, c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(254678718, to, false);
            if (k == obj2) {
                if (c5188ju04 == null || (str4 = c5188ju04.c) == null) {
                    str4 = "openai";
                }
                k = AbstractC6217o03.g(str4, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(254681610, to, false);
            if (k2 == obj2) {
                if (c5188ju04 == null || (str3 = c5188ju04.d) == null) {
                    str3 = "";
                }
                k2 = AbstractC6217o03.g(str3, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(254683816, to, false);
            if (k3 == obj2) {
                if (c5188ju04 == null || (str2 = c5188ju04.f) == null) {
                    str2 = "";
                }
                k3 = AbstractC6217o03.g(str2, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(254685993, to, false);
            if (k4 == obj2) {
                if (c5188ju04 == null || (str = c5188ju04.e) == null) {
                    str = "";
                }
                k4 = AbstractC6217o03.g(str, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(254688313, to, false);
            if (k5 == obj2) {
                k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(254696257, to, false);
            if (k6 == obj2) {
                k6 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k6;
            to.r(false);
            String str6 = (String) interfaceC1367Nd110.getValue();
            to.b0(254698452);
            if (str6 == null) {
                str6 = p13.g(c5188ju04 != null ? R.string.settings_voice_images_edit_fields : R.string.settings_voice_common_pick_preset, to);
            }
            String str7 = str6;
            Object k7 = AbstractC2628Zg2.k(254703894, to, false);
            if (k7 == obj2) {
                k7 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k7;
            to.r(false);
            C9113zb1 c9113zb13 = C9113zb1.b;
            C5188ju0 c5188ju05 = c5188ju04;
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i7 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb13);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef02);
            } else {
                to.o0();
            }
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to, c6060nO2, a);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to.O) {
                c6060nO = c6060nO2;
            } else {
                c6060nO = c6060nO2;
            }
            AbstractC4244g8.n(i7, to, i7, c6060nO4);
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to, c6060nO5, h);
            to.b0(780819147);
            Object Q2 = to.Q();
            if (Q2 == obj2) {
                Q2 = new C8750y90(interfaceC1367Nd19, 16);
                to.l0(Q2);
            }
            to.r(false);
            C6060nO c6060nO6 = c6060nO;
            AbstractC6028nG.g((InterfaceC0439Ef0) Q2, d.d(c9113zb13, 1.0f), false, null, null, null, null, null, null, AbstractC1416Np2.o(1334523324, to, new C4996j80(str7, 3)), to, 805306422, 508);
            boolean booleanValue = ((Boolean) interfaceC1367Nd19.getValue()).booleanValue();
            to.b0(780824396);
            Object Q3 = to.Q();
            if (Q3 == obj2) {
                interfaceC1367Nd1 = interfaceC1367Nd19;
                Q3 = new C8750y90(interfaceC1367Nd1, 17);
                to.l0(Q3);
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd19;
            }
            to.r(false);
            AbstractC8611xb.a(booleanValue, (InterfaceC0439Ef0) Q3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, AbstractC1416Np2.o(96275603, to, new C7217s1(interfaceC1367Nd110, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd111, interfaceC1367Nd14, interfaceC1367Nd1)), to, 48, 48, 2044);
            to.b0(780842483);
            if (!AbstractC2396Xa2.p((String) interfaceC1367Nd111.getValue())) {
                String str8 = (String) AbstractC4244g8.i(c9113zb13, 6, to, interfaceC1367Nd111);
                C1589Ph.a.a();
                c9113zb1 = c9113zb13;
                AbstractC2020Tk2.b(str8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
            } else {
                c9113zb1 = c9113zb13;
            }
            to.r(false);
            float f2 = 8;
            C9113zb1 c9113zb14 = c9113zb1;
            String str9 = (String) AbstractC4244g8.i(c9113zb14, f2, to, interfaceC1367Nd14);
            C2895ak2 o = AbstractC5106jZ2.o(to);
            InterfaceC0216Cb1 d = d.d(c9113zb14, 1.0f);
            to.b0(780849922);
            Object Q4 = to.Q();
            if (Q4 == obj2) {
                Q4 = new E80(interfaceC1367Nd14, 12);
                to.l0(Q4);
            }
            to.r(false);
            AbstractC6028nG.i(str9, (InterfaceC0543Ff0) Q4, d, false, false, null, null, AbstractC4806iN.b, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to, 12583344, 12582912, 0, 1965944);
            to.b0(780862670);
            if (TX2.b((String) interfaceC1367Nd15.getValue(), "openai")) {
                String str10 = (String) AbstractC4244g8.i(c9113zb14, f2, to, interfaceC1367Nd16);
                C2895ak2 o2 = AbstractC5106jZ2.o(to);
                InterfaceC0216Cb1 d2 = d.d(c9113zb14, 1.0f);
                to.b0(780866630);
                Object Q5 = to.Q();
                if (Q5 == obj2) {
                    Q5 = new E80(interfaceC1367Nd16, 13);
                    to.l0(Q5);
                }
                to.r(false);
                obj = obj2;
                f = f2;
                c9113zb12 = c9113zb14;
                interfaceC1367Nd12 = interfaceC1367Nd16;
                AbstractC6028nG.i(str10, (InterfaceC0543Ff0) Q5, d2, false, false, null, null, AbstractC4806iN.c, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o2, to, 12583344, 12582912, 0, 1965944);
            } else {
                interfaceC1367Nd12 = interfaceC1367Nd16;
                obj = obj2;
                c9113zb12 = c9113zb14;
                f = f2;
            }
            to.r(false);
            float f3 = f;
            C9113zb1 c9113zb15 = c9113zb12;
            AbstractC8216w03.a(to, d.f(c9113zb15, f3));
            String str11 = (String) interfaceC1367Nd17.getValue();
            C2895ak2 o3 = AbstractC5106jZ2.o(to);
            InterfaceC0216Cb1 d3 = d.d(c9113zb15, 1.0f);
            to.b0(780876964);
            Object Q6 = to.Q();
            Object obj3 = obj;
            if (Q6 == obj3) {
                interfaceC1367Nd13 = interfaceC1367Nd17;
                i4 = 14;
                Q6 = new E80(interfaceC1367Nd13, i4);
                to.l0(Q6);
            } else {
                interfaceC1367Nd13 = interfaceC1367Nd17;
                i4 = 14;
            }
            to.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd112 = interfaceC1367Nd13;
            AbstractC6028nG.i(str11, (InterfaceC0543Ff0) Q6, d3, false, false, null, null, AbstractC1416Np2.o(-2083877214, to, new C7225s3(interfaceC1367Nd15, 21)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, o3, to, 12583344, 12582912, 0, 1965944);
            String str12 = (String) AbstractC4244g8.i(c9113zb15, f3, to, interfaceC1367Nd18);
            C4923iq1 c4923iq1 = new C4923iq1();
            C2895ak2 o4 = AbstractC5106jZ2.o(to);
            InterfaceC0216Cb1 d4 = d.d(c9113zb15, 1.0f);
            to.b0(780903269);
            Object Q7 = to.Q();
            if (Q7 == obj3) {
                Q7 = new E80(interfaceC1367Nd18, 15);
                to.l0(Q7);
            }
            to.r(false);
            AbstractC6028nG.i(str12, (InterfaceC0543Ff0) Q7, d4, false, false, null, null, AbstractC1416Np2.o(-1847707391, to, new C7225s3(interfaceC1367Nd15, 20)), null, null, null, null, null, false, c4923iq1, null, null, true, 0, 0, null, o4, to, 12583344, 12582912, 0, 1949560);
            AbstractC8216w03.a(to, d.f(c9113zb15, 10));
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(f3), C7363sb1.X, to, 6);
            int i8 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb15);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef02);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO6, b);
            YQ2.c(to, c6060nO3, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO4);
            }
            YQ2.c(to, c6060nO5, h2);
            to.b0(2061347901);
            boolean g = ((i6 & 14) == 4) | ((i6 & 112) == 32) | to.g(str7);
            Object Q8 = to.Q();
            if (g || Q8 == obj3) {
                Q8 = new C1585Pg(interfaceC0543Ff0, c5188ju05, interfaceC1367Nd14, str7, interfaceC1367Nd15, interfaceC1367Nd12, interfaceC1367Nd18, interfaceC1367Nd112);
                to.l0(Q8);
            }
            to.r(false);
            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
            C1589Ph.a.a();
            AbstractC6028nG.c((InterfaceC0439Ef0) Q8, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC1416Np2.o(-399867512, to, new I4(c5188ju05, 12)), to, 805306368, 494);
            AbstractC6028nG.g(interfaceC0439Ef0, null, false, null, null, null, null, null, null, AbstractC4806iN.d, to, ((i6 >> 6) & 14) | 805306368, 510);
            to.r(true);
            to.r(true);
            c5188ju03 = c5188ju05;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1249Ma((Object) c5188ju03, (Object) interfaceC0543Ff0, interfaceC0439Ef0, i, i2, 4);
        }
    }

    public static final void d(C5188ju0 c5188ju0, boolean z, boolean z2, C5939mu0 c5939mu0, C6189nu0 c6189nu0, C6189nu0 c6189nu02, InterfaceC0439Ef0 interfaceC0439Ef0, C7738u60 c7738u60, TO to, int i) {
        int i2;
        to.d0(983681496);
        if ((i & 14) == 0) {
            i2 = (to.g(c5188ju0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(c5939mu0) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(c6189nu0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.i(c6189nu02) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i2 |= to.i(c7738u60) ? 8388608 : 4194304;
        }
        if ((i2 & 23967451) == 4793490 && to.F()) {
            to.V();
        } else {
            C1589Ph.a.a();
            AbstractC6028nG.f(d.d(C9113zb1.b, 1.0f), AbstractC6304oM1.b(12), HY2.a(ZK.b(0.5f, C1589Ph.c().h), to), null, null, AbstractC1416Np2.o(56815180, to, new C5439ku0(z, c6189nu0, z2, c6189nu02, interfaceC0439Ef0, c7738u60, c5188ju0, c5939mu0)), to, 196614);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new QS(c5188ju0, z, z2, c5939mu0, c6189nu0, c6189nu02, interfaceC0439Ef0, c7738u60, i);
        }
    }

    public static final void e(IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, ArrayList arrayList) {
        interfaceC1367Nd1.setValue(arrayList);
        SharedPreferences.Editor edit = iw1.m().edit();
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C5188ju0 c5188ju0 = (C5188ju0) it.next();
            c5188ju0.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c5188ju0.a);
            jSONObject.put("tag", c5188ju0.b);
            jSONObject.put("kind", c5188ju0.c);
            jSONObject.put("baseUrl", c5188ju0.d);
            jSONObject.put("apiKey", c5188ju0.e);
            jSONObject.put("model", c5188ju0.f);
            jSONObject.put("enabled", c5188ju0.g);
            jSONArray.put(jSONObject);
        }
        edit.putString("image_providers_json", jSONArray.toString()).apply();
    }

    public static final void f(String str, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        long b;
        to.d0(1724339920);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            if (z) {
                C1589Ph.a.a();
                b = C1589Ph.c().p;
            } else {
                C1589Ph.a.a();
                b = ZK.b(0.3f, C1589Ph.c().q);
            }
            long j = b;
            C6655pl2 D = C1779Rc1.D();
            InterfaceC0216Cb1 o = a.o(C9113zb1.b, 5, 0.0f, 2);
            to.b0(-57350724);
            boolean z2 = (i3 & 896) == 256;
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                Q = new D4(interfaceC0439Ef0, 7);
                to.l0(Q);
            }
            to.r(false);
            AbstractC2020Tk2.b(str, androidx.compose.foundation.a.e(o, z, null, null, (InterfaceC0439Ef0) Q, 6), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, i3 & 14, 0, 65528);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3313cQ(str, z, interfaceC0439Ef0, i, 1);
        }
    }

    public static List g(EnumC7197rw1 enumC7197rw1) {
        int ordinal = enumC7197rw1.ordinal();
        if (ordinal == 0) {
            return TK.m(new C4780iG1(enumC7197rw1, 1, "Hand the video to Instagram's reel editor (it opens with the video already loaded)"), new C4780iG1(enumC7197rw1, 2, "In Instagram's reel editor press 'Next' at the bottom right; add no music, text or stickers"), new C4780iG1(enumC7197rw1, 3, "On Instagram's 'New reel' screen tap 'Write a caption and add hashtags…' and type the caption exactly"), new C4780iG1(enumC7197rw1, 4, "Press Instagram's 'Share' button at the bottom right ONCE"), new C4780iG1(enumC7197rw1, 5, "Check that Instagram is uploading or showing the new reel"));
        }
        if (ordinal == 1) {
            return TK.m(new C4780iG1(enumC7197rw1, 1, "Hand the video to Facebook's reel composer (it opens with the video already loaded)"), new C4780iG1(enumC7197rw1, 2, "In Facebook's reel composer press 'Next' until the screen with the description field shows; add no music, text, effects or stickers"), new C4780iG1(enumC7197rw1, 3, "In Facebook's reel composer tap the description field ('Describe your reel…') and type the caption exactly"), new C4780iG1(enumC7197rw1, 4, "Press Facebook's publish button ('Share now', 'Share' or 'Post') ONCE; never a 'Share to …' switch, Boost or Accounts Center"), new C4780iG1(enumC7197rw1, 5, "Check that Facebook is uploading or showing the new reel"));
        }
        throw new RuntimeException();
    }

    public static int h(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case TYPE_UINT32_VALUE:
                return 14;
            case TYPE_ENUM_VALUE:
                return 15;
            case 15:
            default:
                return 0;
            case 16:
                return 17;
        }
    }
}
