package defpackage;

import android.view.MotionEvent;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.draw.a;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: iT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4833iT2 {
    public static C1854Rv0 a;

    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, float f, TO to, int i) {
        int i2;
        to.d0(347008879);
        if ((i & 14) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.d(f) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC5426kr.a(a.b(AbstractC6832qT1.a(d.l(interfaceC0216Cb1, f), C0551Fh0.g0), new C7741u7(C1378Ng0.b0, 2)), to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1498Ok0(interfaceC0216Cb1, f, i, 0);
        }
    }

    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, float f, TO to, int i) {
        int i2;
        to.d0(282845447);
        if ((i & 14) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.d(f) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC5426kr.a(a.b(AbstractC6832qT1.a(d.l(interfaceC0216Cb1, f), C0551Fh0.i0), new C7741u7(C1378Ng0.c0, 2)), to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1498Ok0(interfaceC0216Cb1, f, i, 1);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final void c(String str, InterfaceC0216Cb1 interfaceC0216Cb1, float f, TO to, int i, int i2) {
        int i3;
        to.d0(-329516485);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= to.d(f) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 731) != 146 || !to.F()) {
            if (i4 != 0) {
                interfaceC0216Cb1 = C9113zb1.b;
            }
            if (i5 != 0) {
                f = AbstractC0443Eg0.N;
            }
            switch (str.hashCode()) {
                case -1367590532:
                    if (str.equals("carrom")) {
                        to.b0(492067284);
                        a(interfaceC0216Cb1, f, to, (i3 >> 3) & 126);
                        to.r(false);
                        break;
                    }
                    to.b0(492068627);
                    AbstractC5426kr.a(d.l(interfaceC0216Cb1, f), to, 0);
                    to.r(false);
                    break;
                case -898031821:
                    if (str.equals("snakes")) {
                        to.b0(492065556);
                        f(interfaceC0216Cb1, f, to, (i3 >> 3) & 126);
                        to.r(false);
                        break;
                    }
                    to.b0(492068627);
                    AbstractC5426kr.a(d.l(interfaceC0216Cb1, f), to, 0);
                    to.r(false);
                    break;
                case 3333076:
                    if (str.equals("ludo")) {
                        to.b0(492062226);
                        e(interfaceC0216Cb1, f, to, (i3 >> 3) & 126);
                        to.r(false);
                        break;
                    }
                    to.b0(492068627);
                    AbstractC5426kr.a(d.l(interfaceC0216Cb1, f), to, 0);
                    to.r(false);
                    break;
                case 94627584:
                    if (str.equals("chess")) {
                        to.b0(492063859);
                        b(interfaceC0216Cb1, f, to, (i3 >> 3) & 126);
                        to.r(false);
                        break;
                    }
                    to.b0(492068627);
                    AbstractC5426kr.a(d.l(interfaceC0216Cb1, f), to, 0);
                    to.r(false);
                    break;
                default:
                    to.b0(492068627);
                    AbstractC5426kr.a(d.l(interfaceC0216Cb1, f), to, 0);
                    to.r(false);
                    break;
            }
        } else {
            to.V();
        }
        InterfaceC0216Cb1 interfaceC0216Cb12 = interfaceC0216Cb1;
        float f2 = f;
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1602Pk0(str, interfaceC0216Cb12, f2, i, i2);
        }
    }

    public static final void d(String str, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i2;
        boolean z = true;
        boolean z2 = false;
        to.d0(1911522960);
        int i3 = ((i & 14) == 0 ? (to.g(str) ? 4 : 2) | i : i) | 48;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i2 = 0;
        } else {
            interfaceC0216Cb12 = C9113zb1.b;
            C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.t);
            boolean equals = str.equals("ludo");
            InterfaceC1693Qh interfaceC1693Qh = to.a;
            if (equals) {
                to.b0(-1139275595);
                InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(AbstractC6832qT1.a(d.l(interfaceC0216Cb12, AbstractC0443Eg0.s), C0551Fh0.j0), C0651Gg0.M, b);
                float f = AbstractC0443Eg0.u;
                InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(b2, f);
                int i4 = 6;
                C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(f), C7363sb1.a0, to, 6);
                int i5 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, m);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                boolean z3 = interfaceC1693Qh instanceof InterfaceC1693Qh;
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
                YQ2.c(to, JO.f, a2);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to, i5, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                to.b0(878569312);
                for (List list : TK.m(TK.m(new ZK(C0651Gg0.D), new ZK(C0651Gg0.E)), TK.m(new ZK(C0651Gg0.F), new ZK(C0651Gg0.G)))) {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), z);
                    C7562tO2 c7562tO2 = AbstractC3385ci.a;
                    C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(AbstractC0443Eg0.u), C7363sb1.X, to, i4);
                    int i6 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo02);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.f, b3);
                    YQ2.c(to, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to, i6, c6060nO2);
                    }
                    YQ2.c(to, JO.d, h2);
                    to.b0(-808439872);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        long j = ((ZK) it.next()).a;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        AbstractC5426kr.a(androidx.compose.foundation.a.b(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true).k(d.c), j, AbstractC6304oM1.b(AbstractC0443Eg0.v)), to, 0);
                    }
                    to.r(false);
                    to.r(true);
                    z = true;
                    z2 = false;
                    i4 = 6;
                }
                boolean z4 = z2;
                AbstractC8232w42.k(to, z4, z, z4);
                i2 = 0;
            } else {
                to.b0(-1138655781);
                float f2 = AbstractC0443Eg0.s;
                InterfaceC0216Cb1 b4 = androidx.compose.foundation.a.b(LZ2.f(d.l(interfaceC0216Cb12, f2), b), l(str), PO2.a);
                I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                int i7 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, b4);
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
                YQ2.c(to, JO.f, e);
                YQ2.c(to, JO.e, n3);
                C6060nO c6060nO3 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                    AbstractC4244g8.n(i7, to, i7, c6060nO3);
                }
                YQ2.c(to, JO.d, h3);
                c(str, d.c, f2, to, (i3 & 14) | 432, 0);
                to.r(true);
                i2 = 0;
                to.r(false);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1706Qk0(str, interfaceC0216Cb12, i, i2);
        }
    }

    public static final void e(InterfaceC0216Cb1 interfaceC0216Cb1, float f, TO to, int i) {
        int i2;
        to.d0(-1988749161);
        if ((i & 14) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.d(f) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC5426kr.a(a.b(AbstractC6832qT1.a(d.l(interfaceC0216Cb1, f), C0551Fh0.k0), new C7741u7(C1378Ng0.d0, 2)), to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1498Ok0(interfaceC0216Cb1, f, i, 2);
        }
    }

    public static final void f(InterfaceC0216Cb1 interfaceC0216Cb1, float f, TO to, int i) {
        int i2;
        to.d0(1076331288);
        if ((i & 14) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.d(f) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC5426kr.a(a.b(AbstractC6832qT1.a(d.l(interfaceC0216Cb1, f), C0551Fh0.l0), new C7741u7(C1378Ng0.e0, 2)), to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1498Ok0(interfaceC0216Cb1, f, i, 3);
        }
    }

    public static final void g(InterfaceC2712a10 interfaceC2712a10, C0526Fb c0526Fb, long j, float f) {
        InterfaceC2712a10.O(interfaceC2712a10, c0526Fb, j, new C2500Ya2(f, 0.0f, 1, 0, null, 26), 52);
    }

    public static final C0526Fb h(String str) {
        C7700tx0 c7700tx0 = new C7700tx0(12);
        ArrayList arrayList = (ArrayList) c7700tx0.O;
        if (arrayList == null) {
            arrayList = new ArrayList();
            c7700tx0.O = arrayList;
        } else {
            arrayList.clear();
        }
        c7700tx0.G(str, arrayList);
        C0526Fb a2 = TS2.a();
        ArrayList arrayList2 = (ArrayList) c7700tx0.O;
        return arrayList2 != null ? H2.j(arrayList2, a2) : TS2.a();
    }

    public static final void i(InterfaceC2712a10 interfaceC2712a10, float f, float f2, float f3, float f4, float f5, long j) {
        InterfaceC2712a10.a0(interfaceC2712a10, j, HO2.a(f, f2), KZ2.a(f3, f4), AbstractC7583tU.a(f5, f5), null, 240);
    }

    public static final void j(InterfaceC2712a10 interfaceC2712a10, float f, float f2) {
        k(interfaceC2712a10, f, f2, 4.0f, C0651Gg0.a0);
        InterfaceC2712a10.G(interfaceC2712a10, C0651Gg0.S, 4.0f, HO2.a(f, f2), new C2500Ya2(1.0f, 0.0f, 0, 0, null, 30), 104);
    }

    public static final void k(InterfaceC2712a10 interfaceC2712a10, float f, float f2, float f3, long j) {
        InterfaceC2712a10.G(interfaceC2712a10, j, f3, HO2.a(f, f2), null, 120);
    }

    public static final long l(String str) {
        switch (str.hashCode()) {
            case -1367590532:
                if (str.equals("carrom")) {
                    List list = C0651Gg0.H;
                    return C0651Gg0.L;
                }
                break;
            case -898031821:
                if (str.equals("snakes")) {
                    List list2 = C0651Gg0.H;
                    return C0651Gg0.K;
                }
                break;
            case 3333076:
                if (str.equals("ludo")) {
                    List list3 = C0651Gg0.H;
                    return C0651Gg0.I;
                }
                break;
            case 94627584:
                if (str.equals("chess")) {
                    List list4 = C0651Gg0.H;
                    return C0651Gg0.J;
                }
                break;
        }
        List list5 = C0651Gg0.H;
        return C0651Gg0.c;
    }

    public static C2690Zw0 m(S10 s10, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return new C2690Zw0(s10, i, 0);
    }

    public static T42 n() {
        return new T42(0);
    }

    public static C8498x82 o(float f, float f2, Object obj, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new C8498x82(f, f2, obj);
    }

    public static final void p(HA1 ha1, long j, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z) {
        C4862ib c4862ib = ha1.b;
        MotionEvent motionEvent = c4862ib != null ? (MotionEvent) ((C4275gF2) c4862ib.Q).P : null;
        if (motionEvent == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.".toString());
        }
        int action = motionEvent.getAction();
        if (z) {
            motionEvent.setAction(3);
        }
        motionEvent.offsetLocation(-C7891ui1.e(j), -C7891ui1.f(j));
        interfaceC0543Ff0.l(motionEvent);
        motionEvent.offsetLocation(C7891ui1.e(j), C7891ui1.f(j));
        motionEvent.setAction(action);
    }

    public static C0793Hp2 q(int i, int i2, InterfaceC5223k20 interfaceC5223k20, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            interfaceC5223k20 = AbstractC5473l20.a;
        }
        return new C0793Hp2(i, i2, interfaceC5223k20);
    }
}
