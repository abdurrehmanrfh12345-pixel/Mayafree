package androidx.compose.animation;

import androidx.security.crypto.MasterKey;
import defpackage.AbstractC2036To2;
import defpackage.AbstractC2168Uv2;
import defpackage.AbstractC4244g8;
import defpackage.AbstractC4833iT2;
import defpackage.AbstractC6217o03;
import defpackage.AbstractC6454oy;
import defpackage.AbstractC6793qJ2;
import defpackage.AbstractC7216s03;
import defpackage.AbstractC7936ut2;
import defpackage.C0411Dy0;
import defpackage.C0842Ic;
import defpackage.C0897Ip2;
import defpackage.C1101Ko2;
import defpackage.C1620Po2;
import defpackage.C1724Qo2;
import defpackage.C1783Rd1;
import defpackage.C2085Ub;
import defpackage.C2553Yo;
import defpackage.C2657Zo;
import defpackage.C3309cP;
import defpackage.C3365cd;
import defpackage.C3419cq1;
import defpackage.C3616dd;
import defpackage.C3683du;
import defpackage.C3726e4;
import defpackage.C4117fd;
import defpackage.C4368gd;
import defpackage.C4619hd;
import defpackage.C4718i10;
import defpackage.C4762iC;
import defpackage.C5119jd;
import defpackage.C5226k3;
import defpackage.C5276kF1;
import defpackage.C5802mM;
import defpackage.C6060nO;
import defpackage.C6401ok2;
import defpackage.C6489p60;
import defpackage.C7363sb1;
import defpackage.C7562tO2;
import defpackage.C7797uL;
import defpackage.C8498x82;
import defpackage.C9113zb1;
import defpackage.CP0;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC0959Jf0;
import defpackage.InterfaceC1063Kf0;
import defpackage.InterfaceC1367Nd1;
import defpackage.InterfaceC1693Qh;
import defpackage.InterfaceC3431ct1;
import defpackage.JO;
import defpackage.KO;
import defpackage.O40;
import defpackage.OO;
import defpackage.OX2;
import defpackage.P40;
import defpackage.R40;
import defpackage.S40;
import defpackage.TO;
import defpackage.TX2;
import defpackage.W40;
import defpackage.YQ2;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Removed duplicated region for block: B:57:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C1620Po2 c1620Po2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, W40 w40, C6489p60 c6489p60, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, TO to, int i) {
        int i2;
        W40 w402;
        C6489p60 c6489p602;
        C1101Ko2 c1101Ko2;
        C1101Ko2 c1101Ko22;
        C1101Ko2 c1101Ko23;
        C4762iC c4762iC;
        boolean z;
        C1101Ko2 c1101Ko24;
        C1101Ko2 c1101Ko25;
        C1101Ko2 c1101Ko26;
        C1101Ko2 c1101Ko27;
        C1101Ko2 c1101Ko28;
        boolean z2;
        C5276kF1 v;
        to.d0(-891967166);
        if ((i & 6) == 0) {
            i2 = (to.g(c1620Po2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(w40) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.g(c6489p60) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i3 |= to.i(c5802mM) ? 8388608 : 4194304;
        }
        int i4 = i3;
        if ((i4 & 4793491) == 4793490 && to.F()) {
            to.V();
        } else {
            C3419cq1 c3419cq1 = c1620Po2.d;
            if (((Boolean) interfaceC0543Ff0.l(c3419cq1.getValue())).booleanValue() || ((Boolean) interfaceC0543Ff0.l(c1620Po2.c())).booleanValue() || c1620Po2.g() || c1620Po2.d()) {
                to.b0(1787977937);
                int i5 = i4 & 14;
                int i6 = i5 | 48;
                int i7 = i6 & 14;
                boolean z3 = ((i7 ^ 6) > 4 && to.g(c1620Po2)) || (i6 & 6) == 4;
                Object Q = to.Q();
                Object obj = OO.a;
                if (z3 || Q == obj) {
                    Q = c1620Po2.c();
                    to.l0(Q);
                }
                if (c1620Po2.g()) {
                    Q = c1620Po2.c();
                }
                to.b0(-466616829);
                O40 e = e(c1620Po2, interfaceC0543Ff0, Q, to);
                to.r(false);
                Object value = c3419cq1.getValue();
                to.b0(-466616829);
                O40 e2 = e(c1620Po2, interfaceC0543Ff0, value, to);
                to.r(false);
                int i8 = i7 | 3072;
                int i9 = AbstractC2036To2.a;
                int i10 = (i8 & 14) ^ 6;
                boolean z4 = (i10 > 4 && to.g(c1620Po2)) || (i8 & 6) == 4;
                Object Q2 = to.Q();
                if (z4 || Q2 == obj) {
                    Q2 = new C1620Po2(new C1783Rd1(e), c1620Po2, AbstractC6454oy.g(new StringBuilder(), c1620Po2.c, " > EnterExitTransition"));
                    to.l0(Q2);
                }
                C1620Po2 c1620Po22 = (C1620Po2) Q2;
                boolean g = ((i10 > 4 && to.g(c1620Po2)) || (i8 & 6) == 4) | to.g(c1620Po22);
                Object Q3 = to.Q();
                if (g || Q3 == obj) {
                    Q3 = new C6401ok2(5, c1620Po2, c1620Po22);
                    to.l0(Q3);
                }
                AbstractC6793qJ2.b(c1620Po22, (InterfaceC0543Ff0) Q3, to);
                if (c1620Po2.g()) {
                    c1620Po22.k(e, e2);
                } else {
                    c1620Po22.l(e2);
                    c1620Po22.k.setValue(Boolean.FALSE);
                }
                InterfaceC1367Nd1 m = AbstractC6217o03.m(interfaceC0959Jf0, to);
                Object c = c1620Po22.c();
                C3419cq1 c3419cq12 = c1620Po22.d;
                Object j = interfaceC0959Jf0.j(c, c3419cq12.getValue());
                boolean g2 = to.g(c1620Po22) | to.g(m);
                Object Q4 = to.Q();
                if (g2 || Q4 == obj) {
                    Q4 = new C4117fd(c1620Po22, m, null);
                    to.l0(Q4);
                }
                InterfaceC1367Nd1 i11 = AbstractC6217o03.i(to, (InterfaceC0959Jf0) Q4, j);
                Object c2 = c1620Po22.c();
                O40 o40 = O40.P;
                if (c2 == o40 && c3419cq12.getValue() == o40 && ((Boolean) i11.getValue()).booleanValue()) {
                    to.b0(1790256282);
                    to.r(false);
                    z2 = false;
                } else {
                    to.b0(1788869559);
                    boolean z5 = i5 == 4;
                    Object Q5 = to.Q();
                    if (z5 || Q5 == obj) {
                        Q5 = new C5119jd();
                        to.l0(Q5);
                    }
                    C5119jd c5119jd = (C5119jd) Q5;
                    C0897Ip2 c0897Ip2 = S40.a;
                    C3309cP c3309cP = C3309cP.i0;
                    boolean g3 = to.g(c1620Po22);
                    Object Q6 = to.Q();
                    C7562tO2 c7562tO2 = C7562tO2.d0;
                    if (g3 || Q6 == obj) {
                        Q6 = AbstractC6217o03.g(w40, c7562tO2);
                        to.l0(Q6);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q6;
                    Object c3 = c1620Po22.c();
                    Object value2 = c3419cq12.getValue();
                    O40 o402 = O40.O;
                    if (c3 == value2 && c1620Po22.c() == o402) {
                        if (c1620Po22.g()) {
                            interfaceC1367Nd1.setValue(w40);
                        } else {
                            interfaceC1367Nd1.setValue(W40.b);
                        }
                    } else if (c3419cq12.getValue() == o402) {
                        interfaceC1367Nd1.setValue(((W40) interfaceC1367Nd1.getValue()).a(w40));
                    }
                    W40 w403 = (W40) interfaceC1367Nd1.getValue();
                    boolean g4 = to.g(c1620Po22);
                    Object Q7 = to.Q();
                    if (g4 || Q7 == obj) {
                        Q7 = AbstractC6217o03.g(c6489p60, c7562tO2);
                        to.l0(Q7);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q7;
                    if (c1620Po22.c() == c3419cq12.getValue() && c1620Po22.c() == o402) {
                        if (c1620Po22.g()) {
                            interfaceC1367Nd12.setValue(c6489p60);
                        } else {
                            interfaceC1367Nd12.setValue(C6489p60.b);
                        }
                    } else if (c3419cq12.getValue() != o402) {
                        interfaceC1367Nd12.setValue(((C6489p60) interfaceC1367Nd12.getValue()).a(c6489p60));
                    }
                    C6489p60 c6489p603 = (C6489p60) interfaceC1367Nd12.getValue();
                    C1724Qo2 c1724Qo2 = w403.a;
                    boolean z6 = (c1724Qo2.b == null && c6489p603.a.b == null) ? false : true;
                    boolean z7 = (c1724Qo2.c == null && c6489p603.a.c == null) ? false : true;
                    if (z6) {
                        to.b0(-821375963);
                        C0897Ip2 c0897Ip22 = AbstractC7936ut2.g;
                        Object Q8 = to.Q();
                        if (Q8 == obj) {
                            Q8 = "Built-in slide";
                            to.l0("Built-in slide");
                        }
                        w402 = w403;
                        c6489p602 = c6489p603;
                        C1101Ko2 a = AbstractC2036To2.a(c1620Po22, c0897Ip22, (String) Q8, to, 384, 0);
                        to.r(false);
                        c1101Ko2 = a;
                    } else {
                        w402 = w403;
                        c6489p602 = c6489p603;
                        to.b0(-821278096);
                        to.r(false);
                        c1101Ko2 = null;
                    }
                    if (z7) {
                        to.b0(-821202177);
                        C0897Ip2 c0897Ip23 = AbstractC7936ut2.h;
                        Object Q9 = to.Q();
                        if (Q9 == obj) {
                            Q9 = "Built-in shrink/expand";
                            to.l0("Built-in shrink/expand");
                        }
                        C1101Ko2 a2 = AbstractC2036To2.a(c1620Po22, c0897Ip23, (String) Q9, to, 384, 0);
                        to.r(false);
                        c1101Ko22 = a2;
                    } else {
                        to.b0(-821099041);
                        to.r(false);
                        c1101Ko22 = null;
                    }
                    if (z7) {
                        to.b0(-821034002);
                        C0897Ip2 c0897Ip24 = AbstractC7936ut2.g;
                        Object Q10 = to.Q();
                        if (Q10 == obj) {
                            Q10 = "Built-in InterruptionHandlingOffset";
                            to.l0("Built-in InterruptionHandlingOffset");
                        }
                        C1101Ko2 a3 = AbstractC2036To2.a(c1620Po22, c0897Ip24, (String) Q10, to, 384, 0);
                        to.r(false);
                        c1101Ko23 = a3;
                    } else {
                        to.b0(-820883777);
                        to.r(false);
                        c1101Ko23 = null;
                    }
                    C1724Qo2 c1724Qo22 = w402.a;
                    C4762iC c4762iC2 = c1724Qo22.c;
                    boolean z8 = ((c4762iC2 == null || c4762iC2.d) && ((c4762iC = c6489p602.a.c) == null || c4762iC.d) && z7) ? false : true;
                    boolean z9 = (c1724Qo22.a == null && c6489p602.a.a == null) ? false : true;
                    boolean z10 = (c1724Qo22.d == null && c6489p602.a.d == null) ? false : true;
                    if (z9) {
                        to.b0(-675389204);
                        C0897Ip2 c0897Ip25 = AbstractC7936ut2.a;
                        Object Q11 = to.Q();
                        if (Q11 == obj) {
                            Q11 = "Built-in alpha";
                            to.l0("Built-in alpha");
                        }
                        z = z8;
                        C1101Ko2 a4 = AbstractC2036To2.a(c1620Po22, c0897Ip25, (String) Q11, to, 384, 0);
                        to.r(false);
                        c1101Ko24 = a4;
                    } else {
                        z = z8;
                        to.b0(-675252433);
                        to.r(false);
                        c1101Ko24 = null;
                    }
                    if (z10) {
                        to.b0(-675193780);
                        C0897Ip2 c0897Ip26 = AbstractC7936ut2.a;
                        Object Q12 = to.Q();
                        if (Q12 == obj) {
                            Q12 = "Built-in scale";
                            to.l0("Built-in scale");
                        }
                        c1101Ko25 = c1101Ko24;
                        C1101Ko2 a5 = AbstractC2036To2.a(c1620Po22, c0897Ip26, (String) Q12, to, 384, 0);
                        to.r(false);
                        c1101Ko26 = a5;
                    } else {
                        c1101Ko25 = c1101Ko24;
                        to.b0(-675057009);
                        to.r(false);
                        c1101Ko26 = null;
                    }
                    if (z10) {
                        to.b0(-674987940);
                        c1101Ko27 = c1101Ko26;
                        c1101Ko28 = AbstractC2036To2.a(c1620Po22, S40.a, "TransformOriginInterruptionHandling", to, 384, 0);
                        to.r(false);
                    } else {
                        c1101Ko27 = c1101Ko26;
                        to.b0(-674835793);
                        to.r(false);
                        c1101Ko28 = null;
                    }
                    boolean i12 = to.i(c1101Ko25) | to.g(w402) | to.g(c6489p602) | to.i(c1101Ko27) | to.g(c1620Po22) | to.i(c1101Ko28);
                    Object Q13 = to.Q();
                    if (i12 || Q13 == obj) {
                        Q13 = new P40(c1101Ko25, c1101Ko27, c1620Po22, w402, c6489p602, c1101Ko28);
                        to.l0(Q13);
                    }
                    P40 p40 = (P40) Q13;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    boolean h = to.h(z) | to.g(c3309cP);
                    Object Q14 = to.Q();
                    if (h || Q14 == obj) {
                        Q14 = new R40(0, c3309cP, z);
                        to.l0(Q14);
                    }
                    InterfaceC0216Cb1 k = androidx.compose.ui.graphics.a.a(c9113zb1, (InterfaceC0543Ff0) Q14).k(new EnterExitTransitionElement(c1620Po22, c1101Ko22, c1101Ko23, c1101Ko2, w402, c6489p602, c3309cP, p40));
                    to.b0(1581766416);
                    to.r(false);
                    InterfaceC0216Cb1 k2 = interfaceC0216Cb1.k(k.k(c9113zb1));
                    Object Q15 = to.Q();
                    if (Q15 == obj) {
                        Q15 = new C3365cd(c5119jd);
                        to.l0(Q15);
                    }
                    C3365cd c3365cd = (C3365cd) Q15;
                    int i13 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, k2);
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
                    YQ2.c(to, JO.f, c3365cd);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i13))) {
                        AbstractC4244g8.n(i13, to, i13, c6060nO);
                    }
                    YQ2.c(to, JO.d, h2);
                    c5802mM.i(c5119jd, to, Integer.valueOf((i4 >> 18) & 112));
                    to.r(true);
                    z2 = false;
                    to.r(false);
                }
                to.r(z2);
                v = to.v();
                if (v == null) {
                    v.d = new C3616dd(c1620Po2, interfaceC0543Ff0, interfaceC0216Cb1, w40, c6489p60, interfaceC0959Jf0, c5802mM, i);
                    return;
                }
                return;
            }
            to.b0(1790262234);
            to.r(false);
        }
        v = to.v();
        if (v == null) {
        }
    }

    public static final void b(C7797uL c7797uL, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, W40 w40, C6489p60 c6489p60, String str, C5802mM c5802mM, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        W40 w402;
        C6489p60 c6489p602;
        String str2;
        to.d0(1766503102);
        if ((i & 48) == 0) {
            i2 = i | (to.h(z) ? 32 : 16);
        } else {
            i2 = i;
        }
        int i3 = i2 | 224640;
        if ((i & 1572864) == 0) {
            i3 |= to.i(c5802mM) ? 1048576 : 524288;
        }
        if ((599185 & i3) == 599184 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
            w402 = w40;
            c6489p602 = c6489p60;
            str2 = str;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            W40 a = S40.a(null, 3);
            Map map = AbstractC2168Uv2.a;
            C8498x82 o = AbstractC4833iT2.o(0.0f, 400.0f, new C0411Dy0(OX2.a(1, 1)), 1);
            C2553Yo c2553Yo = C7363sb1.Z;
            W40 a2 = a.a(new W40(new C1724Qo2(null, null, new C4762iC(TX2.b(c2553Yo, C7363sb1.X) ? C7363sb1.P : TX2.b(c2553Yo, c2553Yo) ? C7363sb1.V : C7363sb1.S, new C3683du(2, C4718i10.X), o, true), null, false, null, 59)));
            C6489p60 a3 = S40.b(null, 3).a(S40.d(null, 15));
            int i4 = i3 >> 3;
            d(AbstractC2036To2.c(Boolean.valueOf(z), "AnimatedVisibility", to, (i4 & 14) | ((i3 >> 12) & 112), 0), C2085Ub.V, c9113zb1, a2, a3, c5802mM, to, (i3 & 57344) | (i3 & 896) | 48 | (i3 & 7168) | (i4 & 458752));
            interfaceC0216Cb12 = c9113zb1;
            w402 = a2;
            c6489p602 = a3;
            str2 = "AnimatedVisibility";
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4619hd(c7797uL, z, interfaceC0216Cb12, w402, c6489p602, str2, c5802mM, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, W40 w40, C6489p60 c6489p60, String str, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        W40 w402;
        int i5;
        C6489p60 c6489p602;
        int i6;
        C2657Zo c2657Zo;
        W40 w403;
        C6489p60 c6489p603;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C6489p60 c6489p604;
        W40 w404;
        String str2;
        C5276kF1 v;
        to.d0(2088733774);
        if ((i & 6) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                w402 = w40;
                i3 |= to.g(w402) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    c6489p602 = c6489p60;
                    i3 |= to.g(c6489p602) ? 2048 : 1024;
                    i6 = i3 | 24576;
                    if ((196608 & i) == 0) {
                        i6 |= to.i(c5802mM) ? 131072 : 65536;
                    }
                    if ((74899 & i6) == 74898 || !to.F()) {
                        InterfaceC0216Cb1 interfaceC0216Cb14 = i7 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                        C2657Zo c2657Zo2 = C7363sb1.W;
                        if (i4 == 0) {
                            W40 a = S40.a(null, 3);
                            Map map = AbstractC2168Uv2.a;
                            c2657Zo = c2657Zo2;
                            w403 = a.a(new W40(new C1724Qo2(null, null, new C4762iC(c2657Zo, C4718i10.W, AbstractC4833iT2.o(0.0f, 400.0f, new C0411Dy0(OX2.a(1, 1)), 1), true), null, false, null, 59)));
                        } else {
                            c2657Zo = c2657Zo2;
                            w403 = w402;
                        }
                        if (i5 == 0) {
                            C0897Ip2 c0897Ip2 = S40.a;
                            Map map2 = AbstractC2168Uv2.a;
                            c6489p603 = new C6489p60(new C1724Qo2(null, null, new C4762iC(c2657Zo, C4718i10.Y, AbstractC4833iT2.o(0.0f, 400.0f, new C0411Dy0(OX2.a(1, 1)), 1), true), null, false, null, 59)).a(S40.b(null, 3));
                        } else {
                            c6489p603 = c6489p602;
                        }
                        int i8 = i6 << 3;
                        d(AbstractC2036To2.c(Boolean.valueOf(z), "AnimatedVisibility", to, (i6 & 14) | ((i6 >> 9) & 112), 0), C2085Ub.U, interfaceC0216Cb14, w403, c6489p603, c5802mM, to, (i8 & 57344) | (i8 & 896) | 48 | (i8 & 7168) | (i6 & 458752));
                        interfaceC0216Cb13 = interfaceC0216Cb14;
                        c6489p604 = c6489p603;
                        w404 = w403;
                        str2 = "AnimatedVisibility";
                    } else {
                        to.V();
                        interfaceC0216Cb13 = interfaceC0216Cb12;
                        w404 = w402;
                        c6489p604 = c6489p602;
                        str2 = str;
                    }
                    v = to.v();
                    if (v == null) {
                        v.d = new C4368gd(z, interfaceC0216Cb13, w404, c6489p604, str2, c5802mM, i, i2);
                        return;
                    }
                    return;
                }
                c6489p602 = c6489p60;
                i6 = i3 | 24576;
                if ((196608 & i) == 0) {
                }
                if ((74899 & i6) == 74898) {
                }
                if (i7 == 0) {
                }
                C2657Zo c2657Zo22 = C7363sb1.W;
                if (i4 == 0) {
                }
                if (i5 == 0) {
                }
                int i82 = i6 << 3;
                d(AbstractC2036To2.c(Boolean.valueOf(z), "AnimatedVisibility", to, (i6 & 14) | ((i6 >> 9) & 112), 0), C2085Ub.U, interfaceC0216Cb14, w403, c6489p603, c5802mM, to, (i82 & 57344) | (i82 & 896) | 48 | (i82 & 7168) | (i6 & 458752));
                interfaceC0216Cb13 = interfaceC0216Cb14;
                c6489p604 = c6489p603;
                w404 = w403;
                str2 = "AnimatedVisibility";
                v = to.v();
                if (v == null) {
                }
            }
            w402 = w40;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            c6489p602 = c6489p60;
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
            }
            if ((74899 & i6) == 74898) {
            }
            if (i7 == 0) {
            }
            C2657Zo c2657Zo222 = C7363sb1.W;
            if (i4 == 0) {
            }
            if (i5 == 0) {
            }
            int i822 = i6 << 3;
            d(AbstractC2036To2.c(Boolean.valueOf(z), "AnimatedVisibility", to, (i6 & 14) | ((i6 >> 9) & 112), 0), C2085Ub.U, interfaceC0216Cb14, w403, c6489p603, c5802mM, to, (i822 & 57344) | (i822 & 896) | 48 | (i822 & 7168) | (i6 & 458752));
            interfaceC0216Cb13 = interfaceC0216Cb14;
            c6489p604 = c6489p603;
            w404 = w403;
            str2 = "AnimatedVisibility";
            v = to.v();
            if (v == null) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        w402 = w40;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        c6489p602 = c6489p60;
        i6 = i3 | 24576;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i6) == 74898) {
        }
        if (i7 == 0) {
        }
        C2657Zo c2657Zo2222 = C7363sb1.W;
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        int i8222 = i6 << 3;
        d(AbstractC2036To2.c(Boolean.valueOf(z), "AnimatedVisibility", to, (i6 & 14) | ((i6 >> 9) & 112), 0), C2085Ub.U, interfaceC0216Cb14, w403, c6489p603, c5802mM, to, (i8222 & 57344) | (i8222 & 896) | 48 | (i8222 & 7168) | (i6 & 458752));
        interfaceC0216Cb13 = interfaceC0216Cb14;
        c6489p604 = c6489p603;
        w404 = w403;
        str2 = "AnimatedVisibility";
        v = to.v();
        if (v == null) {
        }
    }

    public static final void d(C1620Po2 c1620Po2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, W40 w40, C6489p60 c6489p60, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(429978603);
        if ((i & 6) == 0) {
            i2 = (to.g(c1620Po2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(w40) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.g(c6489p60) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= to.i(c5802mM) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && to.F()) {
            to.V();
        } else {
            int i3 = i2 & 112;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new C3726e4(2, interfaceC0543Ff0, c1620Po2);
                to.l0(Q);
            }
            a(c1620Po2, interfaceC0543Ff0, androidx.compose.ui.layout.a.b(interfaceC0216Cb1, (InterfaceC1063Kf0) Q), w40, c6489p60, C0842Ic.X, c5802mM, to, i4 | 196608 | i3 | (i2 & 7168) | (57344 & i2) | ((i2 << 6) & 29360128));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5226k3(c1620Po2, interfaceC0543Ff0, interfaceC0216Cb1, w40, c6489p60, c5802mM, i);
        }
    }

    public static final O40 e(C1620Po2 c1620Po2, InterfaceC0543Ff0 interfaceC0543Ff0, Object obj, TO to) {
        to.Z(-902048200, c1620Po2);
        boolean g = c1620Po2.g();
        O40 o40 = O40.N;
        O40 o402 = O40.P;
        O40 o403 = O40.O;
        if (g) {
            to.b0(2101296683);
            to.r(false);
            if (((Boolean) interfaceC0543Ff0.l(obj)).booleanValue()) {
                o40 = o403;
            } else if (((Boolean) interfaceC0543Ff0.l(c1620Po2.c())).booleanValue()) {
                o40 = o402;
            }
        } else {
            to.b0(2101530516);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            if (((Boolean) interfaceC0543Ff0.l(c1620Po2.c())).booleanValue()) {
                interfaceC1367Nd1.setValue(Boolean.TRUE);
            }
            if (((Boolean) interfaceC0543Ff0.l(obj)).booleanValue()) {
                o40 = o403;
            } else if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                o40 = o402;
            }
            to.r(false);
        }
        to.r(false);
        return o40;
    }
}
