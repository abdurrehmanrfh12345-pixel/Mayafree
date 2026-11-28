package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* renamed from: Kh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1073Kh2 {
    public static final C0341Dg2 a = new C0341Dg2(0, "", H30.N);

    public static final void a(int i, TO to) {
        to.d0(884008153);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = a.m(d.c, 20);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.e, C7363sb1.a0, to, 6);
            int i2 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.b("maya@termux:~ $ _", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.x, AbstractC1280Mh2.f, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 6, 0, 65534);
            AbstractC2020Tk2.b(IB0.h(c9113zb1, 14, to, R.string.toolsui_term_empty_title, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.D, AbstractC1280Mh2.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
            AbstractC2020Tk2.b(IB0.h(c9113zb1, 6, to, R.string.toolsui_term_empty_body, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.E, AbstractC1280Mh2.e, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 16);
        }
    }

    public static final void b(String str, Integer num, Long l, TO to, int i) {
        int i2;
        boolean z;
        to.d0(1776317903);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(num) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(l) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            String d = l != null ? IZ2.d(l.longValue()) : null;
            if (d == null) {
                d = "";
            }
            if (str.equals("done")) {
                to.b0(-1020197513);
                if (num != null && num.intValue() == 0) {
                    to.b0(-1561340638);
                    AbstractC2020Tk2.b(AbstractC5894mj.s("✓ ", p13.h(R.string.toolsui_term_done, new Object[]{d}, to)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.D, AbstractC1280Mh2.h, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
                    z = false;
                    to.r(false);
                } else {
                    to.b0(-1561188459);
                    AbstractC2020Tk2.b(AbstractC5894mj.s("✗ ", p13.h(R.string.toolsui_term_exit, new Object[]{String.valueOf(num != null ? num.intValue() : -1), d}, to)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.D, AbstractC1280Mh2.i, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
                    z = false;
                    to.r(false);
                }
                to.r(z);
            } else if (str.equals("stopped")) {
                to.b0(-1020184474);
                AbstractC2020Tk2.b(AbstractC5894mj.s("■ ", p13.h(R.string.toolsui_term_stopped, new Object[]{String.valueOf(num != null ? num.intValue() : -1)}, to)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.D, AbstractC1280Mh2.j, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
                to.r(false);
            } else {
                to.b0(-1020178139);
                AbstractC2020Tk2.b(AbstractC5894mj.s("? ", p13.g(R.string.toolsui_term_lost, to)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.D, AbstractC1280Mh2.e, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
                to.r(false);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(str, num, l, i, 20);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0113, code lost:
    
        if (defpackage.TX2.b(r50.Q(), java.lang.Integer.valueOf(r2)) == false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(JF0 jf0, int i, C1727Qp1 c1727Qp1, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i2) {
        C6060nO c6060nO;
        TO to2;
        boolean z;
        to.d0(19213674);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(-1821740592);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.TRUE, C7562tO2.d0);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        to.r(false);
        to.b0(-1821730559);
        int i3 = (i2 & 14) ^ 6;
        boolean z2 = (i3 > 4 && to.g(jf0)) || (i2 & 6) == 4;
        Object Q3 = to.Q();
        if (z2 || Q3 == c0767Hj0) {
            Q3 = new C7138rh2(jf0, interfaceC1367Nd1, null);
            to.l0(Q3);
        }
        to.r(false);
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q3, jf0);
        Integer valueOf = Integer.valueOf(i);
        Boolean bool = (Boolean) interfaceC1367Nd1.getValue();
        bool.booleanValue();
        to.b0(-1821722655);
        boolean z3 = ((i3 > 4 && to.g(jf0)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && to.e(i)) || (i2 & 48) == 32);
        Object Q4 = to.Q();
        if (z3 || Q4 == c0767Hj0) {
            Q4 = new C7388sh2(i, jf0, interfaceC1367Nd1, null);
            to.l0(Q4);
        }
        to.r(false);
        AbstractC6793qJ2.g(valueOf, c1727Qp1, bool, (InterfaceC0959Jf0) Q4, to);
        C9113zb1 c9113zb1 = C9113zb1.b;
        FillElement fillElement = d.c;
        I61 e = AbstractC5426kr.e(C7363sb1.O, false);
        int i4 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, fillElement);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z4 = to.a instanceof InterfaceC1693Qh;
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
        C6060nO c6060nO2 = JO.f;
        YQ2.c(to, c6060nO2, e);
        C6060nO c6060nO3 = JO.e;
        YQ2.c(to, c6060nO3, n);
        C6060nO c6060nO4 = JO.g;
        if (to.O) {
            c6060nO = c6060nO3;
        } else {
            c6060nO = c6060nO3;
        }
        AbstractC4244g8.n(i4, to, i4, c6060nO4);
        C6060nO c6060nO5 = JO.d;
        YQ2.c(to, c6060nO5, h);
        b bVar = b.a;
        float f = 12;
        float f2 = 8;
        C6060nO c6060nO6 = c6060nO;
        TY2.a(fillElement, jf0, new C9169zp1(f, f2, f, 64), false, null, null, null, false, interfaceC0543Ff0, to, ((i2 << 3) & 112) | 6 | ((i2 << 15) & 234881024), 248);
        to.b0(1886657527);
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue() || i <= 0) {
            to2 = to;
            z = true;
        } else {
            float f3 = 14;
            z = true;
            InterfaceC0216Cb1 n2 = a.n(androidx.compose.foundation.a.e(BX2.c(1, AbstractC1280Mh2.c, androidx.compose.foundation.a.b(LZ2.f(a.q(bVar.b(c9113zb1, C7363sb1.V), 0.0f, 0.0f, 0.0f, f3, 7), AbstractC6304oM1.a()), AbstractC1280Mh2.b, PO2.a), AbstractC6304oM1.a()), false, null, null, new C7738u60((AS) interfaceC7329sT, interfaceC1367Nd1, jf0, i, 2), 7), f3, f2);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, n2);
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
            YQ2.c(to, c6060nO2, b);
            YQ2.c(to, c6060nO6, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO4);
            }
            YQ2.c(to, c6060nO5, h2);
            C1854Rv0 c1854Rv0 = AbstractC7352sY2.b;
            if (c1854Rv0 == null) {
                C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.KeyboardDoubleArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i6 = AbstractC8936yt2.a;
                long j = ZK.b;
                L62 l62 = new L62(j);
                C0622Fz d = AbstractC5894mj.d(17.29f, 5.71f, 17.29f, 5.71f);
                d.g(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                d.j(12.0f, 9.58f);
                d.j(8.11f, 5.7f);
                d.g(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                d.k(0.0f, 0.0f);
                d.g(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                d.k(4.59f, 4.59f);
                d.g(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                d.k(4.59f, -4.59f);
                d.f(17.68f, 6.73f, 17.68f, 6.1f, 17.29f, 5.71f);
                d.e();
                C1750Qv0.a(c1750Qv0, d.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                L62 l622 = new L62(j);
                C0622Fz d2 = AbstractC5894mj.d(17.29f, 12.3f, 17.29f, 12.3f);
                d2.g(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                d2.j(12.0f, 16.17f);
                d2.k(-3.88f, -3.88f);
                d2.g(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                d2.k(0.0f, 0.0f);
                d2.g(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                d2.k(4.59f, 4.59f);
                d2.g(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                d2.k(4.59f, -4.59f);
                d2.f(17.68f, 13.32f, 17.68f, 12.69f, 17.29f, 12.3f);
                d2.e();
                C1750Qv0.a(c1750Qv0, d2.a, "", l622, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c1854Rv0 = c1750Qv0.b();
                AbstractC7352sY2.b = c1854Rv0;
            }
            long j2 = AbstractC1280Mh2.d;
            AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 16), j2, to, 432, 0);
            AbstractC8216w03.a(to, d.p(c9113zb1, 6));
            to2 = to;
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_jump, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.C, j2, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
            to2.r(true);
        }
        C5276kF1 f4 = AbstractC4244g8.f(to2, false, z);
        if (f4 != null) {
            f4.d = new C1249Ma(jf0, i, c1727Qp1, interfaceC0543Ff0, i2, 9);
        }
    }

    public static final void d(C1854Rv0 c1854Rv0, String str, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-368681720);
        if ((i & 14) == 0) {
            i2 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 e = androidx.compose.foundation.a.e(LZ2.f(d.l(c9113zb1, 40), AbstractC6304oM1.a), false, null, null, interfaceC0439Ef0, 7);
            to.b0(1466953469);
            boolean z = (i2 & 112) == 32;
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new K22(str, 8);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 b = AbstractC6832qT1.b(e, false, (InterfaceC0543Ff0) Q);
            I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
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
            YQ2.c(to, JO.f, e2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 20), AbstractC1280Mh2.d, to, (i2 & 14) | 432, 0);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2475Xu1(c1854Rv0, str, interfaceC0439Ef0, i, 1);
        }
    }

    public static final void e(C6655pl2 c6655pl2, TO to, int i, int i2) {
        C6655pl2 c6655pl22;
        int i3;
        int i4;
        to.d0(1543840679);
        if ((i & 14) == 0) {
            if ((i2 & 1) == 0) {
                c6655pl22 = c6655pl2;
                if (to.g(c6655pl22)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            } else {
                c6655pl22 = c6655pl2;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            c6655pl22 = c6655pl2;
            i3 = i;
        }
        if ((i3 & 11) == 2 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
                int i5 = i2 & 1;
            } else if ((i2 & 1) != 0) {
                c6655pl22 = AbstractC1280Mh2.D;
            }
            C6655pl2 c6655pl23 = c6655pl22;
            to.s();
            C2945ax0 a2 = BX2.a(BX2.e(0, to, "live"), 1.0f, 0.25f, AbstractC4833iT2.m(AbstractC4833iT2.q(700, 0, AbstractC5473l20.d, 2), 2, 4), "liveDot", to, 29112, 0);
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            InterfaceC0216Cb1 l = d.l(c9113zb1, 9);
            to.b0(2101721187);
            boolean g = to.g(a2);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new DX(a2, 5);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 f = LZ2.f(androidx.compose.ui.graphics.a.a(l, (InterfaceC0543Ff0) Q), AbstractC6304oM1.a);
            long j = AbstractC1280Mh2.k;
            AbstractC5426kr.a(androidx.compose.foundation.a.b(f, j, PO2.a), to, 0);
            AbstractC8216w03.a(to, d.p(c9113zb1, 6));
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_live, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(c6655pl23, j, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
            to.r(true);
            c6655pl22 = c6655pl23;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8492x70(c6655pl22, i, i2, 2);
        }
    }

    public static final void f(int i, TO to, String str) {
        int i2;
        to.d0(-1036486341);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            AbstractC2020Tk2.b("# ".concat(str), a.o(C9113zb1.b, 0.0f, 2, 1), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.C, AbstractC1280Mh2.l, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 48, 0, 65532);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 12);
        }
    }

    public static final void g(boolean z, XX1 xx1, TO to, int i) {
        int i2;
        boolean z2;
        int i3;
        TO to2;
        to.d0(1612014273);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(xx1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
            i3 = i;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.b(d.d(c9113zb1, 1.0f), AbstractC1280Mh2.b, PO2.a), 14, 10);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i4 = to.P;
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
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.b(p13.g(z ? R.string.toolsui_term_off_user : R.string.toolsui_term_off_server, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC1280Mh2.E, to, 0, 0, 65534);
            to.b0(1234823400);
            if (z) {
                z2 = false;
                i3 = i;
                to2 = to;
                j(IB0.h(c9113zb1, 8, to, R.string.toolsui_term_turn_on, to), AbstractC1280Mh2.f, xx1, to, (i2 << 3) & 896);
            } else {
                z2 = false;
                i3 = i;
                to2 = to;
            }
            to2.r(z2);
            to2.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new E4(z, xx1, i3, 4);
        }
    }

    public static final void h(String str, List list, C6655pl2 c6655pl2, Integer num, boolean z, Integer num2, TO to, int i, int i2) {
        C6060nO c6060nO;
        C6060nO c6060nO2;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        C2449Xo c2449Xo;
        C3841eW2 c3841eW2;
        C6060nO c6060nO3;
        C9113zb1 c9113zb1;
        Integer num3;
        C6060nO c6060nO4;
        boolean z2;
        Throwable th;
        to.d0(-2017461289);
        Integer num4 = (i2 & 8) != 0 ? null : num;
        boolean z3 = (i2 & 16) != 0 ? false : z;
        Integer num5 = (i2 & 32) != 0 ? null : num2;
        String R = SK.R(list, "\n", null, null, null, 62);
        to.b0(188209310);
        boolean g = to.g(R);
        Object Q = to.Q();
        Object obj = OO.a;
        if (g || Q == obj) {
            Q = AbstractC5717m03.i(z3 ? 0 : R.length());
            to.l0(Q);
        }
        C2663Zp1 c2663Zp1 = (C2663Zp1) Q;
        to.r(false);
        to.b0(188211959);
        if (num5 == null && z3) {
            to.b0(188213844);
            boolean g2 = to.g(c2663Zp1) | to.g(R);
            Object Q2 = to.Q();
            if (g2 || Q2 == obj) {
                Q2 = new C7888uh2(R, c2663Zp1, null);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, R);
        }
        to.r(false);
        List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.p0(num5 != null ? num5.intValue() : c2663Zp1.h(), R), new char[]{'\n'}, 0, 6);
        C9113zb1 c9113zb12 = C9113zb1.b;
        InterfaceC0216Cb1 q = a.q(c9113zb12, 0.0f, 10, 0.0f, 2, 5);
        C3841eW2 c3841eW22 = AbstractC3385ci.c;
        C2449Xo c2449Xo2 = C7363sb1.a0;
        C7547tL a2 = AbstractC7047rL.a(c3841eW22, c2449Xo2, to, 0);
        int i3 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, q);
        KO.f.getClass();
        InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
        boolean z4 = to.a instanceof InterfaceC1693Qh;
        if (!z4) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(interfaceC0439Ef02);
        } else {
            to.o0();
        }
        C6060nO c6060nO5 = JO.f;
        YQ2.c(to, c6060nO5, a2);
        C6060nO c6060nO6 = JO.e;
        YQ2.c(to, c6060nO6, n);
        C6060nO c6060nO7 = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
            AbstractC4244g8.n(i3, to, i3, c6060nO7);
        }
        C6060nO c6060nO8 = JO.d;
        YQ2.c(to, c6060nO8, h);
        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 48);
        int i4 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb12);
        if (!z4) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(interfaceC0439Ef02);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO5, b);
        YQ2.c(to, c6060nO6, n2);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
            AbstractC4244g8.n(i4, to, i4, c6060nO7);
        }
        YQ2.c(to, c6060nO8, h2);
        to.b0(-107522236);
        if (num4 != null) {
            List list2 = AbstractC1280Mh2.m;
            int intValue = num4.intValue() - 1;
            int size = list2.size();
            int i5 = intValue % size;
            long j = ((ZK) list2.get(i5 + (size & (((i5 ^ size) & ((-i5) | i5)) >> 31)))).a;
            float f = 4;
            interfaceC0439Ef0 = interfaceC0439Ef02;
            c2449Xo = c2449Xo2;
            c3841eW2 = c3841eW22;
            c6060nO3 = c6060nO5;
            num3 = num4;
            c6060nO4 = c6060nO8;
            th = null;
            c6060nO2 = c6060nO7;
            c6060nO = c6060nO6;
            z2 = z4;
            AbstractC2020Tk2.b("#" + num4, a.o(androidx.compose.foundation.a.b(LZ2.f(c9113zb12, AbstractC6304oM1.b(f)), j, PO2.a), f, 0.0f, 2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(c6655pl2, AbstractC1280Mh2.a, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65532);
            c9113zb1 = c9113zb12;
            AbstractC8216w03.a(to, d.p(c9113zb1, (float) 6));
        } else {
            c6060nO = c6060nO6;
            c6060nO2 = c6060nO7;
            interfaceC0439Ef0 = interfaceC0439Ef02;
            c2449Xo = c2449Xo2;
            c3841eW2 = c3841eW22;
            c6060nO3 = c6060nO5;
            c9113zb1 = c9113zb12;
            num3 = num4;
            c6060nO4 = c6060nO8;
            z2 = z4;
            th = null;
        }
        boolean z5 = false;
        to.r(false);
        C7547tL a3 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
        int i6 = to.P;
        InterfaceC3431ct1 n3 = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
        if (!z2) {
            AbstractC7216s03.c();
            throw th;
        }
        to.f0();
        if (to.O) {
            to.m(interfaceC0439Ef0);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO3, a3);
        YQ2.c(to, c6060nO, n3);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
            AbstractC4244g8.n(i6, to, i6, c6060nO2);
        }
        YQ2.c(to, c6060nO4, h3);
        to.b0(-1365447947);
        int i7 = 0;
        for (Object obj2 : d0) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                TK.s();
                throw th;
            }
            String str2 = (String) obj2;
            if (i7 == 0) {
                to.b0(-888550927);
                C8619xd c8619xd = new C8619xd();
                long j2 = AbstractC1280Mh2.f;
                c8619xd.e(new C7494t72(j2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                c8619xd.c(AbstractC1564Pa2.l0(str, ':', str));
                c8619xd.d();
                c8619xd.e(new C7494t72(AbstractC1280Mh2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                c8619xd.c(":");
                c8619xd.d();
                c8619xd.e(new C7494t72(AbstractC1280Mh2.g, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                c8619xd.c(AbstractC1564Pa2.u0(AbstractC1564Pa2.Z(AbstractC1564Pa2.h0(str, ':', str), "$")).toString());
                c8619xd.d();
                c8619xd.e(new C7494t72(j2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                c8619xd.c(" $ ");
                c8619xd.d();
                c8619xd.c(str2);
                AbstractC2020Tk2.c(c8619xd.f(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c6655pl2, to, 0, (i << 15) & 29360128, 131070);
                z5 = false;
                to.r(false);
            } else {
                to.b0(-888452161);
                AbstractC2020Tk2.b("> " + str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(c6655pl2, AbstractC1280Mh2.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
                z5 = false;
                to.r(false);
            }
            i7 = i8;
        }
        to.r(z5);
        to.r(true);
        to.r(true);
        to.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4368gd(str, list, c6655pl2, num3, z3, num5, i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(EnumC2883ah2 enumC2883ah2, C9138zh2 c9138zh2, C9138zh2 c9138zh22, TO to, int i) {
        int i2;
        C5276kF1 v;
        to.d0(1662342222);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC2883ah2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c9138zh2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c9138zh22) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) != 146 || !to.F()) {
            switch (enumC2883ah2.ordinal()) {
                case 0:
                case 6:
                case 7:
                    to.b0(-986497036);
                    j(AbstractC5894mj.s("■ ", p13.g(R.string.toolsui_term_stop, to)), AbstractC1280Mh2.i, c9138zh2, to, (i2 << 3) & 896);
                    to.r(false);
                    break;
                case 1:
                case 4:
                    to.b0(-986513300);
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_stopping, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC1280Mh2.C, to, 0, 0, 65534);
                    to.r(false);
                    break;
                case 2:
                case 5:
                    to.b0(-986508051);
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_stop_sent, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC1280Mh2.C, to, 0, 0, 65534);
                    to.r(false);
                    break;
                case 3:
                    to.b0(-986503473);
                    j(p13.g(R.string.toolsui_term_force, to), AbstractC1280Mh2.i, c9138zh22, to, i2 & 896);
                    to.r(false);
                    break;
                default:
                    to.b0(-516545561);
                    to.r(false);
                    break;
            }
            v = to.v();
            if (v == null) {
                v.d = new C3835eV0((Object) enumC2883ah2, (InterfaceC0439Ef0) c9138zh2, (InterfaceC0751Hf0) c9138zh22, i, 22);
                return;
            }
            return;
        }
        to.V();
        v = to.v();
        if (v == null) {
        }
    }

    public static final void j(String str, long j, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-131534894);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C6655pl2 a2 = C6655pl2.a(AbstractC1280Mh2.D, j, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            float f = 6;
            InterfaceC0216Cb1 e = androidx.compose.foundation.a.e(BX2.c(1, ZK.b(0.7f, j), LZ2.f(C9113zb1.b, AbstractC6304oM1.b(f)), AbstractC6304oM1.b(f)), false, null, null, interfaceC0439Ef0, 7);
            to.b0(1695011932);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new K22(str, 9);
                to.l0(Q);
            }
            to.r(false);
            AbstractC2020Tk2.b(str, a.n(AbstractC6832qT1.b(e, false, (InterfaceC0543Ff0) Q), 12, 7), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a2, to, i4, 0, 65532);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new W31(str, j, interfaceC0439Ef0, i, 2);
        }
    }

    public static final void k(C0341Dg2 c0341Dg2, C6655pl2 c6655pl2, boolean z, TO to, int i) {
        Object obj;
        long j;
        long j2;
        to.d0(24645860);
        to.b0(161319426);
        boolean g = to.g(c0341Dg2);
        Object Q = to.Q();
        Object obj2 = OO.a;
        int i2 = 0;
        if (g || Q == obj2) {
            List<C0653Gg2> list = c0341Dg2.b;
            boolean isEmpty = list.isEmpty();
            String str = c0341Dg2.a;
            if (isEmpty) {
                Q = new C9119zd(6, str, null);
                obj = obj2;
            } else {
                C8619xd c8619xd = new C8619xd();
                c8619xd.c(str);
                int length = str.length();
                for (C0653Gg2 c0653Gg2 : list) {
                    int l = BU2.l(c0653Gg2.a, i2, length);
                    int l2 = BU2.l(c0653Gg2.b, l, length);
                    if (l2 > l) {
                        C0757Hg2 c0757Hg2 = c0653Gg2.c;
                        int i3 = c0757Hg2.a;
                        long b = i3 == 0 ? ZK.h : AbstractC5216k03.b(i3);
                        int i4 = c0757Hg2.b;
                        int i5 = length;
                        long b2 = i4 == 0 ? ZK.h : AbstractC5216k03.b(i4);
                        Object obj3 = obj2;
                        if (c0757Hg2.g) {
                            long j3 = ZK.h;
                            if (ZK.c(b, j3)) {
                                b = AbstractC1280Mh2.d;
                            }
                            if (ZK.c(b2, j3)) {
                                b2 = AbstractC1280Mh2.a;
                            }
                            j = b;
                            b = b2;
                        } else {
                            j = b2;
                        }
                        if (c0757Hg2.d) {
                            if (ZK.c(b, ZK.h)) {
                                b = AbstractC1280Mh2.d;
                            }
                            j2 = ZK.b(0.62f, b);
                        } else {
                            j2 = b;
                        }
                        c8619xd.a(new C7494t72(j2, 0L, c0757Hg2.c ? C3370ce0.U : null, c0757Hg2.e ? new C2510Yd0(1) : null, null, null, null, 0L, null, null, null, j, c0757Hg2.f ? C2224Vj2.c : null, null, 59378), l, l2);
                        obj2 = obj3;
                        length = i5;
                        i2 = 0;
                    }
                }
                obj = obj2;
                Q = c8619xd.f();
            }
            to.l0(Q);
        } else {
            obj = obj2;
        }
        C9119zd c9119zd = (C9119zd) Q;
        to.r(false);
        to.b0(161320726);
        if (!z) {
            AbstractC2020Tk2.c(c9119zd, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, true, 0, 0, null, null, c6655pl2, to, 0, ((i << 18) & 29360128) | 384, 126974);
            to.r(false);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C8138vh2(c0341Dg2, c6655pl2, z, i, 0);
                return;
            }
            return;
        }
        to.r(false);
        C3696dx0 e = BX2.e(0, to, "cursor");
        C8155vm c8155vm = new C8155vm(6);
        c8155vm.a = 1060;
        c8155vm.a(0, Float.valueOf(1.0f));
        c8155vm.a(529, Float.valueOf(1.0f));
        c8155vm.a(530, Float.valueOf(0.0f));
        c8155vm.a(1059, Float.valueOf(0.0f));
        C2945ax0 a2 = BX2.a(e, 1.0f, 1.0f, AbstractC4833iT2.m(new C7012rC0(c8155vm), 0, 6), "cursorBlink", to, 29112, 0);
        C2553Yo c2553Yo = C7363sb1.Z;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
        int i6 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
        YQ2.c(to, JO.f, b3);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
            AbstractC4244g8.n(i6, to, i6, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        Object obj4 = obj;
        AbstractC2020Tk2.c(c9119zd, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), false), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, true, 0, 0, null, null, c6655pl2, to, 0, ((i << 18) & 29360128) | 384, 126972);
        C6655pl2 a3 = C6655pl2.a(c6655pl2, AbstractC1280Mh2.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
        to.b0(1497653644);
        boolean g2 = to.g(a2);
        Object Q2 = to.Q();
        if (g2 || Q2 == obj4) {
            Q2 = new DX(a2, 6);
            to.l0(Q2);
        }
        to.r(false);
        AbstractC2020Tk2.b("█", androidx.compose.ui.graphics.a.a(c9113zb1, (InterfaceC0543Ff0) Q2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a3, to, 6, 0, 65532);
        to.r(true);
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C8138vh2(c0341Dg2, c6655pl2, z, i, 1);
        }
    }

    public static final void l(boolean z, EnumC1104Kp1 enumC1104Kp1, InterfaceC0439Ef0 interfaceC0439Ef0, C6614pb1 c6614pb1, TO to, int i) {
        int i2;
        to.d0(1176972257);
        if ((i & 14) == 0) {
            i2 = i | (to.h(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(enumC1104Kp1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(c6614pb1) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 6;
            InterfaceC0216Cb1 p = a.p(androidx.compose.foundation.a.b(d.d(c9113zb1, 1.0f), AbstractC1280Mh2.b, PO2.a), 14, f, f, f);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i4 = to.P;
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1854Rv0 y0 = M03.y0();
            long j = AbstractC1280Mh2.f;
            AbstractC0699Gs0.a(y0, null, d.l(c9113zb1, 18), j, to, 432, 0);
            float f2 = 8;
            AbstractC8216w03.a(to, d.p(c9113zb1, f2));
            C6655pl2 a2 = C6655pl2.a(AbstractC1280Mh2.D, j, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b("maya@termux", new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a2, to, 6, 0, 65532);
            to.b0(1319829246);
            if (z) {
                e(null, to, 0, 1);
                AbstractC8216w03.a(to, d.p(c9113zb1, f2));
            }
            to.r(false);
            EnumC1104Kp1 enumC1104Kp12 = EnumC1104Kp1.N;
            d(enumC1104Kp1 == enumC1104Kp12 ? M03.P() : M03.y0(), p13.g(enumC1104Kp1 == enumC1104Kp12 ? R.string.toolsui_term_history : R.string.toolsui_term_back_live, to), interfaceC0439Ef0, to, i3 & 896);
            C1854Rv0 c1854Rv0 = AbstractC8324wR2.a;
            if (c1854Rv0 == null) {
                C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Fullscreen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i5 = AbstractC8936yt2.a;
                L62 l62 = new L62(ZK.b);
                C0622Fz a3 = AbstractC6454oy.a(6.0f, 14.0f);
                a3.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                a3.r(3.0f);
                a3.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                a3.i(3.0f);
                a3.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                a3.n(-0.45f, -1.0f, -1.0f, -1.0f);
                a3.j(7.0f, 17.0f);
                a3.r(-2.0f);
                a3.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                a3.e();
                a3.l(6.0f, 10.0f);
                a3.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                a3.j(7.0f, 7.0f);
                a3.i(2.0f);
                a3.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                a3.n(-0.45f, -1.0f, -1.0f, -1.0f);
                a3.j(6.0f, 5.0f);
                a3.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                a3.r(3.0f);
                a3.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                a3.e();
                a3.l(17.0f, 17.0f);
                a3.i(-2.0f);
                a3.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                a3.n(0.45f, 1.0f, 1.0f, 1.0f);
                a3.i(3.0f);
                a3.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                a3.r(-3.0f);
                a3.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                a3.n(-1.0f, 0.45f, -1.0f, 1.0f);
                a3.r(2.0f);
                a3.e();
                a3.l(14.0f, 6.0f);
                a3.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                a3.i(2.0f);
                a3.r(2.0f);
                a3.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                a3.n(1.0f, -0.45f, 1.0f, -1.0f);
                a3.j(19.0f, 6.0f);
                a3.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                a3.i(-3.0f);
                a3.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                a3.e();
                C1750Qv0.a(c1750Qv0, a3.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c1854Rv0 = c1750Qv0.b();
                AbstractC8324wR2.a = c1854Rv0;
            }
            d(c1854Rv0, p13.g(R.string.toolsui_term_reel, to), c6614pb1, to, (i3 >> 3) & 896);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(z, enumC1104Kp1, interfaceC0439Ef0, c6614pb1, i, 10);
        }
    }

    public static final void m(List list, List list2, boolean z, JF0 jf0, TO to, int i) {
        C1727Qp1 c1727Qp1;
        JF0 jf02;
        int i2;
        to.d0(-1043045827);
        JF0 a2 = KF0.a(to);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        C6655pl2 c6655pl2 = z ? AbstractC1280Mh2.B : AbstractC1280Mh2.x;
        to.b0(-1609388197);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = new HashMap();
            to.l0(Q);
        }
        HashMap hashMap = (HashMap) Q;
        to.r(false);
        to.b0(-1609386448);
        boolean g = to.g(list) | to.g(list2);
        Object Q2 = to.Q();
        if (g || Q2 == c0767Hj0) {
            ArrayList arrayList = new ArrayList(UK.t(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new X40((C3134bh2) it.next()));
            }
            ArrayList arrayList2 = new ArrayList(UK.t(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new Y40((C2524Yg2) it2.next()));
            }
            Q2 = SK.k0(SK.d0(arrayList2, arrayList), new Z52(8));
            to.l0(Q2);
        }
        List<Z40> list3 = (List) Q2;
        to.r(false);
        int e = CP0.e(UK.t(list, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        Iterator it3 = list.iterator();
        while (true) {
            boolean z2 = true;
            if (!it3.hasNext()) {
                break;
            }
            C3134bh2 c3134bh2 = (C3134bh2) it3.next();
            Integer valueOf = Integer.valueOf(c3134bh2.a);
            Object obj = hashMap.get(valueOf);
            Iterator it4 = it3;
            long j = c3134bh2.g;
            Object obj2 = obj;
            if (obj == null) {
                Long valueOf2 = Long.valueOf(j);
                hashMap.put(valueOf, valueOf2);
                obj2 = valueOf2;
            }
            long longValue = ((Number) obj2).longValue();
            Iterator it5 = c3134bh2.c.iterator();
            int i3 = 0;
            while (it5.hasNext()) {
                i3 = ((String) it5.next()).length() + 1 + i3;
            }
            Integer valueOf3 = Integer.valueOf(c3134bh2.a);
            if (longValue < 1500) {
                List list4 = WJ0.a;
                if (j < BU2.i((i3 < 0 ? 0 : i3) * 28, 1500L)) {
                    linkedHashMap.put(valueOf3, Boolean.valueOf(z2));
                    it3 = it4;
                }
            }
            z2 = false;
            linkedHashMap.put(valueOf3, Boolean.valueOf(z2));
            it3 = it4;
        }
        int i4 = 0;
        for (Z40 z40 : list3) {
            if (z40 instanceof X40) {
                C3134bh2 c3134bh22 = ((X40) z40).b;
                i2 = 2;
                if (TX2.b(linkedHashMap.get(Integer.valueOf(c3134bh22.a)), Boolean.TRUE)) {
                    jf02 = a2;
                } else {
                    int size = c3134bh22.m.size() + 2;
                    C0549Fg2 c0549Fg2 = c3134bh22.i;
                    jf02 = a2;
                    i2 = c0549Fg2.a() + size + (c0549Fg2.e > 0 ? 1 : 0) + (c3134bh22.j > 0 ? 1 : 0) + ((p(c3134bh22) && c0549Fg2.a() == 0) ? 1 : 0) + (c3134bh22.k ? 1 : 0);
                }
            } else {
                jf02 = a2;
                if (!(z40 instanceof Y40)) {
                    throw new RuntimeException();
                }
                i2 = 1;
            }
            i4 += i2;
            a2 = jf02;
        }
        JF0 jf03 = a2;
        C3134bh2 c3134bh23 = (C3134bh2) SK.T(list);
        if (c3134bh23 != null) {
            C0549Fg2 c0549Fg22 = c3134bh23.i;
            c1727Qp1 = new C1727Qp1(Integer.valueOf(c0549Fg22.a()), Integer.valueOf(c0549Fg22.b().length()));
        } else {
            c1727Qp1 = null;
        }
        c(jf03, i4, c1727Qp1, new L3(list3, linkedHashMap, c6655pl2, hashMap, z, context), to, 0);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(list, list2, z, jf03, i, 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void n(int i, TO to) {
        boolean z;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Object obj;
        boolean z2;
        boolean z3;
        boolean z4;
        C2657Zo c2657Zo;
        C2663Zp1 c2663Zp1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        Object obj2;
        C2918aq1 c2918aq1;
        TO to2;
        ?? r9;
        Object obj3;
        Object c3388ci2;
        to.d0(951647540);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
            to.b0(1653153897);
            Object Q = to.Q();
            Object obj4 = OO.a;
            if (Q == obj4) {
                Q = AbstractC5717m03.i(0);
                to.l0(Q);
            }
            C2663Zp1 c2663Zp12 = (C2663Zp1) Q;
            to.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C5253k92.U, to, 3080, 6);
            C2918aq1 c2918aq12 = (C2918aq1) AbstractC9098zX2.b(new Object[0], null, C5253k92.V, to, 3080, 6);
            C2663Zp1 c2663Zp13 = (C2663Zp1) AbstractC9098zX2.b(new Object[0], null, C5253k92.W, to, 3080, 6);
            AbstractC6793qJ2.b(interfaceC9036zI0, new C3721e22(interfaceC9036zI0, context, c2663Zp12, 4), to);
            EnumC1104Kp1 enumC1104Kp1 = (EnumC1104Kp1) interfaceC1367Nd13.getValue();
            EnumC1104Kp1 enumC1104Kp12 = EnumC1104Kp1.N;
            boolean z5 = enumC1104Kp1 != enumC1104Kp12;
            to.b0(1653189055);
            boolean g = to.g(interfaceC1367Nd13);
            Object Q2 = to.Q();
            if (g || Q2 == obj4) {
                Q2 = new C6348oX1(interfaceC1367Nd13, 27);
                to.l0(Q2);
            }
            to.r(false);
            PU2.a(z5, (InterfaceC0439Ef0) Q2, to, 0, 0);
            C1727Qp1 q = q(to);
            List list = (List) q.N;
            List list2 = (List) q.O;
            boolean z6 = list instanceof Collection;
            if (!z6 || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (p((C3134bh2) it.next())) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(C6139nh2.l, to);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(AbstractC1177Lh2.c, to);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(AbstractC1177Lh2.d, to);
            InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(C2212Vg2.d, to);
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            AbstractC6793qJ2.e(to, new C0137Bh2(context, null), c0589Fq2);
            to.b0(1653211324);
            Object Q3 = to.Q();
            if (Q3 == obj4) {
                Q3 = AbstractC6217o03.g(null, C7562tO2.d0);
                to.l0(Q3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) Q3;
            to.r(false);
            AbstractC6793qJ2.e(to, new C0345Dh2(null, interfaceC1367Nd14, context), Integer.valueOf(c2663Zp12.h()));
            C2887ai2 c2887ai2 = (C2887ai2) interfaceC1367Nd14.getValue();
            C3138bi2 c3138bi2 = C3138bi2.e;
            if (c2887ai2 != null) {
                if (!c2887ai2.a) {
                    c3388ci2 = C3138bi2.f;
                    interfaceC1367Nd1 = interfaceC1367Nd14;
                } else if (c2887ai2.f) {
                    interfaceC1367Nd1 = interfaceC1367Nd14;
                    c3388ci2 = c3138bi2;
                } else {
                    interfaceC1367Nd1 = interfaceC1367Nd14;
                    c3388ci2 = TX2.b(c2887ai2.d, Boolean.FALSE) ? new C3388ci2(c2887ai2.a(), c2887ai2.b) : null;
                }
                obj = c3388ci2;
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd14;
                obj = null;
            }
            FillElement fillElement = d.c;
            long j = AbstractC1280Mh2.a;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 b = androidx.compose.foundation.a.b(fillElement, j, c2366Wt0);
            Object obj5 = obj;
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i2 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            boolean z7 = to.a instanceof InterfaceC1693Qh;
            if (!z7) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            if (!z6 || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        z3 = false;
                        break;
                    } else {
                        z2 = true;
                        if (((C3134bh2) it2.next()).d == 1) {
                            z3 = true;
                            break;
                        }
                    }
                }
            } else {
                z3 = false;
                z2 = true;
            }
            EnumC1104Kp1 enumC1104Kp13 = (EnumC1104Kp1) interfaceC1367Nd13.getValue();
            to.b0(-1640716784);
            boolean g2 = to.g(interfaceC1367Nd13);
            Object Q4 = to.Q();
            if (g2 || Q4 == obj4) {
                Q4 = new C6348oX1(interfaceC1367Nd13, 28);
                to.l0(Q4);
            }
            to.r(false);
            boolean z8 = z2;
            l(z3, enumC1104Kp13, (InterfaceC0439Ef0) Q4, new C6614pb1(context, interfaceC1367Nd13, c2918aq12, c2663Zp13, 14), to, 0);
            to.b0(-1640699799);
            if (((Boolean) d2.getValue()).booleanValue() && ((Boolean) d3.getValue()).booleanValue()) {
                z4 = false;
            } else {
                z4 = false;
                g(((Boolean) d2.getValue()).booleanValue() ^ z8, new XX1(context, 3), to, 0);
            }
            to.r(z4);
            C2887ai2 c2887ai22 = (C2887ai2) interfaceC1367Nd1.getValue();
            to.b0(-1640694528);
            EnumC1104Kp1 enumC1104Kp14 = (EnumC1104Kp1) interfaceC1367Nd13.getValue();
            C2657Zo c2657Zo2 = C7363sb1.O;
            C9113zb1 c9113zb1 = C9113zb1.b;
            if (enumC1104Kp14 == enumC1104Kp12 && c2887ai22 != null && !TX2.b(obj5, c3138bi2)) {
                InterfaceC0216Cb1 n2 = a.n(c9113zb1, 12, 8);
                I61 e = AbstractC5426kr.e(c2657Zo2, false);
                int i3 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, n2);
                KO.f.getClass();
                InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
                if (!z7) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(interfaceC0439Ef02);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, e);
                YQ2.c(to, JO.e, n3);
                C6060nO c6060nO2 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                    AbstractC4244g8.n(i3, to, i3, c6060nO2);
                }
                YQ2.c(to, JO.d, h2);
                to.b0(-252480137);
                Object Q5 = to.Q();
                if (Q5 == obj4) {
                    Q5 = new C3962f02(5, c2663Zp12);
                    to.l0(Q5);
                }
                to.r(false);
                AbstractC7074rR2.l(c2887ai22, (InterfaceC0439Ef0) Q5, to, 48);
                to.r(z8);
            }
            if (((EnumC1104Kp1) AT0.c(to, false, -1640686087, interfaceC1367Nd13)) == enumC1104Kp12 && ((Boolean) d.getValue()).booleanValue() && z) {
                c2657Zo = c2657Zo2;
                c2663Zp1 = c2663Zp13;
                c2918aq1 = c2918aq12;
                interfaceC1367Nd12 = interfaceC1367Nd13;
                obj2 = obj4;
                AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_cannot_read, to), a.n(androidx.compose.foundation.a.b(d.d(c9113zb1, 1.0f), AbstractC1280Mh2.b, c2366Wt0), 14, 8), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.C, AbstractC1280Mh2.j, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65532);
                to2 = to;
                r9 = 0;
            } else {
                c2657Zo = c2657Zo2;
                c2663Zp1 = c2663Zp13;
                interfaceC1367Nd12 = interfaceC1367Nd13;
                obj2 = obj4;
                c2918aq1 = c2918aq12;
                to2 = to;
                r9 = 0;
            }
            to2.r(r9);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            I61 e2 = AbstractC5426kr.e(c2657Zo, r9);
            int i4 = to2.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to2, layoutWeightElement);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!z7) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to2, JO.f, e2);
            YQ2.c(to2, JO.e, n4);
            C6060nO c6060nO3 = JO.g;
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to2, i4, c6060nO3);
            }
            YQ2.c(to2, JO.d, h3);
            int ordinal = ((EnumC1104Kp1) interfaceC1367Nd12.getValue()).ordinal();
            if (ordinal == 0) {
                to2.b0(-252461499);
                if (list.isEmpty() && list2.isEmpty()) {
                    to2.b0(-252460335);
                    a(r9, to2);
                } else {
                    to2.b0(-252459763);
                    m(list, list2, false, null, to, 456);
                }
                to2.r(r9);
                to2.r(r9);
            } else if (ordinal == 1) {
                InterfaceC1367Nd1 interfaceC1367Nd15 = interfaceC1367Nd12;
                Object obj6 = obj2;
                to2.b0(-252457234);
                C3076bT0 c3076bT0 = new C3076bT0((List) d4.getValue());
                to2.b0(-252456180);
                C2918aq1 c2918aq13 = c2918aq1;
                boolean g3 = to2.g(c2918aq13) | to2.g(interfaceC1367Nd15);
                Object Q6 = to.Q();
                if (g3 || Q6 == obj6) {
                    Q6 = new C6916qo1(25, c2918aq13, interfaceC1367Nd15);
                    to2.l0(Q6);
                }
                to2.r(r9);
                HJ2.b(c3076bT0, (InterfaceC0543Ff0) Q6, to2, 8);
                to2.r(r9);
            } else if (ordinal != 2) {
                to2.b0(764436636);
                to2.r(r9);
            } else {
                to2.b0(763942248);
                Iterator it3 = ((List) d4.getValue()).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj3 = null;
                        break;
                    } else {
                        obj3 = it3.next();
                        if (((UJ0) obj3).a == c2918aq1.h()) {
                            break;
                        }
                    }
                }
                UJ0 uj0 = (UJ0) obj3;
                if (uj0 == null) {
                    to2.b0(764045788);
                    to2.b0(-252446591);
                    InterfaceC1367Nd1 interfaceC1367Nd16 = interfaceC1367Nd12;
                    boolean g4 = to2.g(interfaceC1367Nd16);
                    Object Q7 = to.Q();
                    if (g4 || Q7 == obj2) {
                        Q7 = new C0449Eh2(interfaceC1367Nd16, null);
                        to2.l0(Q7);
                    }
                    to2.r(r9);
                    AbstractC6793qJ2.e(to2, (InterfaceC0959Jf0) Q7, c0589Fq2);
                    to2.r(r9);
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd17 = interfaceC1367Nd12;
                    Object obj7 = obj2;
                    to2.b0(764152149);
                    int h4 = c2663Zp1.h();
                    to2.b0(-252440588);
                    C2663Zp1 c2663Zp14 = c2663Zp1;
                    boolean g5 = to2.g(c2663Zp14);
                    Object Q8 = to.Q();
                    if (g5 || Q8 == obj7) {
                        Q8 = new C6136nh(10, c2663Zp14);
                        to2.l0(Q8);
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q8;
                    to2.r(r9);
                    to2.b0(-252438847);
                    boolean g6 = to2.g(interfaceC1367Nd17);
                    Object Q9 = to.Q();
                    if (g6 || Q9 == obj7) {
                        Q9 = new C6348oX1(interfaceC1367Nd17, 29);
                        to2.l0(Q9);
                    }
                    to2.r(r9);
                    HJ2.d(uj0, h4, false, interfaceC0543Ff0, (InterfaceC0439Ef0) Q9, to, 392);
                    to2.r(r9);
                }
                to2.r(r9);
            }
            to2.r(true);
            to2.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v7 */
    public static final void o(C3134bh2 c3134bh2, C9138zh2 c9138zh2, C9138zh2 c9138zh22, TO to, int i) {
        C9113zb1 c9113zb1;
        C2366Wt0 c2366Wt0;
        int i2;
        ?? r2;
        int i3;
        Integer num;
        String f;
        boolean z;
        to.d0(98527471);
        C9113zb1 c9113zb12 = C9113zb1.b;
        float f2 = 10;
        InterfaceC0216Cb1 q = a.q(c9113zb12, 0.0f, 4, 0.0f, f2, 5);
        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i4 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, q);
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
        YQ2.c(to, c6060nO, a2);
        C6060nO c6060nO2 = JO.e;
        YQ2.c(to, c6060nO2, n);
        C6060nO c6060nO3 = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
            AbstractC4244g8.n(i4, to, i4, c6060nO3);
        }
        C6060nO c6060nO4 = JO.d;
        YQ2.c(to, c6060nO4, h);
        boolean p = p(c3134bh2);
        C2366Wt0 c2366Wt02 = PO2.a;
        int i5 = c3134bh2.d;
        if (p) {
            to.b0(-423106547);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb12);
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
            YQ2.c(to, c6060nO, b);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            if (i5 == 1) {
                to.b0(1488955919);
                num = null;
                e(null, to, 0, 1);
                to.r(false);
            } else {
                num = null;
                to.b0(1488957037);
                AbstractC5426kr.a(androidx.compose.foundation.a.b(LZ2.f(d.l(c9113zb12, 9), AbstractC6304oM1.a), AbstractC1280Mh2.j, c2366Wt02), to, 0);
                to.r(false);
            }
            AbstractC8216w03.a(to, d.p(c9113zb12, f2));
            if (i5 == 1) {
                to.b0(1488964435);
                f = p13.h(R.string.toolsui_term_running, new Object[]{IZ2.d(c3134bh2.g)}, to);
                to.r(false);
            } else {
                f = AT0.f(to, 1488967764, R.string.toolsui_term_background, to, false);
            }
            C6655pl2 c6655pl2 = AbstractC1280Mh2.C;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            c2366Wt0 = c2366Wt02;
            Integer num2 = num;
            c9113zb1 = c9113zb12;
            AbstractC2020Tk2.b(f, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to, 0, 0, 65532);
            EnumC2883ah2 enumC2883ah2 = c3134bh2.h;
            i(enumC2883ah2, c9138zh2, c9138zh22, to, i & 1008);
            r2 = 1;
            to.r(true);
            int ordinal = enumC2883ah2.ordinal();
            i3 = 6;
            Integer valueOf = ordinal != 6 ? ordinal != 7 ? num2 : Integer.valueOf(R.string.toolsui_term_stop_failed) : Integer.valueOf(R.string.toolsui_term_stop_not_found);
            if (valueOf == null) {
                z = 0;
            } else {
                z = 0;
                f(0, to, p13.g(valueOf.intValue(), to));
            }
            to.r(z);
            i2 = z;
        } else {
            c9113zb1 = c9113zb12;
            c2366Wt0 = c2366Wt02;
            i2 = 0;
            r2 = 1;
            i3 = 6;
            to.b0(-422313939);
            b(AbstractC2628Zg2.m(i5).toLowerCase(Locale.ROOT), c3134bh2.e, c3134bh2.f, to, 0);
            to.r(false);
        }
        float f3 = i3;
        C9113zb1 c9113zb13 = c9113zb1;
        AbstractC5426kr.a(androidx.compose.foundation.a.b(d.f(AbstractC4244g8.d(c9113zb13, f3, to, c9113zb13, 1.0f), (float) r2), AbstractC1280Mh2.c, c2366Wt0), to, i2);
        to.r(r2);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0((Object) c3134bh2, (InterfaceC0439Ef0) c9138zh2, (InterfaceC0751Hf0) c9138zh22, i, 21);
        }
    }

    public static final boolean p(C3134bh2 c3134bh2) {
        int i = c3134bh2.d;
        return i == 1 || i == 2;
    }

    public static final C1727Qp1 q(TO to) {
        boolean z;
        Object h = AbstractC4244g8.h(1150285933, -866031662, to);
        C0767Hj0 c0767Hj0 = OO.a;
        if (h == c0767Hj0) {
            H30 h30 = H30.N;
            h = AbstractC6217o03.g(new C1727Qp1(h30, h30), C7562tO2.d0);
            to.l0(h);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) h;
        to.r(false);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        to.b0(-866027650);
        Object Q = to.Q();
        if (Q == c0767Hj0) {
            Q = new C0761Hh2(interfaceC1367Nd1, null);
            to.l0(Q);
        }
        to.r(false);
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q, c0589Fq2);
        Iterable iterable = (Iterable) ((C1727Qp1) interfaceC1367Nd1.getValue()).N;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (p((C3134bh2) it.next())) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        Boolean valueOf = Boolean.valueOf(z);
        to.b0(-866015578);
        boolean h2 = to.h(z);
        Object Q2 = to.Q();
        if (h2 || Q2 == c0767Hj0) {
            Q2 = new C0969Jh2(z, interfaceC1367Nd1, null);
            to.l0(Q2);
        }
        to.r(false);
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, valueOf);
        C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC1367Nd1.getValue();
        to.r(false);
        return c1727Qp1;
    }
}
