package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class HS2 {
    public static final void a(IW1 iw1, boolean z, TO to, int i, int i2) {
        to.d0(1686153197);
        boolean z2 = (i2 & 2) != 0 ? false : z;
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(-787241489);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(-787237142, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g("Aoede", c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-787234612, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(-787233044, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(-787231444, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        to.r(false);
        AbstractC6793qJ2.e(to, new C4204fy2(iw1, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd1, null), C0589Fq2.a);
        if (!((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C4455gy2(iw1, z2, i, i2, 0);
                return;
            }
            return;
        }
        e((String) interfaceC1367Nd12.getValue(), (String) interfaceC1367Nd13.getValue(), (String) interfaceC1367Nd14.getValue(), (String) interfaceC1367Nd15.getValue(), z2, new C2089Uc((AS) interfaceC7329sT, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, iw1, 10), to, (i << 9) & 57344);
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C4455gy2(iw1, z2, i, i2, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bc, code lost:
    
        if (r10 == null) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v19, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        String str2;
        Object obj;
        NB1 nb1;
        boolean z;
        int i3;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        Object obj2;
        Object obj3;
        InterfaceC1693Qh interfaceC1693Qh;
        C9113zb1 c9113zb1;
        C0204By1 c0204By1;
        String str3;
        boolean z2;
        float f;
        boolean z3;
        ?? r14;
        boolean z4;
        boolean z5;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        String str4;
        boolean z6;
        C5802mM c5802mM;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        int i4 = 4;
        to.d0(-1495799616);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i5 = i2;
        if ((i5 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C0204By1 k = YS2.k(to);
            C0767Hj0.V.o(6, to);
            YS2.b(k, to, 8);
            int i6 = i5 & 14;
            AbstractC6793qJ2.b(str, new C6916qo1(i4, k, str), to);
            Object Q = to.Q();
            Object obj4 = OO.a;
            if (Q == obj4) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(k.c, to);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(k.e, to);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(k.g, to);
            MY my = (MY) ((C0308Cy1) d2.getValue()).e.get(str);
            C4628hf0 b = ((C0308Cy1) d2.getValue()).b(str);
            if (b != null && (str2 = b.b) != null) {
                if (AbstractC2396Xa2.p(str2)) {
                    str2 = null;
                }
            }
            str2 = str;
            List list = my != null ? my.b : null;
            if (list == null) {
                list = H30.N;
            }
            to.b0(-1735763146);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == obj4) {
                Q2 = AbstractC6217o03.g("", c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q2;
            Object k2 = AbstractC2628Zg2.k(-1735761511, to, false);
            if (k2 == obj4) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-1735759829, to, false);
            if (k3 == obj4) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-1735757451, to, false);
            if (k4 == obj4) {
                k4 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-1735754293, to, false);
            if (k5 == obj4) {
                k5 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(-1735752007, to, false);
            if (k6 == obj4) {
                k6 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(-1735750247, to, false);
            if (k7 == obj4) {
                k7 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k7;
            to.r(false);
            JF0 a = KF0.a(to);
            to.b0(-1735744097);
            boolean z7 = i6 == 4;
            Object Q3 = to.Q();
            if (z7 || Q3 == obj4) {
                Q3 = AbstractC5717m03.i(-1);
                to.l0(Q3);
            }
            to.r(false);
            List list2 = list;
            AbstractC6793qJ2.e(to, new C1755Qw1(list, my, k, str, a, (C2663Zp1) Q3, null), Integer.valueOf(list.size()));
            FillElement fillElement = d.c;
            List list3 = C0651Gg0.H;
            InterfaceC0216Cb1 c = XT2.c(XT2.b(a.b(fillElement, C0651Gg0.a, PO2.a)));
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C2449Xo c2449Xo = C7363sb1.a0;
            C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i7 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            InterfaceC1693Qh interfaceC1693Qh2 = to.a;
            if (!(interfaceC1693Qh2 instanceof InterfaceC1693Qh)) {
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            Iterator it = ((List) d3.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                C0623Fz0 c0623Fz0 = (C0623Fz0) obj;
                if (c0623Fz0.c && TX2.b(c0623Fz0.d.a, str) && !c0623Fz0.f.O) {
                    break;
                }
            }
            C0623Fz0 c0623Fz02 = (C0623Fz0) obj;
            if (b == null || (nb1 = b.c) == null) {
                nb1 = NB1.R;
            }
            NB1 nb12 = nb1;
            to.b0(1752933742);
            String j = b == null ? null : YS2.j(b, to);
            to.r(false);
            to.b0(1752933551);
            if (j == null) {
                j = p13.g(R.string.toolsui_play_chat_not_friend, to);
            }
            String str5 = j;
            Object k8 = AbstractC2628Zg2.k(1752937992, to, false);
            if (k8 == obj4) {
                k8 = new A71(interfaceC1367Nd16, 11);
                to.l0(k8);
            }
            InterfaceC0439Ef0 interfaceC0439Ef05 = (InterfaceC0439Ef0) k8;
            to.r(false);
            to.b0(1752939447);
            if (b == null || c0623Fz02 != null || ((C0308Cy1) d2.getValue()).c(str)) {
                z = false;
                i3 = 12;
                interfaceC0439Ef03 = null;
            } else {
                to.b0(1752941544);
                Object Q4 = to.Q();
                if (Q4 == obj4) {
                    i3 = 12;
                    Q4 = new A71(interfaceC1367Nd18, i3);
                    to.l0(Q4);
                } else {
                    i3 = 12;
                }
                z = false;
                to.r(false);
                interfaceC0439Ef03 = (InterfaceC0439Ef0) Q4;
            }
            to.r(z);
            String str6 = str2;
            AbstractC5333kT2.c(str2, str, nb12, str5, interfaceC0439Ef0, interfaceC0439Ef05, null, interfaceC0439Ef03, 0L, to, ((i5 << 3) & 112) | 196608 | ((i5 << 9) & 57344));
            C9113zb1 c9113zb12 = C9113zb1.b;
            float f2 = 12;
            InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(c9113zb12, f2, 0.0f, 2);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i8 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!(interfaceC1693Qh2 instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo02);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO2 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO2);
            }
            YQ2.c(to, JO.d, h2);
            YS2.a((C2379Ww1) d.getValue(), new C7878uf0(k, 4), null, to, 0);
            to.r(true);
            Iterator it2 = ((List) d3.getValue()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                C0623Fz0 c0623Fz03 = (C0623Fz0) obj2;
                if (c0623Fz03.c && TX2.b(c0623Fz03.d.a, str)) {
                    break;
                }
            }
            C0623Fz0 c0623Fz04 = (C0623Fz0) obj2;
            to.b0(1752953309);
            if (c0623Fz04 == null) {
                c0204By1 = k;
                interfaceC1693Qh = interfaceC1693Qh2;
                r14 = 0;
                c9113zb1 = c9113zb12;
                obj3 = obj4;
                str3 = str6;
                f = 1.0f;
                z3 = true;
            } else {
                InterfaceC0216Cb1 n3 = androidx.compose.foundation.layout.a.n(d.d(c9113zb12, 1.0f), f2, 6);
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                int i9 = to.P;
                InterfaceC3431ct1 n4 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, n3);
                KO.f.getClass();
                C0995Jo0 c0995Jo03 = JO.b;
                if (!(interfaceC1693Qh2 instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo03);
                } else {
                    to.o0();
                }
                C6060nO c6060nO3 = JO.f;
                YQ2.c(to, c6060nO3, b2);
                C6060nO c6060nO4 = JO.e;
                YQ2.c(to, c6060nO4, n4);
                C6060nO c6060nO5 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                    AbstractC4244g8.n(i9, to, i9, c6060nO5);
                }
                C6060nO c6060nO6 = JO.d;
                YQ2.c(to, c6060nO6, h3);
                String h4 = p13.h(R.string.toolsui_play_inv_to, new Object[]{str6, YS2.f(c0623Fz04.e, to)}, to);
                EnumC0831Hz0 enumC0831Hz0 = c0623Fz04.f;
                String j2 = AbstractC3830eU.j(h4, " · ", YS2.g(enumC0831Hz0, true, c0623Fz04.j, to));
                obj3 = obj4;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC5333kT2.h(j2, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), to, 0, 0);
                to.r(true);
                to.b0(1752966939);
                if (enumC0831Hz0 == EnumC0831Hz0.T) {
                    InterfaceC0216Cb1 o2 = androidx.compose.foundation.layout.a.o(d.d(c9113zb12, 1.0f), f2, 0.0f, 2);
                    I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                    int i10 = to.P;
                    InterfaceC3431ct1 n5 = to.n();
                    InterfaceC0216Cb1 h5 = CP0.h(to, o2);
                    if (!(interfaceC1693Qh2 instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo03);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO3, e2);
                    YQ2.c(to, c6060nO4, n5);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                        AbstractC4244g8.n(i10, to, i10, c6060nO5);
                    }
                    YQ2.c(to, c6060nO6, h5);
                    float f3 = 16;
                    float f4 = 10;
                    f = 1.0f;
                    c9113zb1 = c9113zb12;
                    z3 = true;
                    c0204By1 = k;
                    interfaceC1693Qh = interfaceC1693Qh2;
                    z2 = false;
                    str3 = str6;
                    AbstractC8582xT2.f(p13.g(R.string.toolsui_play_open_room, to), interfaceC0439Ef02, AbstractC2018Tk0.l, null, false, false, new C9169zp1(f3, f4, f3, f4), to, ((i5 >> 3) & 112) | 1573248, 56);
                    to.r(true);
                } else {
                    interfaceC1693Qh = interfaceC1693Qh2;
                    c9113zb1 = c9113zb12;
                    c0204By1 = k;
                    str3 = str6;
                    z2 = false;
                    f = 1.0f;
                    z3 = true;
                }
                to.r(z2);
                r14 = z2;
            }
            to.r(r14);
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            InterfaceC0216Cb1 d4 = d.d(new LayoutWeightElement(BU2.h(f, Float.MAX_VALUE), z3), f);
            float f5 = 8;
            C9169zp1 c9169zp1 = new C9169zp1(f2, f2, f2, f5);
            C7562tO2 c7562tO22 = AbstractC3385ci.a;
            TY2.a(d4, a, c9169zp1, false, new C2525Yh(f5, r14, new C3135bi(C7363sb1.Z, r14)), null, null, false, new MR0(20, list2), to, 24576, 232);
            InterfaceC0216Cb1 o3 = androidx.compose.foundation.layout.a.o(c9113zb1, f2, 0.0f, 2);
            C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 0);
            int i11 = to.P;
            InterfaceC3431ct1 n6 = to.n();
            InterfaceC0216Cb1 h6 = CP0.h(to, o3);
            KO.f.getClass();
            C0995Jo0 c0995Jo04 = JO.b;
            if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo04);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, a3);
            YQ2.c(to, JO.e, n6);
            C6060nO c6060nO7 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                AbstractC4244g8.n(i11, to, i11, c6060nO7);
            }
            YQ2.c(to, JO.d, h6);
            AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) interfaceC1367Nd15.getValue();
            to.b0(-385712384);
            if (abstractC4701hx1 != null) {
                AbstractC8082vT2.d(YS2.l(abstractC4701hx1, to), null, true, to, 384, 2);
            }
            to.r(false);
            List list4 = LC.a;
            String str7 = (String) interfaceC1367Nd13.getValue();
            if (AbstractC2396Xa2.p(str7)) {
                str7 = "x";
            }
            int b3 = ((C0308Cy1) d2.getValue()).c(str) ? 6 : !(b != null) ? 5 : LC.b(str7);
            to.b0(-385707460);
            if (b3 == 5) {
                AbstractC8082vT2.d(p13.g(R.string.toolsui_play_err_not_friends, to), null, false, to, 0, 6);
            }
            if (((String) AT0.c(to, false, -385703745, interfaceC1367Nd13)).length() > 500) {
                AbstractC8082vT2.d(p13.g(R.string.toolsui_play_chat_too_long, to), null, true, to, 384, 2);
            }
            to.r(false);
            to.r(true);
            boolean z8 = (b == null || ((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) ? false : true;
            to.b0(1753015699);
            if (((Boolean) interfaceC1367Nd19.getValue()).booleanValue() && z8) {
                IS0 is0 = new IS0(interfaceC1367Nd19, interfaceC7329sT, interfaceC1367Nd14, c0204By1, str, interfaceC1367Nd13, interfaceC1367Nd15);
                z4 = false;
                d(is0, false, to, 0, 2);
            } else {
                z4 = false;
            }
            to.r(z4);
            to.b0(1753019946);
            if (z8) {
                to.b0(67149597);
                List m = TK.m(p13.g(R.string.toolsui_gz_quick_gg, to), p13.g(R.string.toolsui_gz_quick_wp, to), p13.g(R.string.toolsui_gz_quick_hurry, to), p13.g(R.string.toolsui_gz_quick_rematch, to), p13.g(R.string.toolsui_gz_quick_oops, to));
                to.r(false);
                AbstractC5333kT2.g(m, new C5926mr(interfaceC7329sT, interfaceC1367Nd14, c0204By1, str, interfaceC1367Nd13, interfaceC1367Nd15, 5), null, to, 8);
            }
            to.r(false);
            String str8 = (String) interfaceC1367Nd13.getValue();
            to.b0(1753025052);
            Object Q5 = to.Q();
            Object obj5 = obj3;
            if (Q5 == obj5) {
                Q5 = new TR0(interfaceC1367Nd13, 16);
                to.l0(Q5);
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q5;
            to.r(false);
            String g = p13.g(R.string.toolsui_play_chat_hint, to);
            C6468p1 c6468p1 = new C6468p1(interfaceC1367Nd13, interfaceC7329sT, interfaceC1367Nd14, c0204By1, str, interfaceC1367Nd15);
            boolean z9 = (((Boolean) interfaceC1367Nd14.getValue()).booleanValue() || b == null || !(AbstractC2396Xa2.p((String) interfaceC1367Nd13.getValue()) ^ true)) ? false : true;
            to.b0(1753033806);
            if (b != null) {
                to.b0(1753034446);
                Object Q6 = to.Q();
                if (Q6 == obj5) {
                    Q6 = new A71(interfaceC1367Nd19, 10);
                    to.l0(Q6);
                }
                z5 = false;
                to.r(false);
                interfaceC0439Ef04 = (InterfaceC0439Ef0) Q6;
            } else {
                z5 = false;
                interfaceC0439Ef04 = null;
            }
            to.r(z5);
            AbstractC5333kT2.d(str8, interfaceC0543Ff0, g, c6468p1, null, z9, interfaceC0439Ef04, b != null, to, 48, 16);
            to.r(true);
            to.b0(-1735579883);
            if (((Boolean) interfaceC1367Nd18.getValue()).booleanValue()) {
                String h7 = p13.h(R.string.toolsui_play_pick_game, new Object[]{str3}, to);
                to.b0(-1735576630);
                Object Q7 = to.Q();
                if (Q7 == obj5) {
                    interfaceC1367Nd12 = interfaceC1367Nd18;
                    Q7 = new A71(interfaceC1367Nd12, 13);
                    to.l0(Q7);
                } else {
                    interfaceC1367Nd12 = interfaceC1367Nd18;
                }
                to.r(false);
                AbstractC8082vT2.b(h7, (InterfaceC0439Ef0) Q7, p13.g(R.string.toolsui_play_cancel, to), AbstractC1416Np2.o(32508346, to, new C2089Uc(interfaceC7329sT, interfaceC1367Nd12, c0204By1, str, b, interfaceC1367Nd15, 8)), null, null, false, to, 3120, 112);
            }
            to.r(false);
            if (((Number) interfaceC1367Nd16.getValue()).intValue() == 1) {
                to.b0(2032594352);
                String h8 = p13.h(R.string.toolsui_play_report_q, new Object[]{str3}, to);
                to.b0(-1735544567);
                Object Q8 = to.Q();
                if (Q8 == obj5) {
                    interfaceC1367Nd1 = interfaceC1367Nd16;
                    Q8 = new A71(interfaceC1367Nd1, 14);
                    to.l0(Q8);
                } else {
                    interfaceC1367Nd1 = interfaceC1367Nd16;
                }
                to.r(false);
                AbstractC8082vT2.b(h8, (InterfaceC0439Ef0) Q8, p13.g(R.string.toolsui_play_cancel, to), HN.b, p13.g(R.string.toolsui_play_report, to), new C1461Ob((Object) interfaceC7329sT, (Object) c0204By1, str, (Object) interfaceC1367Nd17, interfaceC1367Nd1, 18), false, to, 3120, 64);
                to.r(false);
            } else if (((Number) interfaceC1367Nd16.getValue()).intValue() == 2) {
                to.b0(2033228457);
                AbstractC4701hx1 abstractC4701hx12 = (AbstractC4701hx1) interfaceC1367Nd17.getValue();
                boolean z10 = abstractC4701hx12 instanceof C4199fx1;
                boolean z11 = z10 && !((C0308Cy1) d2.getValue()).c(str);
                if (z10) {
                    str4 = AT0.f(to, -1735522616, R.string.toolsui_play_report_done, to, false);
                } else {
                    to.b0(-1735519584);
                    if (abstractC4701hx12 == null) {
                        abstractC4701hx12 = C3948ex1.a;
                    }
                    String l = YS2.l(abstractC4701hx12, to);
                    str4 = l == null ? "" : l;
                    to.r(false);
                }
                to.b0(-1735518455);
                Object Q9 = to.Q();
                if (Q9 == obj5) {
                    Q9 = new A71(interfaceC1367Nd16, 9);
                    to.l0(Q9);
                }
                InterfaceC0439Ef0 interfaceC0439Ef06 = (InterfaceC0439Ef0) Q9;
                to.r(false);
                String g2 = p13.g(R.string.toolsui_play_close, to);
                to.b0(-1735514786);
                if (z11) {
                    c5802mM = AbstractC1416Np2.o(1647586271, to, new C4909in(str3, 19));
                    z6 = false;
                } else {
                    z6 = false;
                    c5802mM = null;
                }
                to.r(z6);
                to.b0(-1735509604);
                String g3 = z11 ? p13.g(R.string.toolsui_play_block, to) : null;
                to.r(z6);
                AbstractC8082vT2.b(str4, interfaceC0439Ef06, g2, c5802mM, g3, z11 ? new C0023Af0(interfaceC7329sT, interfaceC1367Nd16, c0204By1, str, b, interfaceC1367Nd15) : null, false, to, 48, 64);
                to.r(false);
            } else {
                to.b0(2034091435);
                to.r(false);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0((Object) str, interfaceC0439Ef0, (InterfaceC0751Hf0) interfaceC0439Ef02, i, 11);
        }
    }

    public static final void c(long j, TO to, int i) {
        int i2;
        to.d0(-810854215);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C2945ax0 a = BX2.a(BX2.e(0, to, "bars"), 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(700, 0, null, 6), 1, 4), "barPhase", to, 29112, 0);
            InterfaceC0216Cb1 m = d.m(C9113zb1.b, 16, 20);
            to.b0(-1497884213);
            boolean g = to.g(a) | ((i2 & 14) == 4);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new C5364kb1(j, a, 2);
                to.l0(Q);
            }
            to.r(false);
            FY2.a(m, (InterfaceC0543Ff0) Q, to, 6);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new KC(j, i, 9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(InterfaceC0543Ff0 interfaceC0543Ff0, boolean z, TO to, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        boolean g;
        Object Q;
        boolean z4;
        C5276kF1 v;
        to.d0(-2046194565);
        if ((i & 14) == 0) {
            i3 = i | (to.i(interfaceC0543Ff0) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            z2 = z;
            i3 |= to.h(z2) ? 32 : 16;
            if ((i3 & 91) == 18 || !to.F()) {
                z3 = i4 == 0 ? true : z2;
                String g2 = p13.g(R.string.toolsui_gz_reaction, to);
                float f = 6;
                InterfaceC0216Cb1 q = androidx.compose.foundation.layout.a.q(d.d(C9113zb1.b, 1.0f), 0.0f, 0.0f, 0.0f, f, 7);
                C9169zp1 b = androidx.compose.foundation.layout.a.b(12, 0.0f, 2);
                C2525Yh g3 = AbstractC3385ci.g(f);
                to.b0(1726180788);
                g = ((i3 & 112) != 32) | to.g(g2) | ((i3 & 14) == 4);
                Q = to.Q();
                if (!g || Q == OO.a) {
                    Q = new C0234Cg(z3, g2, interfaceC0543Ff0, 3);
                    to.l0(Q);
                }
                to.r(false);
                TY2.b(q, null, b, false, g3, null, null, false, (InterfaceC0543Ff0) Q, to, 24966, 234);
                z4 = z3;
            } else {
                to.V();
                z4 = z2;
            }
            v = to.v();
            if (v == null) {
                v.d = new C8159vn(interfaceC0543Ff0, z4, i, i2, 1);
                return;
            }
            return;
        }
        z2 = z;
        if ((i3 & 91) == 18) {
        }
        if (i4 == 0) {
        }
        String g22 = p13.g(R.string.toolsui_gz_reaction, to);
        float f2 = 6;
        InterfaceC0216Cb1 q2 = androidx.compose.foundation.layout.a.q(d.d(C9113zb1.b, 1.0f), 0.0f, 0.0f, 0.0f, f2, 7);
        C9169zp1 b2 = androidx.compose.foundation.layout.a.b(12, 0.0f, 2);
        C2525Yh g32 = AbstractC3385ci.g(f2);
        to.b0(1726180788);
        g = ((i3 & 112) != 32) | to.g(g22) | ((i3 & 14) == 4);
        Q = to.Q();
        if (!g) {
        }
        Q = new C0234Cg(z3, g22, interfaceC0543Ff0, 3);
        to.l0(Q);
        to.r(false);
        TY2.b(q2, null, b2, false, g32, null, null, false, (InterfaceC0543Ff0) Q, to, 24966, 234);
        z4 = z3;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void e(String str, String str2, String str3, String str4, boolean z, C2089Uc c2089Uc, TO to, int i) {
        String str5;
        int i2;
        String str6;
        String str7;
        String str8;
        String g;
        int i3 = 1;
        to.d0(-617226881);
        if ((i & 14) == 0) {
            str5 = str;
            i2 = (to.g(str5) ? 4 : 2) | i;
        } else {
            str5 = str;
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(str4) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= to.h(z) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.i(c2089Uc) ? 131072 : 65536;
        }
        if ((374491 & i2) == 74898 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-31991680);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = new C6207ny2(context);
                to.l0(Q);
            }
            C6207ny2 c6207ny2 = (C6207ny2) Q;
            to.r(false);
            Object[] objArr = new Object[0];
            to.b0(-31988418);
            boolean z2 = (i2 & 57344) == 16384;
            Object Q2 = to.Q();
            if (z2 || Q2 == c0767Hj0) {
                Q2 = new C4981j41(z, i3);
                to.l0(Q2);
            }
            to.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(objArr, null, (InterfaceC0439Ef0) Q2, to, 8, 6);
            to.b0(-31986743);
            Object Q3 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q3 == c0767Hj0) {
                Q3 = AbstractC6217o03.g(EnumC0392Dt1.Q, c7562tO2);
                to.l0(Q3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q3;
            Object k = AbstractC2628Zg2.k(-31984728, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-31975635, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(M30.N, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k2;
            to.r(false);
            AbstractC6793qJ2.e(to, new C5206jy2(interfaceC1367Nd12, c6207ny2, interfaceC1367Nd14, null), (EnumC0392Dt1) interfaceC1367Nd12.getValue());
            AbstractC6793qJ2.b(C0589Fq2.a, new C0121Bd2(c6207ny2, 6), to);
            List list = AbstractC2688Zv2.a;
            EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) interfaceC1367Nd12.getValue();
            int ordinal = ((EnumC0392Dt1) interfaceC1367Nd12.getValue()).ordinal();
            if (ordinal == 0) {
                str6 = str5;
            } else if (ordinal == 1) {
                str6 = str2;
            } else if (ordinal == 2) {
                str6 = str3;
            } else {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                str6 = str4;
            }
            C3702dy2 a = AbstractC2688Zv2.a(str6);
            str7 = "Kore";
            if (a == null) {
                int ordinal2 = enumC0392Dt1.ordinal();
                if (ordinal2 != 1) {
                    str7 = ordinal2 != 2 ? ordinal2 != 3 ? "Aoede" : "Charon" : "Algenib";
                }
            } else {
                if (a.c == AbstractC0600Ft1.b(enumC0392Dt1)) {
                    str8 = a.a;
                } else {
                    int ordinal3 = enumC0392Dt1.ordinal();
                    str8 = ordinal3 != 1 ? ordinal3 != 2 ? ordinal3 != 3 ? "Aoede" : "Charon" : "Algenib" : "Kore";
                }
                str7 = str8;
            }
            C0912It1 h = HR2.h((EnumC0392Dt1) interfaceC1367Nd12.getValue());
            C1854Rv0 d = NU2.d();
            String g2 = p13.g(R.string.settings_core_voicepick_title, to);
            to.b0(-31946478);
            if (!z || ((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                g = p13.g(R.string.settings_core_voicepick_sub, to);
            } else {
                List list2 = AbstractC0600Ft1.a;
                g = AbstractC5894mj.k(AbstractC0600Ft1.a((EnumC0392Dt1) interfaceC1367Nd12.getValue()).b, ": ", str7, new StringBuilder());
            }
            to.r(false);
            C5241k62 c5241k62 = z ? new C5241k62(c6207ny2, interfaceC1367Nd1, interfaceC1367Nd13, 12, false) : null;
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            long j = h.a;
            AbstractC5106jZ2.k(d, g2, null, g, j, c5241k62, booleanValue, "voice_engine.voice", AbstractC1416Np2.o(537298656, to, new C5707ly2(str7, j, c2089Uc, interfaceC1367Nd12, c6207ny2, interfaceC1367Nd13, interfaceC1367Nd14)), to, 113246208, 4);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2920ar(str, str2, str3, str4, z, c2089Uc, i);
        }
    }

    public static final void f(EnumC0392Dt1 enumC0392Dt1, C3721e22 c3721e22, TO to, int i) {
        int i2;
        long j;
        TO to2 = to;
        to2.d0(-238485050);
        int i3 = 2;
        if ((i & 14) == 0) {
            i2 = (to2.g(enumC0392Dt1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to2.i(c3721e22) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && to.F()) {
            to.V();
        } else {
            float f = 1.0f;
            InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
            float f2 = 14;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 f3 = LZ2.f(d, AbstractC6304oM1.b(C1589Ph.b().O * f2));
            c1589Ph.a();
            long j2 = C1589Ph.c().f;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 b = a.b(f3, j2, c2366Wt0);
            float f4 = X51.a;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(b, f4);
            int i5 = 6;
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f4), C7363sb1.X, to2, 6);
            int i6 = to2.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to2, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to2.a instanceof InterfaceC1693Qh;
            InterfaceC5223k20 interfaceC5223k20 = null;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to2, JO.f, b2);
            YQ2.c(to2, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to2, i6, c6060nO);
            }
            YQ2.c(to2, JO.d, h);
            to2.b0(1604359390);
            C2980b50 c2980b50 = EnumC0392Dt1.V;
            C2957b0 j3 = AbstractC3637di0.j(c2980b50, c2980b50);
            while (j3.hasNext()) {
                EnumC0392Dt1 enumC0392Dt12 = (EnumC0392Dt1) j3.next();
                boolean z2 = enumC0392Dt12 == enumC0392Dt1;
                long j4 = HR2.h(enumC0392Dt12).a;
                boolean z3 = z;
                int i7 = i5;
                J92 a = AbstractC4605hZ1.a(z2 ? ZK.b(0.18f, j4) : ZK.g, AbstractC4833iT2.q(200, 0, interfaceC5223k20, i5), "tabBg", to, 432, 8);
                if (f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(f, Float.MAX_VALUE), true);
                C1589Ph c1589Ph2 = C1589Ph.a;
                c1589Ph2.a();
                InterfaceC0216Cb1 b3 = a.b(LZ2.f(layoutWeightElement, AbstractC6304oM1.b((C1589Ph.b().O * f2) - i3)), ((ZK) a.getValue()).a, c2366Wt0);
                to2.b0(1604375799);
                Object Q = to.Q();
                C0767Hj0 c0767Hj0 = OO.a;
                if (Q == c0767Hj0) {
                    Q = AbstractC6454oy.b(to);
                }
                C7121rd1 c7121rd1 = (C7121rd1) Q;
                to2.r(false);
                to2.b0(1604379135);
                boolean g = to2.g(enumC0392Dt12) | ((i4 & 112) == 32);
                Object Q2 = to.Q();
                if (g || Q2 == c0767Hj0) {
                    Q2 = new VZ1(18, c3721e22, enumC0392Dt12);
                    to2.l0(Q2);
                }
                to2.r(false);
                InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(a.d(b3, c7121rd1, null, false, null, null, (InterfaceC0439Ef0) Q2, 28), 0.0f, X51.c, 1);
                I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                int i8 = to2.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to2, o);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                if (!z3) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to2.O) {
                    to2.m(c0995Jo02);
                } else {
                    to.o0();
                }
                YQ2.c(to2, JO.f, e);
                YQ2.c(to2, JO.e, n2);
                C6060nO c6060nO2 = JO.g;
                if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to2, i8, c6060nO2);
                }
                YQ2.c(to2, JO.d, h2);
                C7935ut1 a2 = AbstractC0600Ft1.a(enumC0392Dt12);
                C6655pl2 x = C1779Rc1.x();
                if (z2) {
                    j = j4;
                } else {
                    c1589Ph2.a();
                    j = C1589Ph.c().q;
                }
                AbstractC2020Tk2.b(a2.b, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to, 0, 0, 65530);
                to.r(true);
                to2 = to;
                c2366Wt0 = c2366Wt0;
                z = z3;
                i5 = i7;
                f2 = f2;
                f = f;
                i3 = i3;
                interfaceC5223k20 = null;
            }
            TO to3 = to2;
            to3.r(false);
            to3.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C9164zo0(enumC0392Dt1, c3721e22, i, 1);
        }
    }

    public static final void g(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, C0204By1 c0204By1, String str, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, String str2, boolean z) {
        if (AbstractC2396Xa2.p(str2)) {
            return;
        }
        interfaceC1367Nd1.setValue(Boolean.TRUE);
        KX2.d(interfaceC7329sT, null, 0, new C2067Tw1(c0204By1, str, str2, z, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13, null), 3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ac, code lost:
    
        if (defpackage.TX2.b(r56.Q(), java.lang.Integer.valueOf(r8)) == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(C3702dy2 c3702dy2, boolean z, boolean z2, long j, boolean z3, C6614pb1 c6614pb1, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        long j2;
        C9113zb1 c9113zb1;
        Integer num;
        long j3;
        int i3;
        C9113zb1 c9113zb12;
        float f;
        float f2;
        int i4;
        C9113zb1 c9113zb13;
        boolean z4;
        boolean z5;
        to.d0(-1094587530);
        if ((i & 14) == 0) {
            i2 = (to.g(c3702dy2) ? 4 : 2) | i;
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
            i2 |= to.f(j) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.h(z3) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.i(c6614pb1) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 1048576 : 524288;
        }
        int i5 = i2;
        if ((2995931 & i5) == 599186 && to.F()) {
            to.V();
        } else {
            if (z) {
                j2 = j;
            } else {
                C1589Ph.a.a();
                j2 = C1589Ph.c().j;
            }
            J92 a = AbstractC4605hZ1.a(j2, AbstractC4833iT2.q(200, 0, null, 6), "rowBorder", to, 432, 8);
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb14 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb14, 1.0f);
            float f3 = 14;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 f4 = LZ2.f(d, AbstractC6304oM1.b(C1589Ph.b().O * f3));
            float f5 = z ? (float) 1.5d : 1;
            long j4 = ((ZK) a.getValue()).a;
            c1589Ph.a();
            InterfaceC0216Cb1 c = BX2.c(f5, j4, f4, AbstractC6304oM1.b(C1589Ph.b().O * f3));
            long b = z ? ZK.b(0.07f, j) : ZK.g;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 b2 = a.b(c, b, c2366Wt0);
            to.b0(-102210296);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6454oy.b(to);
            }
            to.r(false);
            InterfaceC0216Cb1 d2 = a.d(b2, (C7121rd1) Q, null, false, null, null, interfaceC0439Ef0, 28);
            float f6 = X51.c;
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(d2, f6, f6);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z6 = to.a instanceof InterfaceC1693Qh;
            if (!z6) {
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
            if (to.O) {
                c9113zb1 = c9113zb14;
            } else {
                c9113zb1 = c9113zb14;
            }
            AbstractC4244g8.n(i6, to, i6, c6060nO3);
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i7 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
            if (!z6) {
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            to.b0(8491071);
            String str = c3702dy2.b;
            switch (str.hashCode()) {
                case -2018566247:
                    if (str.equals("Lively")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_lively);
                        break;
                    }
                    num = null;
                    break;
                case -1997369304:
                    if (str.equals("Mature")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_mature);
                        break;
                    }
                    num = null;
                    break;
                case -1814666802:
                    if (str.equals("Smooth")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_smooth);
                        break;
                    }
                    num = null;
                    break;
                case -1755035407:
                    if (str.equals("Upbeat")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_upbeat);
                        break;
                    }
                    num = null;
                    break;
                case -1358410549:
                    if (str.equals("Friendly")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_friendly);
                        break;
                    }
                    num = null;
                    break;
                case -691735819:
                    if (str.equals("Excitable")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_excitable);
                        break;
                    }
                    num = null;
                    break;
                case -658498084:
                    if (str.equals("Informative")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_informative);
                        break;
                    }
                    num = null;
                    break;
                case -615070230:
                    if (str.equals("Youthful")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_youthful);
                        break;
                    }
                    num = null;
                    break;
                case 2172218:
                    if (str.equals("Even")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_even);
                        break;
                    }
                    num = null;
                    break;
                case 2189918:
                    if (str.equals("Firm")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_firm);
                        break;
                    }
                    num = null;
                    break;
                case 2582602:
                    if (str.equals("Soft")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_soft);
                        break;
                    }
                    num = null;
                    break;
                case 2688677:
                    if (str.equals("Warm")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_warm);
                        break;
                    }
                    num = null;
                    break;
                case 56380559:
                    if (str.equals("Easy-going")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_easy_going);
                        break;
                    }
                    num = null;
                    break;
                case 65193517:
                    if (str.equals("Clear")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_clear);
                        break;
                    }
                    num = null;
                    break;
                case 170806004:
                    if (str.equals("Gravelly")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_gravelly);
                        break;
                    }
                    num = null;
                    break;
                case 875151032:
                    if (str.equals("Knowledgeable")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_knowledgeable);
                        break;
                    }
                    num = null;
                    break;
                case 987507365:
                    if (str.equals("Forward")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_forward);
                        break;
                    }
                    num = null;
                    break;
                case 1805704185:
                    if (str.equals("Breathy")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_breathy);
                        break;
                    }
                    num = null;
                    break;
                case 1997915215:
                    if (str.equals("Breezy")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_breezy);
                        break;
                    }
                    num = null;
                    break;
                case 1998035738:
                    if (str.equals("Bright")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_bright);
                        break;
                    }
                    num = null;
                    break;
                case 2011276171:
                    if (str.equals("Casual")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_casual);
                        break;
                    }
                    num = null;
                    break;
                case 2129337277:
                    if (str.equals("Gentle")) {
                        num = Integer.valueOf(R.string.settings_core_voicepick_char_gentle);
                        break;
                    }
                    num = null;
                    break;
                default:
                    num = null;
                    break;
            }
            String g = num == null ? null : p13.g(num.intValue(), to);
            String str2 = g == null ? str : g;
            to.r(false);
            C6655pl2 z7 = C1779Rc1.z();
            if (z) {
                c1589Ph.a();
                j3 = C1589Ph.c().p;
            } else {
                c1589Ph.a();
                j3 = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(str2, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z7, to, 0, 0, 65530);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(c3702dy2.a, null, C1589Ph.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            to.r(true);
            to.b0(-1383983031);
            if (z2) {
                i3 = i5;
                c(j, to, (i3 >> 9) & 14);
                c9113zb12 = c9113zb1;
                f = f6;
                AbstractC8216w03.a(to, d.p(c9113zb12, f));
            } else {
                i3 = i5;
                c9113zb12 = c9113zb1;
                f = f6;
            }
            to.r(false);
            float f7 = f;
            to.b0(-1383978517);
            if (z3) {
                int i8 = i3;
                InterfaceC0216Cb1 b4 = a.b(LZ2.f(d.l(c9113zb12, 38), AbstractC6304oM1.a), ZK.b(z2 ? 0.28f : 0.14f, j), c2366Wt0);
                to.b0(-1383970073);
                Object Q2 = to.Q();
                if (Q2 == c0767Hj0) {
                    Q2 = AbstractC6454oy.b(to);
                }
                to.r(false);
                c9113zb13 = c9113zb12;
                InterfaceC0216Cb1 d3 = a.d(b4, (C7121rd1) Q2, null, false, null, null, c6614pb1, 28);
                I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                int i9 = to.P;
                InterfaceC3431ct1 n4 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, d3);
                if (!z6) {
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
                YQ2.c(to, c6060nO2, n4);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                    AbstractC4244g8.n(i9, to, i9, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h3);
                i4 = i8;
                z5 = true;
                f2 = f7;
                z4 = false;
                AbstractC0699Gs0.a(z2 ? M03.s0() : M03.g0(), p13.g(z2 ? R.string.settings_core_voicepick_stop : R.string.settings_core_voicepick_play, to), d.l(c9113zb13, 19), j, to, (i4 & 7168) | 384, 0);
                to.r(true);
            } else {
                f2 = f7;
                i4 = i3;
                c9113zb13 = c9113zb12;
                z4 = false;
                z5 = true;
            }
            to.r(z4);
            to.b0(-1383948770);
            if (z) {
                AbstractC8216w03.a(to, d.p(c9113zb13, f2));
                AbstractC0699Gs0.a(M03.x0(), p13.g(R.string.settings_core_selected, to), d.l(c9113zb13, 20), j, to, (i4 & 7168) | 384, 0);
            }
            to.r(z4);
            to.r(z5);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5957my2(c3702dy2, z, z2, j, z3, c6614pb1, interfaceC0439Ef0, i);
        }
    }

    public static final Bitmap i(C4109fb c4109fb) {
        if (c4109fb instanceof C4109fb) {
            return c4109fb.a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final Bitmap.Config j(int i) {
        return C2674Zs0.a(i, 0) ? Bitmap.Config.ARGB_8888 : C2674Zs0.a(i, 1) ? Bitmap.Config.ALPHA_8 : C2674Zs0.a(i, 2) ? Bitmap.Config.RGB_565 : C2674Zs0.a(i, 3) ? Bitmap.Config.RGBA_F16 : C2674Zs0.a(i, 4) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }
}
