package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: nH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6035nH2 {
    public final /* synthetic */ int a;

    public /* synthetic */ C6035nH2(int i) {
        this.a = i;
    }

    public static final void a(GU0 gu0, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(-1662697930);
        if ((i & 14) == 0) {
            i2 = (to.i(gu0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 48) & 91) == 18 && to.F()) {
            to.V();
        } else {
            interfaceC0216Cb1 = C9113zb1.b;
            String g = p13.g(R.string.toolsui_gz_add_friend, to);
            InterfaceC0216Cb1 e = a.e(LZ2.f(d.l(interfaceC0216Cb1, AbstractC0443Eg0.T), AbstractC6304oM1.a), false, null, new JL1(0), gu0, 3);
            to.b0(-1296619353);
            boolean g2 = to.g(g);
            Object Q = to.Q();
            if (g2 || Q == OO.a) {
                Q = new J8(g, 15);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 a = androidx.compose.ui.draw.a.a(AbstractC6832qT1.b(e, false, (InterfaceC0543Ff0) Q), C7652tl0.P);
            I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, a);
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
            YQ2.c(to, JO.f, e2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC0699Gs0.a((C1854Rv0) C7402sl0.d.getValue(), null, d.l(interfaceC0216Cb1, AbstractC0443Eg0.a0), C0651Gg0.j, to, 432, 0);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3713e1(gu0, interfaceC0216Cb1, i, 1);
        }
    }

    public static final void b(ArrayList arrayList, InterfaceC0543Ff0 interfaceC0543Ff0, GU0 gu0, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        to.d0(-1780029655);
        C9113zb1 c9113zb1 = C9113zb1.b;
        InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
        C7562tO2 c7562tO2 = AbstractC3385ci.a;
        TY2.b(d, null, null, false, AbstractC3385ci.g(AbstractC0443Eg0.Y), null, null, false, new A1(arrayList, interfaceC0543Ff0, gu0, 25), to, 24576, 238);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8(arrayList, interfaceC0543Ff0, gu0, c9113zb1, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int, boolean] */
    public static final void c(ArrayList arrayList, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        float f;
        InterfaceC0543Ff0 interfaceC0543Ff03 = interfaceC0543Ff0;
        boolean z = false;
        to.d0(-863984035);
        C9113zb1 c9113zb1 = C9113zb1.b;
        float f2 = 1.0f;
        InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
        C7562tO2 c7562tO2 = AbstractC3385ci.a;
        int i2 = 6;
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(AbstractC0443Eg0.O), C7363sb1.a0, to, 6);
        int i3 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, d);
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
        YQ2.c(to, JO.f, a);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
            AbstractC4244g8.n(i3, to, i3, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        to.b0(1687463264);
        Iterator it = SK.u0(arrayList, 2, 2, true).iterator();
        while (it.hasNext()) {
            List<C1606Pl0> list = (List) it.next();
            InterfaceC0216Cb1 h2 = androidx.compose.foundation.layout.a.h(d.d(c9113zb1, f2));
            C7562tO2 c7562tO22 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(AbstractC0443Eg0.O), C7363sb1.X, to, i2);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, h2);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo02);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO2 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO2);
            }
            YQ2.c(to, JO.d, h3);
            to.b0(-1536866927);
            ?? r1 = z;
            for (C1606Pl0 c1606Pl0 : list) {
                String str = c1606Pl0.a;
                to.b0(-1536864802);
                boolean g = (((((i & 112) ^ 48) <= 32 || !to.g(interfaceC0543Ff03)) && (i & 48) != 32) ? r1 : true) | to.g(c1606Pl0);
                Object Q = to.Q();
                C0767Hj0 c0767Hj0 = OO.a;
                Object obj = Q;
                if (g || Q == c0767Hj0) {
                    C7902ul0 c7902ul0 = new C7902ul0(interfaceC0543Ff03, c1606Pl0, r1);
                    to.l0(c7902ul0);
                    obj = c7902ul0;
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj;
                to.r(r1);
                to.b0(-1536864160);
                boolean g2 = (((((i & 896) ^ 384) <= 256 || !to.g(interfaceC0543Ff02)) && (i & 384) != 256) ? r1 : true) | to.g(c1606Pl0);
                Object Q2 = to.Q();
                Object obj2 = Q2;
                if (g2 || Q2 == c0767Hj0) {
                    C7902ul0 c7902ul02 = new C7902ul0(interfaceC0543Ff02, c1606Pl0, 1);
                    to.l0(c7902ul02);
                    obj2 = c7902ul02;
                }
                InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) obj2;
                to.r(r1);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                e(str, c1606Pl0.b, c1606Pl0.c, interfaceC0439Ef0, interfaceC0439Ef02, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true).k(d.c), to, 0);
                interfaceC0543Ff03 = interfaceC0543Ff0;
                z2 = z2;
                r1 = 0;
            }
            boolean z3 = r1;
            boolean z4 = z2;
            to.r(z3);
            to.b0(-1536861222);
            if (list.size() == 1) {
                f = 1.0f;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC8216w03.a(to, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true));
            } else {
                f = 1.0f;
            }
            to.r(false);
            to.r(true);
            z2 = z4;
            f2 = f;
            z = false;
            i2 = 6;
            interfaceC0543Ff03 = interfaceC0543Ff0;
        }
        C5276kF1 f3 = AbstractC4244g8.f(to, z ? 1 : 0, true);
        if (f3 != null) {
            f3.d = new L8(arrayList, interfaceC0543Ff0, interfaceC0543Ff02, c9113zb1, i, 5);
        }
    }

    public static final void d(ArrayList arrayList, String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        to.d0(1126982143);
        C9113zb1 c9113zb1 = C9113zb1.b;
        String g = p13.g(R.string.toolsui_gz_pick_game, to);
        float f = 1.0f;
        InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
        to.b0(-837976556);
        boolean g2 = to.g(g);
        Object Q = to.Q();
        Object obj = OO.a;
        if (g2 || Q == obj) {
            Q = new J8(g, 16);
            to.l0(Q);
        }
        boolean z = false;
        to.r(false);
        InterfaceC0216Cb1 b = AbstractC6832qT1.b(AbstractC6832qT1.b(d, false, (InterfaceC0543Ff0) Q), false, C3315cQ1.i0);
        C7562tO2 c7562tO2 = AbstractC3385ci.a;
        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(AbstractC0443Eg0.G), C7363sb1.X, to, 6);
        int i2 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, b);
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
        YQ2.c(to, JO.f, b2);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        to.b0(-783486417);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C4150fl0 c4150fl0 = (C4150fl0) it.next();
            boolean b3 = TX2.b(c4150fl0.a, str);
            to.b0(-783483418);
            boolean g3 = (((((i & 896) ^ 384) <= 256 || !to.g(interfaceC0543Ff0)) && (i & 384) != 256) ? z : true) | to.g(c4150fl0);
            Object Q2 = to.Q();
            if (g3 || Q2 == obj) {
                Q2 = new B80(7, interfaceC0543Ff0, c4150fl0);
                to.l0(Q2);
            }
            InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q2;
            to.r(z);
            C1914Sk0 c1914Sk0 = b3 ? AbstractC2018Tk0.e : AbstractC2018Tk0.f;
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC8582xT2.e(interfaceC0439Ef02, c1914Sk0, d.h(new LayoutWeightElement(BU2.h(f, Float.MAX_VALUE), true), AbstractC0443Eg0.D, 0.0f, 2), false, false, Boolean.valueOf(b3), null, androidx.compose.foundation.layout.a.b(4, 0.0f, 2), AbstractC1416Np2.o(-921264929, to, new C5115jc(c4150fl0, b3, 3)), to, 113270784, 72);
            obj = obj;
            f = f;
            z = false;
        }
        C5276kF1 f2 = AbstractC4244g8.f(to, z, true);
        if (f2 != null) {
            f2.d = new L8(arrayList, str, interfaceC0543Ff0, c9113zb1, i, 6);
        }
    }

    public static final void e(String str, String str2, String str3, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(-505460396);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((i3 & 374491) == 74898 && to.F()) {
            to.V();
        } else {
            C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.L);
            InterfaceC0216Cb1 f = LZ2.f(interfaceC0216Cb1, b);
            long j = C0651Gg0.b;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 c = BX2.c(1, C0651Gg0.g, a.b(f, j, c2366Wt0), b);
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C2449Xo c2449Xo = C7363sb1.a0;
            C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c);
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
            YQ2.c(to, c6060nO, a);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 b2 = a.b(d.f(d.d(c9113zb1, 1.0f), AbstractC0443Eg0.M), AbstractC4833iT2.l(str), c2366Wt0);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b2);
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
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC4833iT2.c(str, null, 0.0f, to, i3 & 14, 6);
            to.r(true);
            float f2 = 12;
            InterfaceC0216Cb1 p = androidx.compose.foundation.layout.a.p(c9113zb1, f2, 10, f2, f2);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(8), c2449Xo, to, 6);
            int i6 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, p);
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
            YQ2.c(to, c6060nO, a2);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            AbstractC8582xT2.b(str2, AbstractC0547Fg0.p, C0651Gg0.i, AbstractC6832qT1.b(c9113zb1, false, C7652tl0.Q), 5, 0L, to, ((i3 >> 3) & 14) | 48, 32);
            int i7 = i3 >> 6;
            AbstractC2020Tk2.b(str3, null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.S, to, i7 & 14, 1575984, 55290);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(6), C7363sb1.X, to, 6);
            int i8 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b3);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h4);
            String g = p13.g(R.string.toolsui_gz_with_maya, to);
            C1914Sk0 c1914Sk0 = AbstractC2018Tk0.c;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            float f3 = AbstractC0443Eg0.P;
            InterfaceC0216Cb1 h5 = d.h(layoutWeightElement, f3, 0.0f, 2);
            float f4 = 4;
            AbstractC8582xT2.f(g, interfaceC0439Ef0, c1914Sk0, h5, false, false, new C9169zp1(f4, f4, f4, f4), to, (i7 & 112) | 1573248, 48);
            String g2 = p13.g(R.string.toolsui_gz_with_online, to);
            C1914Sk0 c1914Sk02 = AbstractC2018Tk0.d;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC8582xT2.f(g2, interfaceC0439Ef02, c1914Sk02, d.h(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), f3, 0.0f, 2), false, false, new C9169zp1(f4, f4, f4, f4), to, ((i3 >> 9) & 112) | 1573248, 48);
            AbstractC8232w42.k(to, true, true, true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5226k3(str, str2, str3, interfaceC0439Ef0, interfaceC0439Ef02, interfaceC0216Cb1, i, 6);
        }
    }

    public static final void f(String str, String str2, String str3, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(66808252);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((46811 & i3) == 9362 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.q);
            InterfaceC0216Cb1 b2 = a.b(d.d(c9113zb1, 1.0f), C0651Gg0.f, b);
            float f = AbstractC0443Eg0.r;
            long j = C0651Gg0.y;
            InterfaceC0216Cb1 c = BX2.c(f, j, b2, b);
            to.b0(-1647290823);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6454oy.b(to);
            }
            to.r(false);
            float f2 = 12;
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(a.d(c, (C7121rd1) Q, null, false, null, null, interfaceC0439Ef0, 28), 14, f2);
            C2553Yo c2553Yo = C7363sb1.Y;
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(f2), c2553Yo, to, 54);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            YQ2.c(to, c6060nO, b3);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n2);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            AbstractC4833iT2.d(str, null, to, i3 & 14);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(3), C7363sb1.a0, to, 6);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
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
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.g(6), c2553Yo, to, 54);
            int i6 = to.P;
            InterfaceC3431ct1 n4 = to.n();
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
            YQ2.c(to, c6060nO, b4);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            AbstractC8582xT2.c(j, AbstractC0443Eg0.w, AbstractC0443Eg0.x, null, to, 432);
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_gz_live, to), null, C0651Gg0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.z, to, 0, 1572864, 65530);
            to.r(true);
            AbstractC2020Tk2.b(str2, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.t, to, (i3 >> 3) & 14, 1575984, 55290);
            to.b0(1154041065);
            if (!AbstractC2396Xa2.p(str3)) {
                AbstractC2020Tk2.b(str3, null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.M, to, (i3 >> 6) & 14, 1575984, 55290);
            }
            to.r(false);
            to.r(true);
            float f3 = 10;
            AbstractC8582xT2.f(p13.g(R.string.toolsui_gz_live_resume, to), interfaceC0439Ef0, AbstractC2018Tk0.b, null, false, false, new C9169zp1(f2, f3, f2, f3), to, ((i3 >> 6) & 112) | 1573248, 56);
            to.r(true);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0946Jc(str, str2, str3, interfaceC0439Ef0, interfaceC0216Cb12, i, 5);
        }
    }

    public static final void g(String str, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-1631095821);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(6), C7363sb1.Y, to, 54);
            int i4 = to.P;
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC8582xT2.a(0.0f, 0, C0651Gg0.A, to, null);
            AbstractC2020Tk2.b(str, null, C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.M, to, i3 & 14, 1575936, 57338);
            to.r(true);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1706Qk0(str, interfaceC0216Cb12, i, 1);
        }
    }

    public static final void h(ArrayList arrayList, String str, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, String str3, String str4, boolean z, TO to, int i) {
        to.d0(-894314210);
        C9113zb1 c9113zb1 = C9113zb1.b;
        AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, null, AbstractC1416Np2.o(1236624591, to, new C8402wl0(arrayList, str, interfaceC0543Ff0, interfaceC0439Ef0, true, str4, str3, str2)), to, 12582912, 126);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8652xl0(arrayList, str, interfaceC0543Ff0, str2, interfaceC0439Ef0, (InterfaceC0216Cb1) c9113zb1, str3, str4, true, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(String str, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2) {
        int i3;
        String str3;
        int i4;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        int i5;
        String str4;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(1420021826);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i3 | 48;
        int i7 = i2 & 4;
        if (i7 != 0) {
            i6 = i3 | 432;
        } else if ((i & 896) == 0) {
            str3 = str2;
            i6 |= to.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i6 |= 3072;
            } else if ((i & 7168) == 0) {
                interfaceC0439Ef02 = interfaceC0439Ef0;
                i6 |= to.i(interfaceC0439Ef02) ? 2048 : 1024;
                i5 = i6;
                if ((i5 & 5851) == 1170 || !to.F()) {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    String str5 = i7 != 0 ? null : str3;
                    InterfaceC0439Ef0 interfaceC0439Ef04 = i4 != 0 ? null : interfaceC0439Ef02;
                    InterfaceC0216Cb1 q = androidx.compose.foundation.layout.a.q(d.d(c9113zb1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                    int i8 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, q);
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
                    YQ2.c(to, JO.f, b);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                        AbstractC4244g8.n(i8, to, i8, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    C6655pl2 c6655pl2 = AbstractC0547Fg0.s;
                    long j = C0651Gg0.j;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(str, AbstractC6832qT1.b(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), false, C7652tl0.S), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to, i5 & 14, 1572864, 65528);
                    to.b0(-754900716);
                    if (str5 != null && interfaceC0439Ef04 != null) {
                        AbstractC2020Tk2.b(str5, androidx.compose.foundation.layout.a.o(a.e(c9113zb1, false, null, new JL1(0), interfaceC0439Ef04, 3), 0.0f, 4, 1), C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.F, to, (i5 >> 6) & 14, 1572864, 65528);
                    }
                    to.r(false);
                    to.r(true);
                    str4 = str5;
                    interfaceC0439Ef03 = interfaceC0439Ef04;
                    interfaceC0216Cb12 = c9113zb1;
                } else {
                    to.V();
                    str4 = str3;
                    interfaceC0439Ef03 = interfaceC0439Ef02;
                    interfaceC0216Cb12 = interfaceC0216Cb1;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C1981Tb(str, interfaceC0216Cb12, str4, interfaceC0439Ef03, i, i2, 1);
                    return;
                }
                return;
            }
            interfaceC0439Ef02 = interfaceC0439Ef0;
            i5 = i6;
            if ((i5 & 5851) == 1170) {
            }
            C9113zb1 c9113zb12 = C9113zb1.b;
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            InterfaceC0216Cb1 q2 = androidx.compose.foundation.layout.a.q(d.d(c9113zb12, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i82 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, q2);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
            }
        }
        str3 = str2;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        interfaceC0439Ef02 = interfaceC0439Ef0;
        i5 = i6;
        if ((i5 & 5851) == 1170) {
        }
        C9113zb1 c9113zb122 = C9113zb1.b;
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        InterfaceC0216Cb1 q22 = androidx.compose.foundation.layout.a.q(d.d(c9113zb122, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
        C8803yM1 b22 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i822 = to.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h22 = CP0.h(to, q22);
        KO.f.getClass();
        C0995Jo0 c0995Jo022 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0108, code lost:
    
        if (defpackage.TX2.b(r69.Q(), java.lang.Integer.valueOf(r5)) == false) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(String str, String str2, boolean z, int i, GU0 gu0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, String str3, TO to, int i2) {
        int i3;
        C6060nO c6060nO;
        C2553Yo c2553Yo;
        C9113zb1 c9113zb1;
        C6060nO c6060nO2;
        C0995Jo0 c0995Jo0;
        boolean z2;
        TO to2;
        C6060nO c6060nO3;
        String str4;
        C0995Jo0 c0995Jo02;
        C6060nO c6060nO4;
        C0995Jo0 c0995Jo03;
        C6060nO c6060nO5;
        C9113zb1 c9113zb12;
        String valueOf;
        C0995Jo0 c0995Jo04;
        C6060nO c6060nO6;
        C9113zb1 c9113zb13;
        TO to3;
        boolean z3;
        boolean z4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        to.d0(-215375727);
        if ((i2 & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.g(str2) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= to.e(i) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= to.i(gu0) ? 16384 : 8192;
        }
        int i4 = i3 | 1769472;
        if ((29360128 & i2) == 0) {
            i4 |= to.i(interfaceC0439Ef02) ? 8388608 : 4194304;
        }
        if ((234881024 & i2) == 0) {
            i4 |= to.g(str3) ? 67108864 : 33554432;
        }
        int i5 = i4;
        if ((i5 & 191739611) == 38347922 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
            interfaceC0439Ef03 = interfaceC0439Ef0;
        } else {
            C9113zb1 c9113zb14 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb14, 1.0f);
            C2553Yo c2553Yo2 = C7363sb1.Y;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(12), c2553Yo2, to, 54);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
            KO.f.getClass();
            C0995Jo0 c0995Jo05 = JO.b;
            boolean z5 = to.a instanceof InterfaceC1693Qh;
            if (!z5) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo05);
            } else {
                to.o0();
            }
            C6060nO c6060nO7 = JO.f;
            YQ2.c(to, c6060nO7, b);
            C6060nO c6060nO8 = JO.e;
            YQ2.c(to, c6060nO8, n);
            C6060nO c6060nO9 = JO.g;
            if (to.O) {
                c6060nO = c6060nO8;
            } else {
                c6060nO = c6060nO8;
            }
            AbstractC4244g8.n(i6, to, i6, c6060nO9);
            C6060nO c6060nO10 = JO.d;
            YQ2.c(to, c6060nO10, h);
            to.b0(-951736185);
            if (interfaceC0439Ef02 != null) {
                L62 l62 = C7402sl0.a;
                c2553Yo = c2553Yo2;
                c6060nO3 = c6060nO;
                c9113zb1 = c9113zb14;
                c6060nO2 = c6060nO9;
                c0995Jo0 = c0995Jo05;
                z2 = z5;
                to2 = to;
                AbstractC5333kT2.e((C1854Rv0) C7402sl0.f.getValue(), str3, C0651Gg0.i, AbstractC0443Eg0.I0, AbstractC0443Eg0.J0, interfaceC0439Ef02, null, 0L, to, ((i5 >> 21) & 112) | 27648 | ((i5 >> 6) & 458752), 192);
            } else {
                c2553Yo = c2553Yo2;
                c9113zb1 = c9113zb14;
                c6060nO2 = c6060nO9;
                c0995Jo0 = c0995Jo05;
                z2 = z5;
                to2 = to;
                c6060nO3 = c6060nO;
            }
            to2.r(false);
            int i7 = 0;
            while (true) {
                if (i7 >= str.length()) {
                    str4 = "?";
                    break;
                }
                int codePointAt = str.codePointAt(i7);
                if (Character.isLetterOrDigit(codePointAt)) {
                    str4 = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                i7 += Character.charCount(codePointAt);
            }
            AbstractC4331gT2.b(str4, C0651Gg0.u, C0651Gg0.q, EnumC1290Mk0.Q, null, null, to, 3072, 48);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            float f = 2;
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(f), C7363sb1.a0, to2, 6);
            int i8 = to2.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, layoutWeightElement);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                c0995Jo02 = c0995Jo0;
                to2.m(c0995Jo02);
            } else {
                c0995Jo02 = c0995Jo0;
                to.o0();
            }
            YQ2.c(to2, c6060nO7, a);
            C6060nO c6060nO11 = c6060nO3;
            YQ2.c(to2, c6060nO11, n2);
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                c6060nO4 = c6060nO2;
                AbstractC4244g8.n(i8, to2, i8, c6060nO4);
            } else {
                c6060nO4 = c6060nO2;
            }
            YQ2.c(to2, c6060nO10, h2);
            String g = p13.g(R.string.toolsui_gz_title, to2);
            C6655pl2 c6655pl2 = AbstractC0547Fg0.l;
            long j = C0651Gg0.i;
            C9113zb1 c9113zb15 = c9113zb1;
            C0995Jo0 c0995Jo06 = c0995Jo02;
            C6060nO c6060nO12 = c6060nO4;
            AbstractC2020Tk2.b(g, AbstractC6832qT1.b(c9113zb15, false, C7652tl0.T), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c6655pl2, to, 0, 1575936, 57336);
            float f2 = 6;
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f2), c2553Yo, to2, 54);
            int i9 = to2.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to2, c9113zb15);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                c0995Jo03 = c0995Jo06;
                to2.m(c0995Jo03);
            } else {
                c0995Jo03 = c0995Jo06;
                to.o0();
            }
            YQ2.c(to2, c6060nO7, b2);
            YQ2.c(to2, c6060nO11, n3);
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                c6060nO5 = c6060nO12;
                AbstractC4244g8.n(i9, to2, i9, c6060nO5);
            } else {
                c6060nO5 = c6060nO12;
            }
            YQ2.c(to2, c6060nO10, h3);
            AbstractC8582xT2.a(0.0f, 0, z ? C0651Gg0.A : C0651Gg0.l, to, null);
            C6655pl2 c6655pl22 = AbstractC0547Fg0.M;
            long j2 = C0651Gg0.j;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            C6060nO c6060nO13 = c6060nO5;
            C0995Jo0 c0995Jo07 = c0995Jo03;
            AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), false), j2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c6655pl22, to, i5 & 14, 1575984, 55288);
            to.b0(-1096496396);
            if (str2 == null || AbstractC2396Xa2.p(str2)) {
                c9113zb12 = c9113zb15;
            } else {
                C6054nM1 b3 = AbstractC6304oM1.b(AbstractC0443Eg0.p);
                float f3 = 1;
                c9113zb12 = c9113zb15;
                AbstractC2020Tk2.b(str2, androidx.compose.foundation.layout.a.n(BX2.c(f3, C0651Gg0.h, a.b(c9113zb15, C0651Gg0.c, b3), b3).k(c9113zb15), f2, f3), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.R, to, (i5 >> 3) & 14, 1575936, 57336);
            }
            AbstractC8232w42.k(to, false, true, true);
            if (i <= 0) {
                valueOf = null;
            } else {
                valueOf = i > 99 ? "99+" : String.valueOf(i);
            }
            String g2 = p13.g(R.string.toolsui_gz_friends_cd, to);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i10 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            C9113zb1 c9113zb16 = c9113zb12;
            InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb16);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                c0995Jo04 = c0995Jo07;
                to.m(c0995Jo04);
            } else {
                c0995Jo04 = c0995Jo07;
                to.o0();
            }
            YQ2.c(to, c6060nO7, e);
            YQ2.c(to, c6060nO11, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                c6060nO6 = c6060nO13;
                AbstractC4244g8.n(i10, to, i10, c6060nO6);
            } else {
                c6060nO6 = c6060nO13;
            }
            YQ2.c(to, c6060nO10, h4);
            b bVar = b.a;
            C1914Sk0 c1914Sk0 = AbstractC2018Tk0.g;
            InterfaceC0216Cb1 l = d.l(c9113zb16, AbstractC0443Eg0.i);
            if (valueOf != null) {
                g2 = AbstractC3830eU.j(g2, ", ", valueOf);
            }
            C6060nO c6060nO14 = c6060nO6;
            C0995Jo0 c0995Jo08 = c0995Jo04;
            String str5 = valueOf;
            AbstractC8582xT2.e(gu0, c1914Sk0, l, false, false, null, g2, null, AbstractC4304gN.a, to, ((i5 >> 12) & 14) | 100688304, 168);
            to.b0(-1799375595);
            if (str5 != null) {
                InterfaceC0216Cb1 b4 = bVar.b(c9113zb16, C7363sb1.Q);
                float f4 = AbstractC0443Eg0.n;
                InterfaceC0216Cb1 j3 = androidx.compose.foundation.layout.a.j(b4, f4, -f4);
                float f5 = AbstractC0443Eg0.m;
                InterfaceC0216Cb1 a2 = AbstractC6832qT1.a(androidx.compose.foundation.layout.a.o(a.b(d.f(d.b(j3, f5, 0.0f, 2), f5), C0651Gg0.n, AbstractC6304oM1.b(f5 / f)), 5, 0.0f, 2), C7652tl0.U);
                I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                int i11 = to.P;
                InterfaceC3431ct1 n5 = to.n();
                InterfaceC0216Cb1 h5 = CP0.h(to, a2);
                if (!z2) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo08);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO7, e2);
                YQ2.c(to, c6060nO11, n5);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                    AbstractC4244g8.n(i11, to, i11, c6060nO14);
                }
                YQ2.c(to, c6060nO10, h5);
                c9113zb13 = c9113zb16;
                AbstractC2020Tk2.b(str5, null, C0651Gg0.p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC8082vT2.n(AbstractC0547Fg0.Q, to), to, 0, 3072, 57338);
                to3 = to;
                z3 = true;
                to3.r(true);
                z4 = false;
            } else {
                c9113zb13 = c9113zb16;
                to3 = to;
                z3 = true;
                z4 = false;
            }
            AbstractC8232w42.k(to3, z4, z3, z3);
            interfaceC0216Cb12 = c9113zb13;
            interfaceC0439Ef03 = null;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4902il0(str, str2, z, i, gu0, interfaceC0216Cb12, interfaceC0439Ef03, interfaceC0439Ef02, str3, i2);
        }
    }

    public static final String o(String str, JSONObject jSONObject) {
        return (!jSONObject.has(str) || jSONObject.isNull(str)) ? "" : jSONObject.optString(str, "");
    }

    public static C3756eB1 p(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Double d = ((C3506dB1) next).d;
            if (d != null && d.doubleValue() > 0.0d) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Double d2 = ((C3506dB1) next2).d;
            if (d2 == null || d2.doubleValue() <= 0.0d) {
                arrayList3.add(next2);
            }
        }
        Iterator it3 = arrayList2.iterator();
        double d3 = 0.0d;
        while (it3.hasNext()) {
            C3506dB1 c3506dB1 = (C3506dB1) it3.next();
            d3 += c3506dB1.b * c3506dB1.c;
        }
        Iterator it4 = arrayList2.iterator();
        double d4 = 0.0d;
        while (it4.hasNext()) {
            C3506dB1 c3506dB12 = (C3506dB1) it4.next();
            double d5 = c3506dB12.b;
            Double d6 = c3506dB12.d;
            d4 += d5 * (d6 != null ? d6.doubleValue() : 0.0d);
        }
        Double d7 = null;
        if (!arrayList2.isEmpty() && d3 != 0.0d) {
            d7 = Double.valueOf(((d4 - d3) / d3) * 100.0d);
        }
        Double d8 = d7;
        ArrayList arrayList4 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            arrayList4.add(((C3506dB1) it5.next()).a);
        }
        ArrayList arrayList5 = new ArrayList(UK.t(arrayList3, 10));
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            arrayList5.add(((C3506dB1) it6.next()).a);
        }
        Iterator it7 = arrayList3.iterator();
        double d9 = 0.0d;
        while (it7.hasNext()) {
            C3506dB1 c3506dB13 = (C3506dB1) it7.next();
            d9 += c3506dB13.b * c3506dB13.c;
        }
        return new C3756eB1(d3, d4, d8, arrayList4, arrayList5, d9);
    }

    public InterfaceC1469Od k(Context context, Looper looper, C6402ol c6402ol, Object obj, InterfaceC0351Dj0 interfaceC0351Dj0, InterfaceC0455Ej0 interfaceC0455Ej0) {
        switch (this.a) {
            case 0:
                c6402ol.getClass();
                Integer num = (Integer) c6402ol.Q;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", (Account) c6402ol.N);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new RY1(context, looper, c6402ol, bundle, interfaceC0351Dj0, interfaceC0455Ej0);
            case 1:
                AbstractC8232w42.l(obj);
                throw null;
            default:
                return n(context, looper, c6402ol, obj, interfaceC0351Dj0, interfaceC0455Ej0);
        }
    }

    public InterfaceC1469Od l(Context context, Looper looper, C6402ol c6402ol, Object obj, InterfaceC0351Dj0 interfaceC0351Dj0, InterfaceC0455Ej0 interfaceC0455Ej0) {
        switch (this.a) {
            case 2:
                return new WH2(context, looper, c6402ol, (C0237Cg2) obj, interfaceC0351Dj0, interfaceC0455Ej0);
            case 3:
                return new com.google.android.gms.common.internal.a(context, looper, 308, c6402ol, interfaceC0351Dj0, interfaceC0455Ej0);
            default:
                return m(context, looper, c6402ol, obj, interfaceC0351Dj0, interfaceC0455Ej0);
        }
    }

    public final InterfaceC1469Od m(Context context, Looper looper, C6402ol c6402ol, Object obj, InterfaceC0351Dj0 interfaceC0351Dj0, InterfaceC0455Ej0 interfaceC0455Ej0) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public final InterfaceC1469Od n(Context context, Looper looper, C6402ol c6402ol, Object obj, InterfaceC0351Dj0 interfaceC0351Dj0, InterfaceC0455Ej0 interfaceC0455Ej0) {
        return l(context, looper, c6402ol, obj, interfaceC0351Dj0, interfaceC0455Ej0);
    }
}
