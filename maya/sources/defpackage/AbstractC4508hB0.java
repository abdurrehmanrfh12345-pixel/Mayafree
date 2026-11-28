package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: hB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4508hB0 {
    public static final UG a = new UG(19);
    public static final C0767Hj0 b = new C0767Hj0(19);

    public static final void a(IW1 iw1, TO to, int i) {
        to.d0(-1208912964);
        to.b0(2133380707);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(iw1.o(), c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        Object k = AbstractC2628Zg2.k(2133383048, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(Boolean.valueOf(iw1.q()), c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(2133385445, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(iw1.p(), c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(2133387762, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(2133389655, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(2133397146, to, false);
        if (k5 == c0767Hj0) {
            k5 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
        Object k6 = AbstractC2628Zg2.k(2133399291, to, false);
        if (k6 == c0767Hj0) {
            k6 = AbstractC6217o03.g(I30.N, c7562tO2);
            to.l0(k6);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
        Object k7 = AbstractC2628Zg2.k(2133406687, to, false);
        if (k7 == c0767Hj0) {
            k7 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k7;
        to.r(false);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q2).N;
        C6675pq2 g = AbstractC4817iP2.g(to);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(2133439861);
        Object Q3 = to.Q();
        if (Q3 == c0767Hj0) {
            Q3 = Boolean.valueOf(OR2.f(context));
            to.l0(Q3);
        }
        boolean booleanValue = ((Boolean) Q3).booleanValue();
        to.r(false);
        AbstractC5106jZ2.e(p13.g(R.string.settings_voice_subagents_title, to), "subagents.brain", AbstractC1416Np2.o(-1020584930, to, new C0321Db2(booleanValue, iw1, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd1, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd14, interfaceC1367Nd18, (AS) interfaceC7329sT, g)), to, 432);
        C4363gb2 c4363gb2 = (C4363gb2) interfaceC1367Nd18.getValue();
        if (c4363gb2 != null) {
            to.b0(186114663);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj0) {
                Q4 = new C6348oX1(interfaceC1367Nd18, 25);
                to.l0(Q4);
            }
            to.r(false);
            AbstractC7578tS2.a((InterfaceC0439Ef0) Q4, AbstractC1416Np2.o(519500233, to, new C2089Uc(c4363gb2, interfaceC1367Nd15, interfaceC1367Nd1, iw1, interfaceC1367Nd17, interfaceC1367Nd18, 9)), null, AbstractC1416Np2.o(-828633337, to, new Z62(interfaceC1367Nd18, 3)), null, AbstractC3055bO.d, AbstractC1416Np2.o(1444133604, to, new RM1(c4363gb2, 12)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3476d4(iw1, i, 12);
        }
    }

    public static final void b(int i, TO to) {
        to.d0(543172821);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            InterfaceC1367Nd1 b2 = AbstractC6217o03.b(C1543Ov1.c, to);
            long currentTimeMillis = System.currentTimeMillis();
            C1589Ph.a.a();
            AbstractC6028nG.f(d.d(C9113zb1.b, 1.0f), AbstractC6304oM1.b(12), HY2.a(ZK.b(0.5f, C1589Ph.c().h), to), null, null, AbstractC1416Np2.o(-29619895, to, new S31(currentTimeMillis, b2, 1)), to, 196614);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 15);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0164, code lost:
    
        if (defpackage.TX2.b(r74.Q(), java.lang.Integer.valueOf(r9)) == false) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0557  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(IW1 iw1, C4363gb2 c4363gb2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2) {
        C6060nO c6060nO;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        Object obj;
        C0767Hj0 c0767Hj0;
        C9113zb1 c9113zb1;
        float f;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        int i3;
        String str;
        String str2;
        String str3;
        float f2;
        C9113zb1 c9113zb12;
        String str4;
        TO to2;
        C1727Qp1 c1727Qp1;
        long j;
        float f3;
        C9113zb1 c9113zb13;
        TO to3;
        boolean z;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        to.d0(616315781);
        C4363gb2 c4363gb22 = (i2 & 2) != 0 ? null : c4363gb2;
        Object Q = to.Q();
        C0767Hj0 c0767Hj02 = OO.a;
        if (Q == c0767Hj02) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        C6675pq2 g = AbstractC4817iP2.g(to);
        to.b0(-1779103504);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj02) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(-1779101721, to, false);
        if (k == c0767Hj02) {
            k = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-1779099395, to, false);
        if (k2 == c0767Hj02) {
            if (c4363gb22 == null || (str9 = c4363gb22.b) == null) {
                str9 = "";
            }
            k2 = AbstractC6217o03.g(str9, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(-1779097247, to, false);
        if (k3 == c0767Hj02) {
            if (c4363gb22 == null || (str8 = c4363gb22.c) == null) {
                str8 = "";
            }
            k3 = AbstractC6217o03.g(str8, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(-1779095041, to, false);
        if (k4 == c0767Hj02) {
            if (c4363gb22 == null || (str7 = c4363gb22.e) == null) {
                str7 = "";
            }
            k4 = AbstractC6217o03.g(str7, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(-1779092864, to, false);
        if (k5 == c0767Hj02) {
            if (c4363gb22 == null || (str6 = c4363gb22.d) == null) {
                str6 = "";
            }
            k5 = AbstractC6217o03.g(str6, c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k5;
        Object k6 = AbstractC2628Zg2.k(-1779090701, to, false);
        if (k6 == c0767Hj02) {
            if (c4363gb22 == null || (str5 = c4363gb22.f) == null) {
                str5 = "openai";
            }
            k6 = AbstractC6217o03.g(str5, c7562tO2);
            to.l0(k6);
        }
        InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k6;
        Object k7 = AbstractC2628Zg2.k(-1779087792, to, false);
        if (k7 == c0767Hj02) {
            k7 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k7;
        Object k8 = AbstractC2628Zg2.k(-1779078824, to, false);
        if (k8 == c0767Hj02) {
            k8 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k8);
        }
        InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k8;
        to.r(false);
        C9113zb1 c9113zb14 = C9113zb1.b;
        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i4 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, c9113zb14);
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
        C6060nO c6060nO2 = JO.f;
        YQ2.c(to, c6060nO2, a2);
        C6060nO c6060nO3 = JO.e;
        YQ2.c(to, c6060nO3, n);
        C6060nO c6060nO4 = JO.g;
        if (to.O) {
            c6060nO = c6060nO2;
        } else {
            c6060nO = c6060nO2;
        }
        AbstractC4244g8.n(i4, to, i4, c6060nO4);
        C6060nO c6060nO5 = JO.d;
        YQ2.c(to, c6060nO5, h);
        to.b0(352667650);
        Object Q3 = to.Q();
        if (Q3 == c0767Hj02) {
            Q3 = new C6348oX1(interfaceC1367Nd111, 21);
            to.l0(Q3);
        }
        to.r(false);
        C6060nO c6060nO6 = c6060nO;
        C4363gb2 c4363gb23 = c4363gb22;
        AbstractC6028nG.g((InterfaceC0439Ef0) Q3, d.d(c9113zb14, 1.0f), false, null, null, null, null, null, null, AbstractC1416Np2.o(-74045993, to, new C1689Qg(interfaceC1367Nd112, 23)), to, 805306422, 508);
        boolean booleanValue = ((Boolean) interfaceC1367Nd111.getValue()).booleanValue();
        to.b0(352674915);
        Object Q4 = to.Q();
        if (Q4 == c0767Hj02) {
            interfaceC1367Nd1 = interfaceC1367Nd111;
            Q4 = new C6348oX1(interfaceC1367Nd1, 22);
            to.l0(Q4);
        } else {
            interfaceC1367Nd1 = interfaceC1367Nd111;
        }
        to.r(false);
        AbstractC8611xb.a(booleanValue, (InterfaceC0439Ef0) Q4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1780203744, to, new C8475x3(interfaceC1367Nd112, interfaceC1367Nd17, interfaceC1367Nd18, interfaceC1367Nd110, interfaceC1367Nd16, interfaceC1367Nd1, 11)), to, 48, 48, 2044);
        float f4 = 8;
        String str10 = (String) AbstractC4244g8.i(c9113zb14, f4, to, interfaceC1367Nd16);
        C2895ak2 o = AbstractC5106jZ2.o(to);
        C6013nC0 c6013nC0 = new C6013nC0(0, null, 0, 6, 119);
        InterfaceC0216Cb1 d = d.d(c9113zb14, 1.0f);
        to.b0(352700761);
        Object Q5 = to.Q();
        if (Q5 == c0767Hj02) {
            Q5 = new C5733m42(interfaceC1367Nd16, 11);
            to.l0(Q5);
        }
        to.r(false);
        AbstractC6028nG.i(str10, (InterfaceC0543Ff0) Q5, d, false, false, null, null, AbstractC3055bO.g, null, null, null, null, null, false, null, c6013nC0, null, true, 0, 0, null, o, to, 12583344, 12779520, 0, 1933176);
        to.b0(352714548);
        if (TX2.b((String) interfaceC1367Nd110.getValue(), "openai")) {
            String str11 = (String) AbstractC4244g8.i(c9113zb14, f4, to, interfaceC1367Nd17);
            C2895ak2 o2 = AbstractC5106jZ2.o(to);
            C6013nC0 c6013nC02 = new C6013nC0(0, null, 0, 6, 119);
            InterfaceC0216Cb1 d2 = d.d(c9113zb14, 1.0f);
            to.b0(352717853);
            Object Q6 = to.Q();
            if (Q6 == c0767Hj02) {
                Q6 = new C5733m42(interfaceC1367Nd17, 12);
                to.l0(Q6);
            }
            to.r(false);
            c0767Hj0 = c0767Hj02;
            f = f4;
            c9113zb1 = c9113zb14;
            interfaceC1367Nd12 = interfaceC1367Nd17;
            obj = "openai";
            AbstractC6028nG.i(str11, (InterfaceC0543Ff0) Q6, d2, false, false, null, null, AbstractC3055bO.h, null, null, null, null, null, false, null, c6013nC02, null, true, 0, 0, null, o2, to, 12583344, 12779520, 0, 1933176);
        } else {
            interfaceC1367Nd12 = interfaceC1367Nd17;
            obj = "openai";
            c0767Hj0 = c0767Hj02;
            c9113zb1 = c9113zb14;
            f = f4;
        }
        to.r(false);
        float f5 = f;
        C9113zb1 c9113zb15 = c9113zb1;
        AbstractC8216w03.a(to, d.f(c9113zb15, f5));
        String str12 = (String) interfaceC1367Nd18.getValue();
        C2895ak2 o3 = AbstractC5106jZ2.o(to);
        C6013nC0 c6013nC03 = new C6013nC0(0, null, 0, 6, 119);
        InterfaceC0216Cb1 d3 = d.d(c9113zb15, 1.0f);
        to.b0(352729851);
        Object Q7 = to.Q();
        C0767Hj0 c0767Hj03 = c0767Hj0;
        if (Q7 == c0767Hj03) {
            interfaceC1367Nd13 = interfaceC1367Nd18;
            Q7 = new C5733m42(interfaceC1367Nd13, 13);
            to.l0(Q7);
        } else {
            interfaceC1367Nd13 = interfaceC1367Nd18;
        }
        to.r(false);
        InterfaceC1367Nd1 interfaceC1367Nd113 = interfaceC1367Nd13;
        AbstractC6028nG.i(str12, (InterfaceC0543Ff0) Q7, d3, false, false, null, null, AbstractC1416Np2.o(238165553, to, new Z62(interfaceC1367Nd110, 2)), null, null, null, null, null, false, null, c6013nC03, null, true, 0, 0, null, o3, to, 12583344, 12779520, 0, 1933176);
        String str13 = (String) AbstractC4244g8.i(c9113zb15, f5, to, interfaceC1367Nd19);
        C6013nC0 c6013nC04 = new C6013nC0(0, null, 0, 7, 119);
        C4923iq1 c4923iq1 = new C4923iq1();
        C2895ak2 o4 = AbstractC5106jZ2.o(to);
        InterfaceC0216Cb1 d4 = d.d(c9113zb15, 1.0f);
        to.b0(352754460);
        Object Q8 = to.Q();
        if (Q8 == c0767Hj03) {
            i3 = 14;
            Q8 = new C5733m42(interfaceC1367Nd19, i3);
            to.l0(Q8);
        } else {
            i3 = 14;
        }
        to.r(false);
        AbstractC6028nG.i(str13, (InterfaceC0543Ff0) Q8, d4, false, false, null, null, AbstractC1416Np2.o(-1457857806, to, new Z62(interfaceC1367Nd110, 1)), null, null, null, null, null, false, c4923iq1, c6013nC04, null, true, 0, 0, null, o4, to, 12583344, 12779520, 0, 1916792);
        String str14 = (String) interfaceC1367Nd16.getValue();
        if (AbstractC2396Xa2.p(str14)) {
            String str15 = (String) interfaceC1367Nd112.getValue();
            str = str15 != null ? str15 : "";
        } else {
            str = str14;
        }
        Set set = C4363gb2.h;
        String str16 = (String) interfaceC1367Nd12.getValue();
        String str17 = (String) interfaceC1367Nd113.getValue();
        String str18 = (String) interfaceC1367Nd110.getValue();
        if (AbstractC2396Xa2.p(str) || str.equals("Pick a preset")) {
            str2 = "Give this provider a name.";
        } else {
            Object obj2 = obj;
            if (str18.equals(obj2) && AbstractC2396Xa2.p(AbstractC6209nz0.f(str16))) {
                str2 = "Base URL needs a full address, e.g. https://api.groq.com/openai/v1";
            } else {
                if (!str18.equals(obj2) || !AbstractC2396Xa2.p(str17)) {
                    str3 = null;
                    to.b0(352795982);
                    if (str3 != null) {
                        str4 = str;
                        to2 = to;
                        f2 = f5;
                        c9113zb12 = c9113zb15;
                    } else {
                        AbstractC8216w03.a(to, d.f(c9113zb15, f5));
                        C1589Ph.a.a();
                        f2 = f5;
                        c9113zb12 = c9113zb15;
                        str4 = str;
                        AbstractC2020Tk2.b(str3, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                        to2 = to;
                    }
                    to2.r(false);
                    c1727Qp1 = (C1727Qp1) interfaceC1367Nd15.getValue();
                    to2.b0(352817535);
                    if (c1727Qp1 != null) {
                        to3 = to2;
                        z = false;
                        f3 = f2;
                        c9113zb13 = c9113zb12;
                    } else {
                        float f6 = f2;
                        C9113zb1 c9113zb16 = c9113zb12;
                        AbstractC8216w03.a(to2, d.f(c9113zb16, f6));
                        String str19 = (String) c1727Qp1.O;
                        if (((Boolean) c1727Qp1.N).booleanValue()) {
                            C1589Ph.a.a();
                            j = C1589Ph.c().q;
                        } else {
                            C1589Ph.a.a();
                            j = C1589Ph.c().k;
                        }
                        f3 = f6;
                        c9113zb13 = c9113zb16;
                        AbstractC2020Tk2.b(str19, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                        to3 = to;
                        z = false;
                    }
                    to3.r(z);
                    C9113zb1 c9113zb17 = c9113zb13;
                    AbstractC8216w03.a(to3, d.f(c9113zb17, 10));
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f3), C7363sb1.X, to3, 6);
                    int i5 = to3.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to3, c9113zb17);
                    if (z2) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to3.O) {
                        to3.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to3, c6060nO6, b2);
                    YQ2.c(to3, c6060nO3, n2);
                    if (to3.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to3, i5, c6060nO4);
                    }
                    YQ2.c(to3, c6060nO5, h2);
                    boolean z3 = str3 == null ? true : z;
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    C1325Mt a3 = AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14);
                    to3.b0(1934167650);
                    String str20 = str4;
                    boolean g2 = (((((i & 896) ^ 384) <= 256 || !to3.g(interfaceC0543Ff0)) && (i & 384) != 256) ? z : true) | (((((i & 112) ^ 48) <= 32 || !to3.g(c4363gb23)) && (i & 48) != 32) ? z : true) | to3.g(str20);
                    Object Q9 = to.Q();
                    if (g2 || Q9 == c0767Hj03) {
                        Q9 = new C4316gQ(interfaceC0543Ff0, c4363gb23, str20, interfaceC1367Nd12, interfaceC1367Nd19, interfaceC1367Nd113, interfaceC1367Nd110, 15);
                        to3.l0(Q9);
                    }
                    to3.r(z);
                    boolean z4 = z;
                    AbstractC6028nG.c((InterfaceC0439Ef0) Q9, null, z3, null, a3, null, null, null, null, AbstractC1416Np2.o(28064907, to3, new I4(c4363gb23, 28)), to, 805306368, 490);
                    AbstractC6028nG.g(new C2571Ys1((AS) interfaceC7329sT, interfaceC1367Nd14, interfaceC1367Nd15, iw1, g, c4363gb23, str20, interfaceC1367Nd12, interfaceC1367Nd19, interfaceC1367Nd113, interfaceC1367Nd110), null, (str3 != null || ((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) ? z4 : true, null, null, null, null, null, null, AbstractC1416Np2.o(2124258619, to3, new C1689Qg(interfaceC1367Nd14, 22)), to, 805306368, 506);
                    AbstractC6028nG.g(interfaceC0439Ef0, null, false, null, null, null, null, null, null, AbstractC3055bO.i, to, ((i >> 9) & 14) | 805306368, 510);
                    C5276kF1 f7 = AbstractC4244g8.f(to3, true, true);
                    if (f7 != null) {
                        f7.d = new C1981Tb(iw1, c4363gb23, interfaceC0543Ff0, interfaceC0439Ef0, i, i2, 2);
                        return;
                    }
                    return;
                }
                str2 = "Model id is required — copy the exact id from the provider, not its display name.";
            }
        }
        str3 = str2;
        to.b0(352795982);
        if (str3 != null) {
        }
        to2.r(false);
        c1727Qp1 = (C1727Qp1) interfaceC1367Nd15.getValue();
        to2.b0(352817535);
        if (c1727Qp1 != null) {
        }
        to3.r(z);
        C9113zb1 c9113zb172 = c9113zb13;
        AbstractC8216w03.a(to3, d.f(c9113zb172, 10));
        C8803yM1 b22 = AbstractC8553xM1.b(AbstractC3385ci.g(f3), C7363sb1.X, to3, 6);
        int i52 = to3.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h22 = CP0.h(to3, c9113zb172);
        if (z2) {
        }
    }

    public static final C4363gb2 d(C4363gb2 c4363gb2, String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        String uuid;
        if (c4363gb2 == null || (uuid = c4363gb2.a) == null) {
            uuid = UUID.randomUUID().toString();
        }
        return new C4363gb2(uuid, str, AbstractC6209nz0.f((String) interfaceC1367Nd1.getValue()), AbstractC6209nz0.e((String) interfaceC1367Nd12.getValue()), AbstractC1564Pa2.s0((String) interfaceC1367Nd13.getValue()).toString(), (String) interfaceC1367Nd14.getValue(), c4363gb2 != null ? c4363gb2.g : true);
    }

    public static final void e(C4363gb2 c4363gb2, int i, boolean z, boolean z2, boolean z3, C1727Qp1 c1727Qp1, C5939mu0 c5939mu0, C6189nu0 c6189nu0, C6189nu0 c6189nu02, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, C6468p1 c6468p1, TO to, int i2, int i3) {
        int i4;
        int i5;
        to.d0(1965763543);
        if ((i2 & 14) == 0) {
            i4 = (to.g(c4363gb2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= to.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i4 |= to.h(z2) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i4 |= to.h(z3) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i4 |= to.g(c1727Qp1) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i4 |= to.i(c5939mu0) ? 1048576 : 524288;
        }
        if ((29360128 & i2) == 0) {
            i4 |= to.i(c6189nu0) ? 8388608 : 4194304;
        }
        if ((234881024 & i2) == 0) {
            i4 |= to.i(c6189nu02) ? 67108864 : 33554432;
        }
        if ((i2 & 1879048192) == 0) {
            i4 |= to.i(interfaceC0439Ef0) ? 536870912 : 268435456;
        }
        if ((i3 & 14) == 0) {
            i5 = i3 | (to.i(interfaceC0439Ef02) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 112) == 0) {
            i5 |= to.i(c6468p1) ? 32 : 16;
        }
        if ((i4 & 1533916891) == 306783378 && (i5 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C1589Ph.a.a();
            AbstractC6028nG.f(d.d(C9113zb1.b, 1.0f), AbstractC6304oM1.b(12), HY2.a(ZK.b(0.5f, C1589Ph.c().h), to), null, null, AbstractC1416Np2.o(-1416228637, to, new C0113Bb2(i, c4363gb2, z, c6189nu0, z2, c6189nu02, interfaceC0439Ef0, interfaceC0439Ef02, c5939mu0, c6468p1, z3, c1727Qp1)), to, 196614);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new IU1(c4363gb2, i, z, z2, z3, c1727Qp1, c5939mu0, c6189nu0, c6189nu02, interfaceC0439Ef0, interfaceC0439Ef02, c6468p1, i2, i3);
        }
    }

    public static final void f(IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, ArrayList arrayList) {
        interfaceC1367Nd1.setValue(arrayList);
        SharedPreferences.Editor edit = iw1.m().edit();
        Set set = C4363gb2.h;
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C4363gb2 c4363gb2 = (C4363gb2) it.next();
            c4363gb2.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c4363gb2.a);
            jSONObject.put("tag", c4363gb2.b);
            jSONObject.put("baseUrl", c4363gb2.c);
            jSONObject.put("apiKey", c4363gb2.d);
            jSONObject.put("model", c4363gb2.e);
            jSONObject.put("kind", c4363gb2.f);
            jSONObject.put("enabled", c4363gb2.g);
            jSONArray.put(jSONObject);
        }
        edit.putString("subagent_keys_json", jSONArray.toString()).apply();
    }

    public static final void g(String str, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        long b2;
        to.d0(496056947);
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
                b2 = C1589Ph.c().p;
            } else {
                C1589Ph.a.a();
                b2 = ZK.b(0.3f, C1589Ph.c().q);
            }
            long j = b2;
            C6655pl2 z2 = C1779Rc1.z();
            InterfaceC0216Cb1 o = a.o(C9113zb1.b, 6, 0.0f, 2);
            to.b0(-102080772);
            boolean z3 = (i3 & 896) == 256;
            Object Q = to.Q();
            if (z3 || Q == OO.a) {
                Q = new D4(interfaceC0439Ef0, 19);
                to.l0(Q);
            }
            to.r(false);
            AbstractC2020Tk2.b(str, androidx.compose.foundation.a.e(o, z, null, null, (InterfaceC0439Ef0) Q, 6), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z2, to, i3 & 14, 0, 65528);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3313cQ(str, z, interfaceC0439Ef0, i, 3);
        }
    }

    public static int h(List list, ArrayList arrayList, Set set, long j) {
        C9196zw0 v0 = SK.v0(list);
        HashMap hashMap = new HashMap();
        Iterator it = v0.iterator();
        while (true) {
            A10 a10 = (A10) it;
            if (!a10.O.hasNext()) {
                break;
            }
            C8946yw0 c8946yw0 = (C8946yw0) a10.next();
            hashMap.put(Long.valueOf(((O71) c8946yw0.b).a), Integer.valueOf(c8946yw0.a));
        }
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            O71 o71 = (O71) it2.next();
            if (o71.a != 0) {
                String str = o71.b;
                if (!AbstractC2396Xa2.p(str)) {
                    long j2 = o71.a;
                    Integer num = (Integer) hashMap.get(Long.valueOf(j2));
                    String str2 = o71.c;
                    if (num != null) {
                        O71 o712 = (O71) list.get(num.intValue());
                        boolean b2 = true ^ TX2.b(o712.b, str);
                        O71 a2 = O71.a(o71, 0L, null, null, 0L, AbstractC4997j81.a(str2, str), Math.max(o712.g, o71.g), o712.h, (b2 || !TX2.b(o712.c, str2)) ? j : o712.i, o712.j, o712.k, o712.l, o712.m, o712.n, o712.o, b2 ? 0L : o712.p, b2 ? "" : o712.q, o712.r, 31);
                        if (!o712.equals(a2)) {
                            list.set(num.intValue(), a2);
                        }
                    } else {
                        list.add(O71.a(o71, 0L, null, null, 0L, AbstractC4997j81.a(str2, str), 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262111));
                        hashMap.put(Long.valueOf(j2), Integer.valueOf(list.size() - 1));
                    }
                    i++;
                }
            }
        }
        if (!set.isEmpty()) {
            int size = list.size();
            YK.y(list, new P71(set, 0));
            i += size - list.size();
        }
        if (i > 0 && list.size() > 1) {
            XK.v(list, new C4528hG0(17));
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0004, B:10:0x0029, B:12:0x0031, B:14:0x003e, B:15:0x0043, B:17:0x0054, B:22:0x005e, B:24:0x006a, B:30:0x0013, B:32:0x001b), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList i(String str) {
        ArrayList arrayList;
        Character F;
        JSONArray jSONArray;
        int length;
        int i;
        JSONArray jSONArray2;
        try {
            F = AbstractC1564Pa2.F(AbstractC1564Pa2.w0(str).toString());
        } catch (Exception unused) {
            arrayList = null;
        }
        if (F != null && F.charValue() == '[') {
            jSONArray = new JSONArray(str);
            arrayList = new ArrayList(jSONArray.length());
            length = jSONArray.length();
            i = 0;
            while (i < length) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("text");
                    if (!AbstractC2396Xa2.p(optString)) {
                        jSONArray2 = jSONArray;
                        arrayList.add(new O71(optJSONObject.optLong("id"), optString, optJSONObject.optString("category", "general"), optJSONObject.optLong("createdAt"), optJSONObject.optString("source", ""), optJSONObject.optString("type", ""), optJSONObject.optInt("importance", 0), optJSONObject.optString("origin", ""), optJSONObject.optLong("updatedAt", 0L), optJSONObject.optLong("lastUsedAt", 0L), optJSONObject.optInt("useCount", 0), optJSONObject.optString("provenance", ""), optJSONObject.optLong("docId", 0L), optJSONObject.optLong("hiddenBy", 0L), optJSONObject.optString("hiddenWhy", ""), optJSONObject.optLong("eventAt", 0L), optJSONObject.optString("attr", ""), optJSONObject.optBoolean("restored", false)));
                        i++;
                        jSONArray = jSONArray2;
                    }
                }
                jSONArray2 = jSONArray;
                i++;
                jSONArray = jSONArray2;
            }
            return arrayList;
        }
        if (F.charValue() == '{') {
            jSONArray = new JSONObject(str).optJSONArray("facts");
            if (jSONArray == null) {
                jSONArray = new JSONArray();
            }
            arrayList = new ArrayList(jSONArray.length());
            length = jSONArray.length();
            i = 0;
            while (i < length) {
            }
            return arrayList;
        }
        return null;
    }

    public static String j(List list, long j) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            O71 o71 = (O71) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", o71.a);
            jSONObject.put("text", o71.b);
            jSONObject.put("category", o71.c);
            jSONObject.put("createdAt", o71.d);
            String str = o71.e;
            if (str.length() > 0) {
                jSONObject.put("source", str);
            }
            jSONObject.put("type", o71.f);
            jSONObject.put("importance", o71.g);
            jSONObject.put("origin", o71.h);
            jSONObject.put("updatedAt", o71.i);
            jSONObject.put("lastUsedAt", o71.j);
            jSONObject.put("useCount", o71.k);
            String str2 = o71.l;
            if (str2.length() > 0) {
                jSONObject.put("provenance", str2);
            }
            long j2 = o71.m;
            if (j2 != 0) {
                jSONObject.put("docId", j2);
            }
            long j3 = o71.n;
            if (j3 != 0) {
                jSONObject.put("hiddenBy", j3);
            }
            String str3 = o71.o;
            if (str3.length() > 0) {
                jSONObject.put("hiddenWhy", str3);
            }
            long j4 = o71.p;
            if (j4 != 0) {
                jSONObject.put("eventAt", j4);
            }
            String str4 = o71.q;
            if (str4.length() > 0) {
                jSONObject.put("attr", str4);
            }
            if (o71.r) {
                jSONObject.put("restored", true);
            }
            jSONArray.put(jSONObject);
        }
        return new JSONObject().put("schema", 3).put("savedAt", j).put("facts", jSONArray).toString();
    }

    public static final long k(KeyEvent keyEvent) {
        return AbstractC7102rY2.a(keyEvent.getKeyCode());
    }

    public static final int l(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final void m(InterfaceC5580lT interfaceC5580lT, Throwable th) {
        Throwable runtimeException;
        Iterator it = AbstractC6330oT.a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC6080nT) it.next()).R(interfaceC5580lT, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC4817iP2.c(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            AbstractC4817iP2.c(th, new PX(interfaceC5580lT));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
