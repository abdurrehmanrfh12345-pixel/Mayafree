package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class VS2 {
    public static C1854Rv0 a;

    public static final void a(C1633Ps c1633Ps, long j, TO to, int i) {
        int i2;
        to.d0(271037685);
        if ((i & 14) == 0) {
            i2 = (to.g(c1633Ps) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            long j2 = j - c1633Ps.d;
            float k = j2 >= 3600 ? BU2.k(((float) (4500 - j2)) / ((float) 900), 0.0f, 1.0f) : 1.0f;
            C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.P0);
            InterfaceC0216Cb1 interfaceC0216Cb1 = C9113zb1.b;
            InterfaceC0216Cb1 f = LZ2.f(d.q(AbstractC6829qS2.a(a.o(interfaceC0216Cb1, 0.0f, 2, 1), k), 220), b);
            boolean z = c1633Ps.c;
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(f, z ? C0651Gg0.q : C0651Gg0.c, PO2.a);
            if (!z) {
                interfaceC0216Cb1 = BX2.c(1, C0651Gg0.h, interfaceC0216Cb1, b);
            }
            InterfaceC0216Cb1 n = a.n(b2.k(interfaceC0216Cb1), 10, 6);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i3 = to.P;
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.b(c1633Ps.b, null, z ? C0651Gg0.s : C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, LC.a.contains(c1633Ps.b) ? C6655pl2.a(AbstractC0547Fg0.W, 0L, UO2.e(26), null, null, null, null, 0L, null, 0, 0L, null, null, 16777213) : AbstractC0547Fg0.C, to, 0, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7152rl0(c1633Ps, j, i);
        }
    }

    public static final void b(C3299cM1 c3299cM1, C0204By1 c0204By1, String str, String str2, String str3, boolean z, boolean z2, List list, Map map, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        to.d0(179339674);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(1136451239);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g("", c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(1136452874, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(1136454556, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(1136460490, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC5717m03.i(-1);
            to.l0(k3);
        }
        to.r(false);
        AbstractC6793qJ2.e(to, new C4207fz1(null, (C2663Zp1) k3, str, str2, list), Integer.valueOf(list.size()));
        AbstractC6114nb1.a(interfaceC0439Ef0, null, AbstractC6114nb1.f(6, 2, to, true), 0.0f, null, C0651Gg0.b, 0L, 0.0f, 0L, IN.c, null, null, AbstractC1416Np2.o(-711463715, to, new C6210nz1(c3299cM1, z2, z, (AS) interfaceC7329sT, c0204By1, interfaceC1367Nd13, map, list, str, str2, str3, interfaceC1367Nd1, interfaceC1367Nd12)), to, ((i >> 27) & 14) | 805306368, 384, 3546);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7520tE0(c3299cM1, c0204By1, str, str2, str3, z, z2, list, map, interfaceC0439Ef0, i);
        }
    }

    public static final void c(InterfaceC9141zi1 interfaceC9141zi1, P8 p8, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(476043083);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? to.g(interfaceC9141zi1) : to.i(interfaceC9141zi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(p8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            boolean z = false;
            boolean z2 = (i2 & 112) == 32;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && to.g(interfaceC9141zi1))) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object Q = to.Q();
            if (z3 || Q == OO.a) {
                Q = new C2334Wl0(p8, interfaceC9141zi1);
                to.l0(Q);
            }
            AbstractC2293Wb.a((C2334Wl0) Q, null, new C3005bB1(false, true, true, 1, true, false), c5802mM, to, ((i2 << 3) & 7168) | 384, 2);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) interfaceC9141zi1, (Object) p8, (Object) c5802mM, i, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(PE pe, TO to, int i) {
        int i2;
        List list;
        C2553Yo c2553Yo;
        C9113zb1 c9113zb1;
        boolean z;
        String str;
        Object obj;
        QL1 ql1;
        Throwable th;
        C9113zb1 c9113zb12;
        TO to2 = to;
        to2.d0(-1864147243);
        to2.b0(-2132605542);
        List list2 = pe.j;
        if (list2.isEmpty()) {
            AbstractC5833mT2.h(p13.g(R.string.toolsui_proom_moves_empty, to2), null, false, false, null, null, to, 0, 62);
            to2.r(false);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C8959yz1(pe, i, 0);
                return;
            }
            return;
        }
        to2.r(false);
        int i3 = 1;
        C3816eQ1 d = FY2.d(0, to2, 0, 1);
        Integer valueOf = Integer.valueOf(list2.size());
        to2.b0(-2132599691);
        boolean g = to2.g(d);
        Object Q = to.Q();
        Object obj2 = OO.a;
        if (g || Q == obj2) {
            Q = new C9209zz1(d, null);
            to2.l0(Q);
        }
        to2.r(false);
        AbstractC6793qJ2.e(to2, (InterfaceC0959Jf0) Q, valueOf);
        String g2 = p13.g(R.string.toolsui_proom_by_maya, to2);
        C9113zb1 c9113zb13 = C9113zb1.b;
        InterfaceC0216Cb1 b = FY2.b(d.d(c9113zb13, 1.0f), d);
        C2553Yo c2553Yo2 = C7363sb1.Y;
        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo2, to2, 48);
        int i4 = to2.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to2, b);
        KO.f.getClass();
        InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
        boolean z2 = to2.a instanceof InterfaceC1693Qh;
        if (!z2) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to2.O) {
            to2.m(interfaceC0439Ef0);
        } else {
            to.o0();
        }
        YQ2.c(to2, JO.f, b2);
        YQ2.c(to2, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
            AbstractC4244g8.n(i4, to2, i4, c6060nO);
        }
        YQ2.c(to2, JO.d, h);
        to2.b0(1790312484);
        int i5 = 0;
        for (Object obj3 : list2) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                TK.s();
                throw null;
            }
            QL1 ql12 = (QL1) obj3;
            to2.b0(1790312800);
            if (ql12.a.e == 0) {
                c2553Yo = c2553Yo2;
                c9113zb1 = c9113zb13;
                z = z2;
                str = g2;
                th = null;
                obj = obj2;
                ql1 = ql12;
                i2 = i5;
                list = list2;
                AbstractC2020Tk2.b(AbstractC8195vw.f((i5 / 2) + i3, "."), a.q(c9113zb13, 6, 0.0f, 2, 0.0f, 10), C0651Gg0.k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to, 48, 1572864, 65528);
            } else {
                i2 = i5;
                list = list2;
                c2553Yo = c2553Yo2;
                c9113zb1 = c9113zb13;
                z = z2;
                str = g2;
                obj = obj2;
                ql1 = ql12;
                th = null;
            }
            to.r(false);
            boolean z3 = i2 == list.size() - 1;
            C9113zb1 c9113zb14 = c9113zb1;
            InterfaceC0216Cb1 n2 = a.n(androidx.compose.foundation.a.b(LZ2.f(c9113zb14, AbstractC6304oM1.b(AbstractC0443Eg0.p)), z3 ? C0651Gg0.c : ZK.g, PO2.a), 6, 3);
            to.b0(150569385);
            QL1 ql13 = ql1;
            String str2 = str;
            boolean g3 = to.g(ql13) | to.g(str2);
            Object Q2 = to.Q();
            Object obj4 = obj;
            if (g3 || Q2 == obj4) {
                Q2 = new C6916qo1(5, ql13, str2);
                to.l0(Q2);
            }
            to.r(false);
            InterfaceC0216Cb1 b3 = AbstractC6832qT1.b(n2, false, (InterfaceC0543Ff0) Q2);
            C2553Yo c2553Yo3 = c2553Yo;
            C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo3, to, 48);
            int i7 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b3);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
            if (!z) {
                AbstractC7216s03.c();
                throw th;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef02);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, b4);
            YQ2.c(to, JO.e, n3);
            C6060nO c6060nO2 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO2);
            }
            YQ2.c(to, JO.d, h2);
            AbstractC2020Tk2.b(ql13.a.b, null, z3 ? C0651Gg0.q : C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.G, to, 0, 1572864, 65530);
            to.b0(1665341692);
            if (ql13.d) {
                c9113zb12 = c9113zb14;
                AbstractC8216w03.a(to, d.p(c9113zb12, 2));
                AbstractC0699Gs0.a(AbstractC9086zU2.e(), str2, d.l(c9113zb12, 12), C0651Gg0.q, to, 384, 0);
            } else {
                c9113zb12 = c9113zb14;
            }
            to.r(false);
            to.r(true);
            i3 = 1;
            to2 = to;
            c9113zb13 = c9113zb12;
            i5 = i6;
            list2 = list;
            c2553Yo2 = c2553Yo3;
            obj2 = obj4;
            g2 = str2;
            z2 = z;
        }
        C5276kF1 f = AbstractC4244g8.f(to2, false, i3);
        if (f != null) {
            f.d = new C8959yz1(pe, i, 1);
        }
    }

    public static final void e(GU0 gu0, TO to, int i) {
        int i2;
        String f;
        to.d0(-1142083921);
        if ((i & 14) == 0) {
            i2 = (to.i(gu0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C0204By1 k = YS2.k(to);
            YS2.b(k, to, 8);
            String str = null;
            AbstractC6793qJ2.e(to, new C0104Az1((Context) to.l(AndroidCompositionLocals_androidKt.b), null), C0589Fq2.a);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(k.c, to);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(k.i, to);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(k.X, to);
            InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(k.e, to);
            InterfaceC1367Nd1 d5 = AbstractC6571pQ2.d(KE.k, to);
            C3299cM1 c3299cM1 = (C3299cM1) d2.getValue();
            to.b0(1817835806);
            if (c3299cM1 != null) {
                EnumC3550dM1 enumC3550dM1 = EnumC3550dM1.S;
                EnumC3550dM1 enumC3550dM12 = c3299cM1.h;
                String str2 = c3299cM1.b;
                if (enumC3550dM12 == enumC3550dM1) {
                    to.b0(923756794);
                    f = p13.h(R.string.toolsui_plobby_title, new Object[]{YS2.f(str2, to)}, to);
                } else {
                    to.b0(923759019);
                    f = YS2.f(str2, to);
                }
                to.r(false);
                str = f;
            }
            to.r(false);
            to.b0(1817835684);
            String g = str == null ? p13.g(R.string.toolsui_play_room_title, to) : str;
            to.r(false);
            AbstractC5833mT2.f(g, gu0, p13.g(R.string.toolsui_gz_back, to), null, false, AbstractC3385ci.g(10), IN.a, AbstractC1416Np2.o(-2048504185, to, new C7217s1(k, d, d2, d5, d4, gu0, d3, 12)), to, ((i2 << 3) & 112) | 14352384, 24);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 13, gu0);
        }
    }

    public static final void f(String str, int i, boolean z, boolean z2, TO to, int i2) {
        int i3;
        String str2;
        to.d0(1081732855);
        if ((i2 & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= to.h(z2) ? 2048 : 1024;
        }
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            int i4 = 0;
            while (true) {
                if (i4 >= str.length()) {
                    str2 = "?";
                    break;
                }
                int codePointAt = str.codePointAt(i4);
                if (Character.isLetterOrDigit(codePointAt)) {
                    str2 = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                i4 += Character.charCount(codePointAt);
            }
            List list = C0651Gg0.H;
            int size = list.size();
            int i5 = i3 << 3;
            AbstractC5833mT2.j(str2, str, ((ZK) list.get(size > 0 ? Math.floorMod(str.hashCode(), size) : 0)).a, z, null, AbstractC1416Np2.o(-996957975, to, new C6524pF(i, z2)), null, to, (i5 & 112) | 196608 | (i5 & 7168), 80);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0312Cz1(str, i, z, z2, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(PE pe, OE oe, String str, EA ea, TO to, int i) {
        int i2;
        int i3;
        String str2;
        C5276kF1 v;
        to.d0(-2131620779);
        int i4 = oe.a;
        int C = AbstractC8195vw.C(i4);
        if (C == 0) {
            i2 = 237024125;
            i3 = R.string.toolsui_proom_result_won;
        } else {
            if (C == 1) {
                to.b0(237026851);
                str2 = p13.h(R.string.toolsui_proom_result_lost, new Object[]{str}, to);
                to.r(false);
                AbstractC5833mT2.d(str2, M03.v(), i4 != 1, null, s(oe.b, to), AbstractC1416Np2.o(384066291, to, new C8225w3((Object) oe, (Object) pe, str, (AbstractC5016jD0) ea, 16)), to, 196608, 8);
                v = to.v();
                if (v == null) {
                    v.d = new L8((Object) pe, (Object) oe, (Serializable) str, (InterfaceC0439Ef0) ea, i, 13);
                    return;
                }
                return;
            }
            if (C == 2) {
                i2 = 237029758;
                i3 = R.string.toolsui_proom_result_draw;
            } else if (C == 3) {
                i2 = 237032609;
                i3 = R.string.toolsui_proom_result_aborted;
            } else {
                if (C != 4) {
                    throw AbstractC5894mj.e(236302156, to, false);
                }
                i2 = 237035487;
                i3 = R.string.toolsui_proom_result_ended;
            }
        }
        str2 = AT0.f(to, i2, i3, to, false);
        AbstractC5833mT2.d(str2, M03.v(), i4 != 1, null, s(oe.b, to), AbstractC1416Np2.o(384066291, to, new C8225w3((Object) oe, (Object) pe, str, (AbstractC5016jD0) ea, 16)), to, 196608, 8);
        v = to.v();
        if (v == null) {
        }
    }

    public static final void h(InterfaceC9141zi1 interfaceC9141zi1, boolean z, EnumC6546pK1 enumC6546pK1, boolean z2, long j, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        int i3;
        long j2;
        boolean z3;
        long j3;
        to.d0(-843755800);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? to.g(interfaceC9141zi1) : to.i(interfaceC9141zi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(enumC6546pK1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && to.F()) {
            to.V();
            j3 = j;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                i3 = i2 & (-57345);
                j2 = 9205357640488583168L;
            } else {
                to.V();
                i3 = i2 & (-57345);
                j2 = j;
            }
            to.s();
            EnumC6546pK1 enumC6546pK12 = EnumC6546pK1.O;
            EnumC6546pK1 enumC6546pK13 = EnumC6546pK1.N;
            if (z) {
                float f = AbstractC6328oS1.a;
                z3 = (enumC6546pK1 == enumC6546pK13 && !z2) || (enumC6546pK1 == enumC6546pK12 && z2);
            } else {
                float f2 = AbstractC6328oS1.a;
                z3 = !((enumC6546pK1 == enumC6546pK13 && !z2) || (enumC6546pK1 == enumC6546pK12 && z2));
            }
            C2345Wo c2345Wo = z3 ? AbstractC1417Nq.b : AbstractC1417Nq.a;
            int i4 = i3 & 14;
            boolean h = ((i3 & 112) == 32) | (i4 == 4 || ((i3 & 8) != 0 && to.i(interfaceC9141zi1))) | to.h(z3);
            Object Q = to.Q();
            if (h || Q == OO.a) {
                Q = new C4113fc(interfaceC9141zi1, z, z3);
                to.l0(Q);
            }
            c(interfaceC9141zi1, c2345Wo, AbstractC1416Np2.o(280174801, to, new C3612dc((InterfaceC5194jv2) to.l(AbstractC3560dP.q), j2, z3, AbstractC6832qT1.b(interfaceC0216Cb1, false, (InterfaceC0543Ff0) Q), interfaceC9141zi1)), to, i4 | 384);
            j3 = j2;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3862ec(interfaceC9141zi1, z, enumC6546pK1, z2, j3, interfaceC0216Cb1, i);
        }
    }

    public static final void i(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, TO to, int i) {
        int i2;
        to.d0(2111672474);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            AbstractC8216w03.a(to, CP0.a(d.m(interfaceC0216Cb1, AbstractC6328oS1.a, AbstractC6328oS1.b), new C5115jc(interfaceC0439Ef0, z, 0)));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(interfaceC0216Cb1, interfaceC0439Ef0, z, i, 0);
        }
    }

    public static final void j(PE pe, C8019vE c8019vE, String str, TO to, int i) {
        String h;
        to.d0(834015206);
        boolean a2 = pe.a();
        boolean z = pe.i;
        if (!a2) {
            to.b0(73071327);
            to.r(false);
            h = null;
        } else if (c8019vE.b) {
            h = AT0.f(to, -1660209907, R.string.toolsui_proom_thinking, to, false);
        } else if (c8019vE.a) {
            h = AT0.f(to, -1660207668, R.string.toolsui_proom_sending, to, false);
        } else {
            boolean z2 = pe.l;
            if (z && z2) {
                to.b0(-1660205053);
                h = p13.g(R.string.toolsui_proom_check, to) + " " + p13.g(R.string.toolsui_proom_turn_mine, to);
                to.r(false);
            } else if (z2) {
                h = AT0.f(to, -1660201202, R.string.toolsui_proom_turn_mine, to, false);
            } else {
                to.b0(-1660199115);
                h = p13.h(R.string.toolsui_proom_turn_theirs, new Object[]{str}, to);
                to.r(false);
            }
        }
        if (h == null) {
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C0416Dz1(pe, c8019vE, str, i, 1);
                return;
            }
            return;
        }
        AbstractC5833mT2.h(h, null, false, false, AbstractC0547Fg0.t, new ZK(z ? AbstractC7023rF.d : C0651Gg0.i), to, 24576, 14);
        QL1 ql1 = (QL1) SK.T(pe.j);
        if (ql1 != null && ql1.d && !TX2.b(ql1.c, pe.c)) {
            AbstractC5833mT2.h(p13.h(R.string.toolsui_proom_last_by_maya, new Object[]{str}, to), null, false, false, AbstractC0547Fg0.M, new ZK(C0651Gg0.q), to, 24576, 14);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C0416Dz1(pe, c8019vE, str, i, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
    
        if (r7 == null) goto L22;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:194:0x0634. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x027c  */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v16, types: [vd2, Jf0] */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v83 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(PE pe, C3299cM1 c3299cM1, C0204By1 c0204By1, String str, boolean z, boolean z2, TO to, int i) {
        String str2;
        String str3;
        Object Q;
        boolean g;
        Object Q2;
        OE oe;
        int i2;
        TO to2;
        int i3;
        int i4;
        OE oe2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        boolean z3;
        boolean z4;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        C0995Jo0 c0995Jo0;
        int i5;
        int i6;
        C6060nO c6060nO3;
        boolean z5;
        b bVar;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        H30 h30;
        List list;
        C0428Ec1 c0428Ec1;
        int i7;
        List list2;
        int i8;
        int i9;
        ?? r1;
        int i10;
        C9113zb1 c9113zb1;
        int i11;
        float f;
        ?? r15;
        int i12;
        int i13;
        TO to3;
        boolean z6;
        Object obj;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        int i14;
        int i15;
        String f2;
        int i16;
        int i17;
        C5256kA1 c5256kA1;
        String str4;
        to.d0(-1710357350);
        InterfaceC1367Nd1 d = AbstractC6571pQ2.d(KE.m, to);
        InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(c0204By1.k, to);
        Object Q3 = to.Q();
        Object obj2 = OO.a;
        if (Q3 == obj2) {
            Q3 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q3).N;
        to.b0(-484857184);
        Object Q4 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q4 == obj2) {
            Q4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) Q4;
        Object k = AbstractC2628Zg2.k(-484855424, to, false);
        if (k == obj2) {
            k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-484853784, to, false);
        if (k2 == obj2) {
            k2 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k2;
        to.r(false);
        RL1 rl1 = pe.f;
        if (rl1 != null && (str2 = rl1.b) != null) {
            if (AbstractC2396Xa2.p(str2)) {
                str2 = rl1.a;
            }
        }
        str2 = "?";
        RL1 rl12 = pe.e;
        if (rl12 != null && (str4 = rl12.b) != null) {
            if (AbstractC2396Xa2.p(str4)) {
                str4 = rl12.a;
            }
            if (str4 != null) {
                str3 = str4;
                to.b0(-484844761);
                Q = to.Q();
                if (Q == obj2) {
                    Q = AbstractC5894mj.f(to);
                }
                C6986r52 c6986r52 = (C6986r52) Q;
                to.r(false);
                to.b0(-484842734);
                String str5 = pe.a;
                g = to.g(str5);
                Q2 = to.Q();
                if (!g || Q2 == obj2) {
                    Q2 = AbstractC5717m03.i(((List) d2.getValue()).size());
                    to.l0(Q2);
                }
                C2663Zp1 c2663Zp1 = (C2663Zp1) Q2;
                to.r(false);
                Map r = r(to);
                String str6 = str2;
                AbstractC6793qJ2.e(to, new C6710pz1(r, c6986r52, str, pe, d2, c2663Zp1, null), Integer.valueOf(((List) d2.getValue()).size()));
                int i18 = 2;
                InterfaceC1367Nd1 i19 = AbstractC6217o03.i(to, new AbstractC8122vd2(2, null), Long.valueOf(System.currentTimeMillis()));
                int i20 = (i >> 3) & 896;
                LR2.d(pe.a, (List) d2.getValue(), str, pe.c, pe.l, pe.a(), 400L, to, 1572928 | i20);
                oe = pe.o;
                String str7 = oe == null ? str5 : null;
                int i21 = oe == null ? oe.a : 0;
                int i22 = -1;
                int i23 = i21 != 0 ? -1 : AbstractC0520Ez1.a[AbstractC8195vw.C(i21)];
                LR2.a(str7, i23 == 1 ? i23 != 2 ? i23 != 3 ? null : EnumC3097bY1.i0 : EnumC3097bY1.h0 : EnumC3097bY1.g0, 400L, to, 384);
                i2 = pe.d;
                int i24 = i2 ^ 1;
                boolean a2 = pe.a();
                int i25 = pe.h;
                f(str6, i24, (a2 || pe.l || i25 == i2) ? false : true, pe.p, to, 0);
                to.b0(-484793579);
                if (pe.p || !pe.a()) {
                    to2 = to;
                    i3 = i2;
                    i4 = 4;
                    oe2 = oe;
                    interfaceC1367Nd1 = interfaceC1367Nd16;
                    z3 = false;
                } else {
                    z3 = false;
                    YS2.c(p13.h(R.string.toolsui_proom_away, new Object[]{str6}, to), false, to, 0, 2);
                    long j = pe.q;
                    boolean z7 = j == 0 || ((Number) i19.getValue()).longValue() >= j;
                    String g2 = p13.g(R.string.toolsui_proom_claim_wait, to);
                    if (z7) {
                        interfaceC1367Nd1 = interfaceC1367Nd16;
                        to2 = to;
                        i3 = i2;
                        i4 = 4;
                        oe2 = oe;
                        AbstractC5833mT2.r(p13.g(R.string.toolsui_proom_claim, to), new OA((AS) interfaceC7329sT, g2, interfaceC1367Nd1, i18), null, M03.v(), null, false, to, 0, 52);
                    } else {
                        to2 = to;
                        i3 = i2;
                        i4 = 4;
                        oe2 = oe;
                        interfaceC1367Nd1 = interfaceC1367Nd16;
                    }
                }
                to2.r(z3);
                C9113zb1 c9113zb12 = C9113zb1.b;
                AbstractC8216w03.a(to2, d.f(c9113zb12, i4));
                I61 e = AbstractC5426kr.e(C7363sb1.O, z3);
                int i26 = to2.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to2, c9113zb12);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                InterfaceC1693Qh interfaceC1693Qh = to2.a;
                z4 = interfaceC1693Qh instanceof InterfaceC1693Qh;
                if (z4) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to2.O) {
                    to2.m(c0995Jo02);
                } else {
                    to.o0();
                }
                C6060nO c6060nO4 = JO.f;
                YQ2.c(to2, c6060nO4, e);
                C6060nO c6060nO5 = JO.e;
                YQ2.c(to2, c6060nO5, n);
                C6060nO c6060nO6 = JO.g;
                if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i26))) {
                    AbstractC4244g8.n(i26, to2, i26, c6060nO6);
                }
                C6060nO c6060nO7 = JO.d;
                YQ2.c(to2, c6060nO7, h);
                b bVar2 = b.a;
                List list3 = pe.j;
                QL1 ql1 = (QL1) SK.T(list3);
                boolean z8 = pe.i;
                InterfaceC1367Nd1 interfaceC1367Nd17 = interfaceC1367Nd1;
                int[] iArr = pe.g;
                if (z8) {
                    c6060nO = c6060nO5;
                    int i27 = 6 | (i25 << 3);
                    int length = iArr.length;
                    c6060nO2 = c6060nO6;
                    int i28 = 0;
                    while (true) {
                        if (i28 >= length) {
                            c0995Jo0 = c0995Jo02;
                            i28 = -1;
                            break;
                        } else {
                            c0995Jo0 = c0995Jo02;
                            if (iArr[i28] == i27) {
                                break;
                            }
                            i28++;
                            c0995Jo02 = c0995Jo0;
                        }
                    }
                    i5 = i28;
                } else {
                    c6060nO = c6060nO5;
                    c6060nO2 = c6060nO6;
                    c0995Jo0 = c0995Jo02;
                    i5 = -1;
                }
                if (pe.m == 2) {
                    int i29 = (i25 << 3) | 6;
                    int length2 = iArr.length;
                    int i30 = 0;
                    while (true) {
                        if (i30 >= length2) {
                            break;
                        }
                        int i31 = length2;
                        if (iArr[i30] == i29) {
                            i22 = i30;
                            break;
                        } else {
                            i30++;
                            length2 = i31;
                        }
                    }
                }
                int i32 = ((C8019vE) d.getValue()).c;
                Integer valueOf = Integer.valueOf(i32);
                if (i32 == 0 || ((C8019vE) d.getValue()).d != list3.size()) {
                    i6 = 1;
                    valueOf = null;
                } else {
                    i6 = 1;
                }
                boolean z9 = i3 == i6;
                boolean z10 = ((C8019vE) d.getValue()).a;
                H30 h302 = H30.N;
                List list4 = (z10 || ((C8019vE) d.getValue()).b) ? h302 : pe.k;
                int i33 = (ql1 == null || (c5256kA1 = ql1.a) == null) ? 0 : c5256kA1.a;
                if (ql1 != null) {
                    h30 = h302;
                    c6060nO3 = c6060nO7;
                    z5 = z4;
                    bVar = bVar2;
                    interfaceC1367Nd12 = i19;
                    list = list3;
                    C5256kA1 c5256kA12 = ql1.a;
                    int i34 = c5256kA12.a;
                    c0428Ec1 = new C0428Ec1((list3.size() * 31) + (str5.hashCode() * 977) + i34, i34, c5256kA12.d);
                } else {
                    c6060nO3 = c6060nO7;
                    z5 = z4;
                    bVar = bVar2;
                    interfaceC1367Nd12 = i19;
                    h30 = h302;
                    list = list3;
                    c0428Ec1 = null;
                }
                if (valueOf != null) {
                    i7 = 6;
                    list2 = Collections.singletonList(new C5171jq(AbstractC7023rF.e, valueOf.intValue() & 63, (valueOf.intValue() >> 6) & 63));
                } else {
                    i7 = 6;
                    list2 = h30;
                }
                C6060nO c6060nO8 = c6060nO;
                int i35 = i7;
                boolean z11 = z9;
                C6060nO c6060nO9 = c6060nO2;
                List list5 = list;
                C0995Jo0 c0995Jo03 = c0995Jo0;
                AbstractC7515tD.a(pe.g, z11, list4, i33, i5, null, c0428Ec1, list2, null, i22, p13.g(R.string.toolsui_proom_board_desc, to2), C5690lu1.d0, null, to, 16777736, 48, 4384);
                InterfaceC0216Cb1 m = a.m(bVar.a(), 8);
                C2317Wh c2317Wh = AbstractC3385ci.g;
                C2449Xo c2449Xo = C7363sb1.a0;
                C7547tL a3 = AbstractC7047rL.a(c2317Wh, c2449Xo, to2, i35);
                int i36 = to2.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to2, m);
                if (!z5) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to2.O) {
                    to2.m(c0995Jo03);
                } else {
                    to.o0();
                }
                YQ2.c(to2, c6060nO4, a3);
                YQ2.c(to2, c6060nO8, n2);
                if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i36))) {
                    AbstractC4244g8.n(i36, to2, i36, c6060nO9);
                }
                YQ2.c(to2, c6060nO3, h2);
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = c6986r52.listIterator();
                while (true) {
                    C7910un0 c7910un0 = (C7910un0) listIterator;
                    if (!c7910un0.hasNext()) {
                        break;
                    }
                    Object next = c7910un0.next();
                    if (((Number) interfaceC1367Nd12.getValue()).longValue() - ((C1633Ps) next).d < 4500) {
                        arrayList.add(next);
                    }
                }
                C7547tL a4 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to2, 0);
                int i37 = to2.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to2, c9113zb12);
                KO.f.getClass();
                C0995Jo0 c0995Jo04 = JO.b;
                if (!z5) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to2.O) {
                    to2.m(c0995Jo04);
                } else {
                    to.o0();
                }
                YQ2.c(to2, JO.f, a4);
                YQ2.c(to2, JO.e, n3);
                C6060nO c6060nO10 = JO.g;
                if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i37))) {
                    AbstractC4244g8.n(i37, to2, i37, c6060nO10);
                }
                YQ2.c(to2, JO.d, h3);
                to2.b0(2001542494);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    if (!((C1633Ps) next2).c) {
                        arrayList2.add(next2);
                    }
                }
                Iterator it2 = SK.m0(2, arrayList2).iterator();
                while (it2.hasNext()) {
                    a((C1633Ps) it2.next(), ((Number) interfaceC1367Nd12.getValue()).longValue(), to2, 0);
                }
                to2.r(false);
                to2.r(true);
                InterfaceC0216Cb1 d3 = d.d(c9113zb12, 1.0f);
                C7547tL a5 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.c0, to2, 48);
                int i38 = to2.P;
                InterfaceC3431ct1 n4 = to.n();
                InterfaceC0216Cb1 h4 = CP0.h(to2, d3);
                KO.f.getClass();
                C0995Jo0 c0995Jo05 = JO.b;
                if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to2.O) {
                    to2.m(c0995Jo05);
                } else {
                    to.o0();
                }
                YQ2.c(to2, JO.f, a5);
                YQ2.c(to2, JO.e, n4);
                C6060nO c6060nO11 = JO.g;
                if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i38))) {
                    AbstractC4244g8.n(i38, to2, i38, c6060nO11);
                }
                YQ2.c(to2, JO.d, h4);
                to2.b0(2001547550);
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    if (((C1633Ps) next3).c) {
                        arrayList3.add(next3);
                    }
                }
                Iterator it4 = SK.m0(2, arrayList3).iterator();
                while (it4.hasNext()) {
                    a((C1633Ps) it4.next(), ((Number) interfaceC1367Nd12.getValue()).longValue(), to2, 0);
                }
                to2.r(false);
                to2.r(true);
                to2.r(true);
                to2.r(true);
                f(p13.h(R.string.toolsui_proom_you, new Object[]{str3}, to2), pe.d, pe.l, false, to, 3072);
                j(pe, (C8019vE) d.getValue(), str6, to2, 8);
                to2.b0(-484711526);
                if (pe.n) {
                    i8 = R.string.toolsui_proom_history_bad;
                } else {
                    i8 = R.string.toolsui_proom_history_bad;
                    YS2.c(p13.g(R.string.toolsui_proom_history_bad, to2), true, to2, 48, 0);
                }
                to2.r(false);
                AbstractC9106zZ2 abstractC9106zZ2 = ((C8019vE) d.getValue()).e;
                to2.b0(-484708147);
                if (abstractC9106zZ2 != null) {
                    to2.b0(486617258);
                    if (abstractC9106zZ2 instanceof C6270oE) {
                        to2.b0(-1187325903);
                        switch (AbstractC8195vw.C(((C6270oE) abstractC9106zZ2).a)) {
                            case 0:
                            case 2:
                                f2 = AT0.f(to2, 654449741, R.string.toolsui_play_err_room_closed, to2, false);
                                to2.r(false);
                                break;
                            case 1:
                                i16 = 654452807;
                                i17 = R.string.toolsui_play_room_none;
                                f2 = AT0.f(to2, i16, i17, to2, false);
                                to2.r(false);
                                break;
                            case 3:
                                f2 = AT0.f(to2, 654437163, R.string.toolsui_proom_err_not_turn, to2, false);
                                to2.r(false);
                                break;
                            case 4:
                                i16 = 654440042;
                                i17 = R.string.toolsui_proom_err_illegal;
                                f2 = AT0.f(to2, i16, i17, to2, false);
                                to2.r(false);
                                break;
                            case 5:
                                f2 = AT0.f(to2, 654445866, i8, to2, false);
                                to2.r(false);
                                break;
                            case 6:
                                f2 = AT0.f(to2, 654442828, R.string.toolsui_proom_rated_no_maya, to2, false);
                                to2.r(false);
                                break;
                            default:
                                throw AbstractC5894mj.e(653277720, to2, false);
                        }
                    } else if (abstractC9106zZ2 instanceof C6520pE) {
                        to2.b0(-1186701253);
                        String str8 = ((C6520pE) abstractC9106zZ2).a;
                        int hashCode = str8.hashCode();
                        if (hashCode == -346628827) {
                            if (str8.equals("bad_seq")) {
                                f2 = AT0.f(to2, 654460266, R.string.toolsui_proom_err_bad_seq, to2, false);
                                to2.r(false);
                            }
                            to2.b0(654465393);
                            f2 = p13.h(R.string.toolsui_proom_err_server, new Object[]{str8}, to2);
                            to2.r(false);
                            to2.r(false);
                        } else if (hashCode != 90385053) {
                            if (hashCode == 247578960 && str8.equals("room_closed")) {
                                f2 = AT0.f(to2, 654463149, R.string.toolsui_play_err_room_closed, to2, false);
                                to2.r(false);
                            }
                            to2.b0(654465393);
                            f2 = p13.h(R.string.toolsui_proom_err_server, new Object[]{str8}, to2);
                            to2.r(false);
                            to2.r(false);
                        } else {
                            if (str8.equals("not_your_turn")) {
                                f2 = AT0.f(to2, 654457483, R.string.toolsui_proom_err_not_turn, to2, false);
                                to2.r(false);
                            }
                            to2.b0(654465393);
                            f2 = p13.h(R.string.toolsui_proom_err_server, new Object[]{str8}, to2);
                            to2.r(false);
                            to2.r(false);
                        }
                    } else {
                        if (abstractC9106zZ2.equals(C6020nE.b)) {
                            i14 = 654468489;
                            i15 = R.string.toolsui_play_err_offline;
                        } else if (abstractC9106zZ2.equals(C6020nE.c)) {
                            i14 = 654471177;
                            i15 = R.string.toolsui_play_err_timeout;
                        } else {
                            if (!abstractC9106zZ2.equals(C6020nE.a)) {
                                throw AbstractC5894mj.e(653277720, to2, false);
                            }
                            i14 = 654474153;
                            i15 = R.string.toolsui_proom_err_engine;
                        }
                        f2 = AT0.f(to2, i14, i15, to2, false);
                    }
                    to2.r(false);
                    YS2.c(f2, true, to2, 48, 0);
                }
                to2.r(false);
                String str9 = (String) interfaceC1367Nd17.getValue();
                to2.b0(-484706318);
                if (str9 != null) {
                    YS2.c(str9, false, to2, 0, 2);
                }
                to2.r(false);
                int i39 = ((C8019vE) d.getValue()).c;
                Integer valueOf2 = Integer.valueOf(i39);
                if (i39 == 0 || ((C8019vE) d.getValue()).d != list5.size()) {
                    valueOf2 = null;
                }
                to2.b0(-484702424);
                if (valueOf2 != null) {
                    C4007fB1 c4007fB1 = DZ2.f(c3299cM1.g).a.b;
                    String h5 = p13.h(R.string.toolsui_proom_suggest_line, new Object[]{C7363sb1.p(c4007fB1, valueOf2.intValue(), c4007fB1.g())}, to2);
                    List list6 = C0651Gg0.H;
                    i9 = 2;
                    r1 = 0;
                    i10 = 1;
                    f = 1.0f;
                    c9113zb1 = c9113zb12;
                    i11 = 8;
                    AbstractC5833mT2.h(h5, null, false, false, null, new ZK(C0651Gg0.A), to, 0, 30);
                } else {
                    i9 = 2;
                    r1 = 0;
                    i10 = 1;
                    c9113zb1 = c9113zb12;
                    i11 = 8;
                    f = 1.0f;
                }
                to2.r(r1);
                d(pe, to2, i11);
                int C = AbstractC8195vw.C(pe.r);
                if (C == 0) {
                    to2.b0(-2139745598);
                    to2.r(r1);
                } else if (C == i10) {
                    to2.b0(-2139861166);
                    if (pe.a()) {
                        YS2.c(p13.h(R.string.toolsui_proom_draw_mine, new Object[]{str6}, to2), r1, to2, r1, i9);
                    }
                    to2.r(r1);
                } else if (C != i9) {
                    to2.b0(-2139737724);
                    to2.r(r1);
                } else {
                    to2.b0(-2140549087);
                    if (pe.a()) {
                        AbstractC8582xT2.d(d.d(c9113zb1, f), 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(-819219884, to2, new C3726e4(18, str6, (AS) interfaceC7329sT)), to, 14155782, 62);
                    }
                    to2.r(r1);
                }
                to2.b0(-484663872);
                if (oe2 != null) {
                    r15 = r1;
                    i13 = 48;
                    i12 = i9;
                    g(pe, oe2, str6, new EA((AS) interfaceC7329sT, 15), to, 8);
                } else {
                    r15 = r1;
                    i12 = i9;
                    i13 = 48;
                }
                to2.r(r15);
                AS as = (AS) interfaceC7329sT;
                TO to4 = to2;
                AbstractC5833mT2.a(null, AbstractC1416Np2.o(-1762889680, to4, new C8475x3(pe, c3299cM1, d, as, interfaceC1367Nd14, interfaceC1367Nd15, 8)), to4, i13);
                to4.b0(-484619850);
                if (pe.a() && pe.v) {
                    YS2.c(p13.g(R.string.toolsui_proom_rated_no_maya, to4), r15, to4, r15, i12);
                }
                to4.r(r15);
                to4.b0(-484616469);
                if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                    String h6 = p13.h(R.string.toolsui_proom_resign_confirm, new Object[]{str6}, to4);
                    to4.b0(-484612201);
                    Object Q5 = to.Q();
                    obj = obj2;
                    if (Q5 == obj) {
                        interfaceC1367Nd13 = interfaceC1367Nd14;
                        Q5 = new A71(interfaceC1367Nd13, 15);
                        to4.l0(Q5);
                    } else {
                        interfaceC1367Nd13 = interfaceC1367Nd14;
                    }
                    to4.r(r15);
                    to3 = to4;
                    z6 = r15;
                    AbstractC8082vT2.b(h6, (InterfaceC0439Ef0) Q5, p13.g(R.string.toolsui_proom_cancel, to4), null, p13.g(R.string.toolsui_proom_resign_yes, to4), new JA(as, interfaceC1367Nd13, 4), true, to, 1572912, 8);
                } else {
                    to3 = to4;
                    z6 = r15;
                    obj = obj2;
                }
                to3.r(z6);
                if (((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) {
                    List list7 = (List) d2.getValue();
                    to3.b0(-484598798);
                    Object Q6 = to.Q();
                    if (Q6 == obj) {
                        Q6 = new A71(interfaceC1367Nd15, 16);
                        to3.l0(Q6);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q6;
                    to3.r(z6);
                    int i40 = i << 3;
                    b(c3299cM1, c0204By1, str, pe.c, str6, z, z2, list7, r, interfaceC0439Ef0, to, i20 | 956301384 | (458752 & i40) | (i40 & 3670016));
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C3762eD(pe, c3299cM1, c0204By1, str, z, z2, i);
                    return;
                }
                return;
            }
        }
        str3 = "?";
        to.b0(-484844761);
        Q = to.Q();
        if (Q == obj2) {
        }
        C6986r52 c6986r522 = (C6986r52) Q;
        to.r(false);
        to.b0(-484842734);
        String str52 = pe.a;
        g = to.g(str52);
        Q2 = to.Q();
        if (!g) {
        }
        Q2 = AbstractC5717m03.i(((List) d2.getValue()).size());
        to.l0(Q2);
        C2663Zp1 c2663Zp12 = (C2663Zp1) Q2;
        to.r(false);
        Map r2 = r(to);
        String str62 = str2;
        AbstractC6793qJ2.e(to, new C6710pz1(r2, c6986r522, str, pe, d2, c2663Zp12, null), Integer.valueOf(((List) d2.getValue()).size()));
        int i182 = 2;
        InterfaceC1367Nd1 i192 = AbstractC6217o03.i(to, new AbstractC8122vd2(2, null), Long.valueOf(System.currentTimeMillis()));
        int i202 = (i >> 3) & 896;
        LR2.d(pe.a, (List) d2.getValue(), str, pe.c, pe.l, pe.a(), 400L, to, 1572928 | i202);
        oe = pe.o;
        if (oe == null) {
        }
        if (oe == null) {
        }
        int i222 = -1;
        if (i21 != 0) {
        }
        LR2.a(str7, i23 == 1 ? i23 != 2 ? i23 != 3 ? null : EnumC3097bY1.i0 : EnumC3097bY1.h0 : EnumC3097bY1.g0, 400L, to, 384);
        i2 = pe.d;
        int i242 = i2 ^ 1;
        boolean a22 = pe.a();
        int i252 = pe.h;
        f(str62, i242, (a22 || pe.l || i252 == i2) ? false : true, pe.p, to, 0);
        to.b0(-484793579);
        if (pe.p) {
        }
        to2 = to;
        i3 = i2;
        i4 = 4;
        oe2 = oe;
        interfaceC1367Nd1 = interfaceC1367Nd16;
        z3 = false;
        to2.r(z3);
        C9113zb1 c9113zb122 = C9113zb1.b;
        AbstractC8216w03.a(to2, d.f(c9113zb122, i4));
        I61 e2 = AbstractC5426kr.e(C7363sb1.O, z3);
        int i262 = to2.P;
        InterfaceC3431ct1 n5 = to.n();
        InterfaceC0216Cb1 h7 = CP0.h(to2, c9113zb122);
        KO.f.getClass();
        C0995Jo0 c0995Jo022 = JO.b;
        InterfaceC1693Qh interfaceC1693Qh2 = to2.a;
        z4 = interfaceC1693Qh2 instanceof InterfaceC1693Qh;
        if (z4) {
        }
    }

    public static final void l(int i, TO to, String str) {
        int i2;
        to.d0(599106350);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            AbstractC8582xT2.d(d.d(C9113zb1.b, 1.0f), 0.0f, 0L, null, null, null, null, AbstractC1416Np2.o(315843741, to, new C4996j80(str, 7)), to, 12582918, 126);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (r1 <= r6.getHeight()) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C4109fb m(C3934eu c3934eu, float f) {
        C3954ez c3954ez;
        int ceil = ((int) Math.ceil(f)) * 2;
        C4109fb c4109fb = BT2.a;
        InterfaceC2489Xy interfaceC2489Xy = BT2.b;
        C3954ez c3954ez2 = BT2.c;
        if (c4109fb != null && interfaceC2489Xy != null) {
            Bitmap bitmap = c4109fb.a;
            if (ceil <= bitmap.getWidth()) {
            }
        }
        c4109fb = PU2.b(ceil, ceil, 1);
        BT2.a = c4109fb;
        interfaceC2489Xy = EY2.a(c4109fb);
        BT2.b = interfaceC2489Xy;
        C4109fb c4109fb2 = c4109fb;
        InterfaceC2489Xy interfaceC2489Xy2 = interfaceC2489Xy;
        if (c3954ez2 == null) {
            c3954ez = new C3954ez();
            BT2.c = c3954ez;
        } else {
            c3954ez = c3954ez2;
        }
        HD0 layoutDirection = c3934eu.N.getLayoutDirection();
        Bitmap bitmap2 = c4109fb2.a;
        long a2 = KZ2.a(bitmap2.getWidth(), bitmap2.getHeight());
        C3703dz c3703dz = c3954ez.N;
        PW pw = c3703dz.a;
        HD0 hd0 = c3703dz.b;
        InterfaceC2489Xy interfaceC2489Xy3 = c3703dz.c;
        long j = c3703dz.d;
        c3703dz.a = c3934eu;
        c3703dz.b = layoutDirection;
        c3703dz.c = interfaceC2489Xy2;
        c3703dz.d = a2;
        interfaceC2489Xy2.o();
        C3954ez c3954ez3 = c3954ez;
        InterfaceC2712a10.b0(c3954ez3, ZK.b, 0L, c3954ez.d(), 0.0f, null, 58);
        InterfaceC2712a10.b0(c3954ez3, AbstractC5216k03.d(4278190080L), 0L, KZ2.a(f, f), 0.0f, null, 120);
        r0.D(AbstractC5216k03.d(4278190080L), f, (r19 & 4) != 0 ? c3954ez.Y() : HO2.a(f, f), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
        interfaceC2489Xy2.k();
        c3703dz.a = pw;
        c3703dz.b = hd0;
        c3703dz.c = interfaceC2489Xy3;
        c3703dz.d = j;
        return c4109fb2;
    }

    public static Map n(InterfaceC4146fk0 interfaceC4146fk0) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator b = interfaceC4146fk0.b();
        while (b.hasNext()) {
            Object a2 = interfaceC4146fk0.a(b.next());
            Object obj = linkedHashMap.get(a2);
            if (obj == null && !linkedHashMap.containsKey(a2)) {
                obj = new Object();
            }
            SG1 sg1 = (SG1) obj;
            sg1.N++;
            linkedHashMap.put(a2, sg1);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if ((entry instanceof PA0) && !(entry instanceof SA0)) {
                AbstractC1416Np2.q(entry, "kotlin.collections.MutableMap.MutableEntry");
                throw null;
            }
            entry.setValue(Integer.valueOf(((SG1) entry.getValue()).N));
        }
        return AbstractC1416Np2.g(linkedHashMap);
    }

    public static final C1854Rv0 o() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Warning", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz c0622Fz = new C0622Fz(3, false);
        c0622Fz.l(4.47f, 21.0f);
        c0622Fz.i(15.06f);
        c0622Fz.g(1.54f, 0.0f, 2.5f, -1.67f, 1.73f, -3.0f);
        c0622Fz.j(13.73f, 4.99f);
        c0622Fz.g(-0.77f, -1.33f, -2.69f, -1.33f, -3.46f, 0.0f);
        c0622Fz.j(2.74f, 18.0f);
        c0622Fz.g(-0.77f, 1.33f, 0.19f, 3.0f, 1.73f, 3.0f);
        c0622Fz.e();
        c0622Fz.l(12.0f, 14.0f);
        c0622Fz.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        c0622Fz.r(-2.0f);
        c0622Fz.g(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        c0622Fz.n(1.0f, 0.45f, 1.0f, 1.0f);
        c0622Fz.r(2.0f);
        c0622Fz.g(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        c0622Fz.e();
        c0622Fz.l(13.0f, 18.0f);
        c0622Fz.i(-2.0f);
        c0622Fz.r(-2.0f);
        c0622Fz.i(2.0f);
        c0622Fz.r(2.0f);
        c0622Fz.e();
        C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b = c1750Qv0.b();
        a = b;
        return b;
    }

    public static final boolean p(NL1 nl1, String str, String str2) {
        String str3 = nl1.c;
        return TX2.b(str3, str) || (str2 != null && TX2.b(str3, str2));
    }

    public static final String q(NL1 nl1, Map map) {
        int C = AbstractC8195vw.C(nl1.b);
        String str = nl1.d;
        if (C == 0) {
            if (LC.a.contains(str)) {
                return str;
            }
            return null;
        }
        if (C == 1) {
            return (String) map.get(str);
        }
        if (C == 2) {
            return str;
        }
        throw new RuntimeException();
    }

    public static final Map r(TO to) {
        to.b0(-1843071080);
        Map f = CP0.f(new C1727Qp1("good_move", p13.g(R.string.toolsui_proom_q_good_move, to)), new C1727Qp1("nice_try", p13.g(R.string.toolsui_proom_q_nice_try, to)), new C1727Qp1("oops", p13.g(R.string.toolsui_proom_q_oops, to)), new C1727Qp1("your_turn", p13.g(R.string.toolsui_proom_q_your_turn, to)), new C1727Qp1("thinking", p13.g(R.string.toolsui_proom_q_thinking, to)), new C1727Qp1("hurry_up", p13.g(R.string.toolsui_proom_q_hurry_up, to)), new C1727Qp1("well_played", p13.g(R.string.toolsui_proom_q_well_played, to)), new C1727Qp1("good_game", p13.g(R.string.toolsui_proom_q_good_game, to)), new C1727Qp1("rematch", p13.g(R.string.toolsui_proom_q_rematch, to)), new C1727Qp1("thanks", p13.g(R.string.toolsui_proom_q_thanks, to)), new C1727Qp1("sorry", p13.g(R.string.toolsui_proom_q_sorry, to)), new C1727Qp1("hello", p13.g(R.string.toolsui_proom_q_hello, to)));
        to.r(false);
        return f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final String s(String str, TO to) {
        String str2;
        int i;
        int i2;
        to.b0(1157370299);
        switch (str.hashCode()) {
            case -1233453421:
                if (str.equals("draw_agreed")) {
                    i = -970665431;
                    i2 = R.string.toolsui_proom_reason_draw_agreed;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            case -1094184492:
                if (str.equals("abandoned")) {
                    i = -970662969;
                    i2 = R.string.toolsui_proom_reason_abandoned;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            case -1012528669:
                if (str.equals("insufficient_material")) {
                    i = -970670074;
                    i2 = R.string.toolsui_proom_reason_material;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            case -934438288:
                if (str.equals("resign")) {
                    i = -970667804;
                    i2 = R.string.toolsui_proom_reason_resign;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            case 3178655:
                if (str.equals("gone")) {
                    i = -970656382;
                    i2 = R.string.toolsui_proom_reason_gone;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            case 3227604:
                if (str.equals("idle")) {
                    i = -970658462;
                    i2 = R.string.toolsui_proom_reason_idle;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            case 399321101:
                if (str.equals("checkmate")) {
                    i = -970680057;
                    i2 = R.string.toolsui_proom_reason_checkmate;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            case 1403900299:
                if (str.equals("fifty_moves")) {
                    i = -970672733;
                    i2 = R.string.toolsui_proom_reason_fifty;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            case 1671773380:
                if (str.equals("dispute")) {
                    i = -970660635;
                    i2 = R.string.toolsui_proom_reason_dispute;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            case 1694321777:
                if (str.equals("repetition")) {
                    i = -970675224;
                    i2 = R.string.toolsui_proom_reason_repetition;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            case 1980782110:
                if (str.equals("stalemate")) {
                    i = -970677657;
                    i2 = R.string.toolsui_proom_reason_stalemate;
                    str2 = AT0.f(to, i, i2, to, false);
                    break;
                }
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
            default:
                to.b0(-25515699);
                to.r(false);
                str2 = null;
                break;
        }
        to.r(false);
        return str2;
    }
}
