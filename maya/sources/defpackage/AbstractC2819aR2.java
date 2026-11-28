package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.List;

/* renamed from: aR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2819aR2 {
    public static final void a(C4536hI0 c4536hI0, TO to, int i) {
        to.d0(-17170505);
        InterfaceC1367Nd1 d = AbstractC6571pQ2.d(c4536hI0.g, to);
        InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(c4536hI0.s, to);
        InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(c4536hI0.p, to);
        to.b0(1871889745);
        if (((EnumC4787iI0) d.getValue()) != EnumC4787iI0.P) {
            AbstractC6607pZ2.a(c4536hI0, (EnumC4787iI0) d.getValue(), (String) d2.getValue(), to, 8);
            to.r(false);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C2672Zr2(c4536hI0, i, 0);
                return;
            }
            return;
        }
        to.r(false);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        TG tg = (TG) to.l(AbstractC3560dP.d);
        to.b0(1871901194);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = C2360Wr2.m.q(context);
            to.l0(Q2);
        }
        C2360Wr2 c2360Wr2 = (C2360Wr2) Q2;
        Object k = AbstractC2628Zg2.k(1871903308, to, false);
        if (k == c0767Hj0) {
            k = C4282gH1.f.o(context);
            to.l0(k);
        }
        C4282gH1 c4282gH1 = (C4282gH1) k;
        to.r(false);
        InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(c2360Wr2.d, to);
        InterfaceC1367Nd1 d5 = AbstractC6571pQ2.d(c4282gH1.d, to);
        to.b0(1871909759);
        Object Q3 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q3 == c0767Hj0) {
            Q3 = AbstractC6217o03.g("", c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q3;
        to.r(false);
        AbstractC6793qJ2.e(to, new C2927as2(c4536hI0, c4282gH1, interfaceC1367Nd1, null), C0589Fq2.a);
        C9113zb1 c9113zb1 = C9113zb1.b;
        FillElement fillElement = d.c;
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        ZK zk = new ZK(C1589Ph.c().f);
        c1589Ph.a();
        InterfaceC0216Cb1 m = a.m(FY2.e(XT2.b(androidx.compose.foundation.a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6)), FY2.d(0, to, 0, 1)), 20);
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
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
        YQ2.c(to, JO.f, a);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        j(AbstractC1416Np2.o(-2094061433, to, new C7650tk2(4, d3, interfaceC1367Nd1)), to, 6);
        float f = 16;
        AbstractC8216w03.a(to, d.f(c9113zb1, f));
        to.b0(45010785);
        Object Q4 = to.Q();
        if (Q4 == c0767Hj0) {
            Q4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q4;
        Object k2 = AbstractC2628Zg2.k(45012810, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        to.r(false);
        k((C0801Hr2) d4.getValue(), ((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), (Boolean) interfaceC1367Nd13.getValue(), new C6614pb1((AS) interfaceC7329sT, interfaceC1367Nd12, c2360Wr2, interfaceC1367Nd13, 17), to, 0);
        C3530dH1 c3530dH1 = (C3530dH1) AbstractC4244g8.i(c9113zb1, f, to, d5);
        to.b0(45035262);
        if (c3530dH1 == null || c3530dH1.a) {
            i(c3530dH1, tg, new Q7(context, 16), new XX1(context, 13), to, 72);
        }
        to.r(false);
        AbstractC8216w03.a(to, d.f(c9113zb1, 24));
        to.r(true);
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C2672Zr2(c4536hI0, i, 1);
        }
    }

    public static final void b(InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C2553Yo c2553Yo;
        float f;
        float f2;
        int i2;
        C9113zb1 c9113zb1;
        C3534dI1 c3534dI1;
        TO to2;
        C9113zb1 c9113zb12;
        float f3;
        TO to3;
        C3534dI1 c3534dI12;
        int i3;
        int i4;
        int i5;
        TO to4;
        float f4;
        int i6;
        C9113zb1 c9113zb13;
        C9113zb1 c9113zb14;
        float f5;
        TO to5;
        int i7;
        int i8;
        int i9;
        C3534dI1 c3534dI13;
        C9113zb1 c9113zb15;
        float f6;
        char c;
        int i10;
        TO to6;
        C9113zb1 c9113zb16;
        int i11;
        TO to7;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        to.d0(264760637);
        int i12 = (i & 14) == 0 ? (to.i(interfaceC0439Ef0) ? 4 : 2) | i : i;
        if ((i12 & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.c());
            to.b0(-161985808);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = C4971j2.f.t(context);
                to.l0(Q);
            }
            C4971j2 c4971j2 = (C4971j2) Q;
            Object e = AbstractC1815Rl1.e(-161983894, to);
            if (e == c0767Hj0) {
                e = C3534dI1.X.v(context);
                to.l0(e);
            }
            C3534dI1 c3534dI14 = (C3534dI1) e;
            to.u();
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT a = ((C3810eP) Q2).a();
            to.b0(-161980748);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = AbstractC6217o03.h(Boolean.valueOf(c4971j2.i()));
                to.l0(Q3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q3;
            Object e2 = AbstractC1815Rl1.e(-161978582, to);
            if (e2 == c0767Hj0) {
                e2 = AbstractC6217o03.h(H30.N);
                to.l0(e2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) e2;
            Object e3 = AbstractC1815Rl1.e(-161975662, to);
            if (e3 == c0767Hj0) {
                e3 = AbstractC6217o03.h(Boolean.valueOf(c3534dI14.B instanceof C0918Iv));
                to.l0(e3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) e3;
            Object e4 = AbstractC1815Rl1.e(-161973453, to);
            if (e4 == c0767Hj0) {
                AbstractC4100fY2 abstractC4100fY2 = c3534dI14.B;
                C1126Kv c1126Kv = abstractC4100fY2 instanceof C1126Kv ? (C1126Kv) abstractC4100fY2 : null;
                e4 = AbstractC6217o03.h(Boolean.valueOf(c1126Kv != null && c1126Kv.f));
                to.l0(e4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) e4;
            Object e5 = AbstractC1815Rl1.e(-161968342, to);
            if (e5 == c0767Hj0) {
                e5 = AbstractC6217o03.h(Boolean.valueOf(!(c3534dI14.B instanceof C0918Iv) && c3534dI14.p()));
                to.l0(e5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) e5;
            Object e6 = AbstractC1815Rl1.e(-161965450, to);
            if (e6 == c0767Hj0) {
                e6 = AbstractC6217o03.h(Boolean.valueOf(c3534dI14.S));
                to.l0(e6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) e6;
            Object e7 = AbstractC1815Rl1.e(-161962652, to);
            if (e7 == c0767Hj0) {
                e7 = AbstractC6217o03.h("");
                to.l0(e7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) e7;
            Object e8 = AbstractC1815Rl1.e(-161960988, to);
            if (e8 == c0767Hj0) {
                e8 = AbstractC6217o03.h("");
                to.l0(e8);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) e8;
            Object e9 = AbstractC1815Rl1.e(-161959449, to);
            if (e9 == c0767Hj0) {
                e9 = AbstractC6217o03.h(Boolean.FALSE);
                to.l0(e9);
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) e9;
            Object e10 = AbstractC1815Rl1.e(-161957756, to);
            if (e10 == c0767Hj0) {
                e10 = AbstractC6217o03.h("");
                to.l0(e10);
            }
            InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) e10;
            Object e11 = AbstractC1815Rl1.e(-161953593, to);
            if (e11 == c0767Hj0) {
                e11 = AbstractC6217o03.h(Boolean.FALSE);
                to.l0(e11);
            }
            InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) e11;
            Object e12 = AbstractC1815Rl1.e(-161951804, to);
            if (e12 == c0767Hj0) {
                e12 = AbstractC6217o03.h("");
                to.l0(e12);
            }
            InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) e12;
            Object e13 = AbstractC1815Rl1.e(-161950044, to);
            if (e13 == c0767Hj0) {
                e13 = AbstractC6217o03.h("");
                to.l0(e13);
            }
            InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) e13;
            Object e14 = AbstractC1815Rl1.e(-161948060, to);
            if (e14 == c0767Hj0) {
                e14 = AbstractC6217o03.h("");
                to.l0(e14);
            }
            InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) e14;
            Object e15 = AbstractC1815Rl1.e(-161946460, to);
            if (e15 == c0767Hj0) {
                e15 = AbstractC6217o03.h("");
                to.l0(e15);
            }
            InterfaceC1367Nd1 interfaceC1367Nd117 = (InterfaceC1367Nd1) e15;
            Object e16 = AbstractC1815Rl1.e(-161944857, to);
            if (e16 == c0767Hj0) {
                e16 = AbstractC6217o03.h(Boolean.FALSE);
                to.l0(e16);
            }
            InterfaceC1367Nd1 interfaceC1367Nd118 = (InterfaceC1367Nd1) e16;
            Object e17 = AbstractC1815Rl1.e(-161942393, to);
            if (e17 == c0767Hj0) {
                e17 = AbstractC6217o03.h(Boolean.FALSE);
                to.l0(e17);
            }
            InterfaceC1367Nd1 interfaceC1367Nd119 = (InterfaceC1367Nd1) e17;
            Object e18 = AbstractC1815Rl1.e(-161940572, to);
            if (e18 == c0767Hj0) {
                e18 = AbstractC6217o03.h("");
                to.l0(e18);
            }
            InterfaceC1367Nd1 interfaceC1367Nd120 = (InterfaceC1367Nd1) e18;
            to.u();
            AbstractC6793qJ2.e(to, new C1943Sr1(c3534dI14, c4971j2, context, interfaceC1367Nd13, a, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd18, interfaceC1367Nd112, null), C0589Fq2.a);
            C9113zb1 c9113zb17 = C9113zb1.b;
            float f7 = 24;
            InterfaceC0216Cb1 m = a.m(FY2.e(XT2.b(androidx.compose.foundation.a.a(d.c(c9113zb17), K03.d(), null, 6)), FY2.d(0, to, 0, 1)), f7);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int b = AbstractC7216s03.b(to);
            InterfaceC3431ct1 B = to.B();
            InterfaceC0216Cb1 h = CP0.h(to, m);
            KO.f.getClass();
            C0995Jo0 a3 = JO.a();
            if (!(to.A() instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.E()) {
                to.m(a3);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.c(), a2);
            YQ2.c(to, JO.e(), B);
            C6060nO b2 = JO.b();
            if (to.E() || !TX2.b(to.Q(), Integer.valueOf(b))) {
                AbstractC4244g8.n(b, to, b, b2);
            }
            YQ2.c(to, JO.d(), h);
            AbstractC8216w03.a(to, d.f(c9113zb17, 28));
            AbstractC0699Gs0.a(M03.e0(), null, d.l(c9113zb17, 52), K03.f(), to, 432, 0);
            float f8 = 8;
            String h2 = IB0.h(c9113zb17, f8, to, R.string.toolsui_pc_title, to);
            long g = K03.g();
            C1779Rc1 c1779Rc1 = C1779Rc1.T;
            AbstractC2020Tk2.b(h2, null, g, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.C(), to, 0, 0, 65530);
            boolean booleanValue = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue();
            C2553Yo c2553Yo2 = C7363sb1.X;
            if (booleanValue) {
                InterfaceC1367Nd1 interfaceC1367Nd121 = interfaceC1367Nd112;
                TO to8 = to;
                C9113zb1 c9113zb18 = c9113zb17;
                C0767Hj0 c0767Hj02 = c0767Hj0;
                to8.b0(561771413);
                float f9 = 16;
                AbstractC8216w03.a(to8, d.f(c9113zb18, f9));
                to8.b0(-1505905518);
                for (C1727Qp1 c1727Qp1 : g(interfaceC1367Nd14)) {
                    String str = (String) c1727Qp1.a();
                    if (((Boolean) c1727Qp1.b()).booleanValue()) {
                        to8.b0(261294385);
                        i10 = R.string.toolsui_common_online;
                    } else {
                        to8.b0(261296050);
                        i10 = R.string.toolsui_common_offline;
                    }
                    String g2 = p13.g(i10, to8);
                    to.u();
                    String j = AbstractC3830eU.j(str, "  •  ", g2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(j, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                    to8 = to8;
                    c9113zb18 = c9113zb18;
                    f9 = f9;
                    interfaceC1367Nd121 = interfaceC1367Nd121;
                    c0767Hj02 = c0767Hj02;
                }
                float f10 = f9;
                C9113zb1 c9113zb19 = c9113zb18;
                TO to9 = to8;
                interfaceC1367Nd1 = interfaceC1367Nd121;
                C0767Hj0 c0767Hj03 = c0767Hj02;
                to.u();
                AbstractC8216w03.a(to9, d.f(c9113zb19, 20));
                if (h(interfaceC1367Nd15)) {
                    c2553Yo = c2553Yo2;
                    f = f10;
                    to9.b0(563494672);
                    String g3 = p13.g(R.string.toolsui_pc_end_call, to9);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    OV0.a(g3, new C2047Tr1(c3534dI14, interfaceC1367Nd15, 1), d.e(c9113zb19), null, false, C1589Ph.c().o, to, 384, 24);
                    if (TX2.b(c3534dI14.r(), "duet")) {
                        to9.b0(563827550);
                        AbstractC8216w03.a(to9, d.f(c9113zb19, f8));
                        f2 = f8;
                        i2 = 8;
                        c9113zb1 = c9113zb19;
                        c3534dI1 = c3534dI14;
                        to2 = to9;
                        AbstractC6028nG.g(new C2047Tr1(c3534dI14, interfaceC1367Nd18, 2), d.e(c9113zb19), false, null, null, null, null, null, null, AbstractC1416Np2.o(502906024, to9, new C1689Qg(interfaceC1367Nd18, 16)), to, 805306416, 508);
                        String g4 = p13.g(R.string.toolsui_pc_both_quiet, to2);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(g4, a.q(c9113zb1, 0.0f, 6, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 48, 0, 65528);
                        to.u();
                    } else {
                        f2 = f8;
                        i2 = 8;
                        c9113zb1 = c9113zb19;
                        c3534dI1 = c3534dI14;
                        to2 = to9;
                        to2.b0(564608998);
                        String g5 = p13.g(R.string.toolsui_pc_call_live, to2);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(g5, a.q(c9113zb1, 0.0f, 6, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 48, 0, 65528);
                        to.u();
                    }
                    to.u();
                } else {
                    to9.b0(561990676);
                    if (((Boolean) interfaceC1367Nd17.getValue()).booleanValue() || ((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) {
                        to9.b0(-1505890481);
                        i8 = R.string.toolsui_pc_calling;
                    } else {
                        to9.b0(-1505888913);
                        i8 = R.string.toolsui_pc_call_pc;
                    }
                    String g6 = p13.g(i8, to9);
                    to.u();
                    c2553Yo = c2553Yo2;
                    f = f10;
                    OV0.a(g6, new C2047Tr1(c3534dI14, interfaceC1367Nd17, 3), d.e(c9113zb19), M03.n(), false, 0L, to, 384, 48);
                    to.b0(-1505876919);
                    if (((Boolean) interfaceC1367Nd17.getValue()).booleanValue()) {
                        f6 = f8;
                        AbstractC8216w03.a(to, d.f(c9113zb19, f6));
                        i9 = 8;
                        c3534dI13 = c3534dI14;
                        c9113zb15 = c9113zb19;
                        AbstractC6028nG.g(new C2047Tr1(c3534dI14, interfaceC1367Nd17, 0), d.e(c9113zb19), false, null, null, null, null, null, null, EN.f, to, 805306416, 508);
                    } else {
                        i9 = 8;
                        c3534dI13 = c3534dI14;
                        c9113zb15 = c9113zb19;
                        f6 = f8;
                    }
                    to.u();
                    if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) {
                        String g7 = p13.g(R.string.toolsui_pc_cold_start, to);
                        C1589Ph.a.a();
                        c = 6;
                        AbstractC2020Tk2.b(g7, a.q(c9113zb15, 0.0f, 6, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 48, 0, 65016);
                    } else {
                        c = 6;
                    }
                    to.u();
                    c9113zb1 = c9113zb15;
                    to2 = to;
                    i2 = i9;
                    c3534dI1 = c3534dI13;
                    f2 = f6;
                }
                AbstractC2020Tk2.b(IB0.h(c9113zb1, f7, to2, R.string.toolsui_pc_ask_title, to2), null, K03.g(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
                String str2 = (String) AbstractC4244g8.i(c9113zb1, f2, to2, interfaceC1367Nd116);
                InterfaceC0216Cb1 e19 = d.e(c9113zb1);
                to2.b0(-1505792656);
                Object Q4 = to.Q();
                if (Q4 == c0767Hj03) {
                    Q4 = new TR0(interfaceC1367Nd116, 12);
                    to2.l0(Q4);
                }
                to.u();
                AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q4, e19, false, false, null, EN.g, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, to, 1573296, 12582912, 0, 4063160);
                AbstractC8216w03.a(to2, d.f(c9113zb1, f2));
                TO to10 = to2;
                C3534dI1 c3534dI15 = c3534dI1;
                AbstractC6028nG.c(new C6468p1(a, interfaceC1367Nd116, interfaceC1367Nd118, interfaceC1367Nd117, c3534dI1, context, 13), null, !((Boolean) interfaceC1367Nd118.getValue()).booleanValue(), null, null, null, null, null, null, EN.h, to, 805306368, 506);
                to10.b0(-1505745530);
                if (((Boolean) interfaceC1367Nd118.getValue()).booleanValue()) {
                    i4 = 10;
                    AbstractC8216w03.a(to10, d.f(c9113zb1, 10));
                    c9113zb12 = c9113zb1;
                    f3 = f7;
                    to3 = to10;
                    c3534dI12 = c3534dI15;
                    i3 = i2;
                    AbstractC7517tD1.a(null, K03.e().k, 0.0f, 0L, 0, to, 0, 29);
                } else {
                    c9113zb12 = c9113zb1;
                    f3 = f7;
                    to3 = to10;
                    c3534dI12 = c3534dI15;
                    i3 = i2;
                    i4 = 10;
                }
                to.u();
                to3.b0(-1505741868);
                if (!AbstractC2396Xa2.p((String) interfaceC1367Nd117.getValue())) {
                    c9113zb13 = c9113zb12;
                    f4 = f3;
                    i6 = i3;
                    to4 = to3;
                    i5 = i4;
                    AbstractC2020Tk2.b((String) AbstractC4244g8.i(c9113zb13, i4, to3, interfaceC1367Nd117), null, K03.h(), 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.w(), to, 0, 0, 65018);
                } else {
                    i5 = i4;
                    to4 = to3;
                    f4 = f3;
                    i6 = i3;
                    c9113zb13 = c9113zb12;
                }
                to.u();
                C3534dI1 c3534dI16 = c3534dI12;
                AbstractC5825mR2.d(c3534dI16, to4, i6);
                AbstractC5825mR2.c(0, to4);
                AbstractC8216w03.a(to4, d.f(c9113zb13, f4));
                AbstractC2020Tk2.b(p13.g(R.string.toolsui_pc_control, to4), null, K03.g(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
                AbstractC2020Tk2.b(p13.g(R.string.toolsui_pc_works_closed, to4), a.q(c9113zb13, 0.0f, 4, 0.0f, 0.0f, 13), K03.h(), 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 48, 0, 65016);
                float f11 = i5;
                AbstractC8216w03.a(to4, d.f(c9113zb13, f11));
                C2553Yo c2553Yo3 = c2553Yo;
                C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(f11), c2553Yo3, to4, 6);
                int b4 = AbstractC7216s03.b(to);
                InterfaceC3431ct1 B2 = to.B();
                InterfaceC0216Cb1 h3 = CP0.h(to4, c9113zb13);
                KO.f.getClass();
                C0995Jo0 a4 = JO.a();
                if (!(to.A() instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.E()) {
                    to4.m(a4);
                } else {
                    to.o0();
                }
                YQ2.c(to4, JO.c(), b3);
                YQ2.c(to4, JO.e(), B2);
                C6060nO b5 = JO.b();
                if (to.E() || !TX2.b(to.Q(), Integer.valueOf(b4))) {
                    AbstractC4244g8.n(b4, to4, b4, b5);
                }
                YQ2.c(to4, JO.d(), h3);
                TO to11 = to4;
                float f12 = f4;
                C9113zb1 c9113zb110 = c9113zb13;
                OV0.c(p13.g(R.string.toolsui_pc_status, to4), new C2255Vr1(a, interfaceC1367Nd119, interfaceC1367Nd120, c3534dI16, 0), null, null, !f(interfaceC1367Nd119), 0L, to, 0, 44);
                OV0.c(p13.g(R.string.toolsui_pc_wake, to11), new C2255Vr1(a, interfaceC1367Nd119, interfaceC1367Nd120, c3534dI16, 1), null, null, !f(interfaceC1367Nd119), 0L, to, 0, 44);
                OV0.c(p13.g(R.string.toolsui_pc_lock, to11), new C2255Vr1(a, interfaceC1367Nd119, interfaceC1367Nd120, c3534dI16, 2), null, null, !f(interfaceC1367Nd119), 0L, to, 0, 44);
                to.t();
                AbstractC8216w03.a(to11, d.f(c9113zb110, f11));
                C8803yM1 b6 = AbstractC8553xM1.b(AbstractC3385ci.g(f11), c2553Yo3, to11, 6);
                int b7 = AbstractC7216s03.b(to);
                InterfaceC3431ct1 B3 = to.B();
                InterfaceC0216Cb1 h4 = CP0.h(to11, c9113zb110);
                C0995Jo0 a5 = JO.a();
                if (!(to.A() instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.E()) {
                    to11.m(a5);
                } else {
                    to.o0();
                }
                YQ2.c(to11, JO.c(), b6);
                YQ2.c(to11, JO.e(), B3);
                C6060nO b8 = JO.b();
                if (to.E() || !TX2.b(to.Q(), Integer.valueOf(b7))) {
                    AbstractC4244g8.n(b7, to11, b7, b8);
                }
                YQ2.c(to11, JO.d(), h4);
                OV0.c("Vol −", new C2255Vr1(a, interfaceC1367Nd119, interfaceC1367Nd120, c3534dI16, 3), null, null, !f(interfaceC1367Nd119), 0L, to, 6, 44);
                OV0.c("Vol +", new C2255Vr1(a, interfaceC1367Nd119, interfaceC1367Nd120, c3534dI16, 4), null, null, !f(interfaceC1367Nd119), 0L, to, 6, 44);
                OV0.c(p13.g(R.string.toolsui_pc_sleep, to11), new C2255Vr1(a, interfaceC1367Nd119, interfaceC1367Nd120, c3534dI16, 5), null, null, !f(interfaceC1367Nd119), 0L, to, 0, 44);
                to.t();
                AbstractC8216w03.a(to11, d.f(c9113zb110, f11));
                C8803yM1 b9 = AbstractC8553xM1.b(AbstractC3385ci.g(f11), c2553Yo3, to11, 6);
                int b10 = AbstractC7216s03.b(to);
                InterfaceC3431ct1 B4 = to.B();
                InterfaceC0216Cb1 h5 = CP0.h(to11, c9113zb110);
                C0995Jo0 a6 = JO.a();
                if (!(to.A() instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.E()) {
                    to11.m(a6);
                } else {
                    to.o0();
                }
                YQ2.c(to11, JO.c(), b9);
                YQ2.c(to11, JO.e(), B4);
                C6060nO b11 = JO.b();
                if (to.E() || !TX2.b(to.Q(), Integer.valueOf(b10))) {
                    AbstractC4244g8.n(b10, to11, b10, b11);
                }
                YQ2.c(to11, JO.d(), h5);
                OV0.c(p13.g(R.string.toolsui_pc_shut_down, to11), new C2255Vr1(a, interfaceC1367Nd119, interfaceC1367Nd120, c3534dI16, 6), null, null, !f(interfaceC1367Nd119), 0L, to, 0, 44);
                OV0.c(p13.g(R.string.toolsui_common_cancel, to11), new C2255Vr1(a, interfaceC1367Nd119, interfaceC1367Nd120, c3534dI16, 7), null, null, !f(interfaceC1367Nd119), 0L, to, 0, 44);
                to.t();
                to11.b0(-1505659733);
                if (f(interfaceC1367Nd119)) {
                    AbstractC8216w03.a(to11, d.f(c9113zb110, f11));
                    AbstractC7517tD1.a(null, K03.e().k, 0.0f, 0L, 0, to, 0, 29);
                }
                to.u();
                to11.b0(-1505655888);
                if (!AbstractC2396Xa2.p((String) interfaceC1367Nd120.getValue())) {
                    f5 = f12;
                    c9113zb14 = c9113zb110;
                    to5 = to11;
                    AbstractC2020Tk2.b((String) AbstractC4244g8.i(c9113zb110, f11, to11, interfaceC1367Nd120), null, K03.h(), 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.w(), to, 0, 0, 65018);
                } else {
                    c9113zb14 = c9113zb110;
                    f5 = f12;
                    to5 = to11;
                }
                to.u();
                AbstractC8216w03.a(to5, d.f(c9113zb14, f5));
                AbstractC2020Tk2.b(p13.g(R.string.toolsui_pc_memory_sync, to5), null, K03.h(), 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65018);
                AbstractC8216w03.a(to5, d.f(c9113zb14, f));
                AbstractC6028nG.g(new C6468p1(a, interfaceC1367Nd111, c4971j2, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd1), null, !c(interfaceC1367Nd111), null, null, null, null, null, null, EN.i, to, 805306368, 506);
                to.u();
                i7 = 16;
            } else {
                to.b0(554753788);
                AbstractC2020Tk2.b(p13.g(R.string.toolsui_pc_link_intro, to), a.q(c9113zb17, 0.0f, f8, 0.0f, 0.0f, 13), K03.h(), 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 48, 0, 65016);
                OV0.a(IB0.h(c9113zb17, 20, to, R.string.toolsui_pc_scan_qr, to), interfaceC0439Ef0, d.e(c9113zb17), AbstractC7835uU1.c(), false, 0L, to, ((i12 << 3) & 112) | 384, 48);
                AbstractC2020Tk2.b(IB0.h(c9113zb17, 18, to, R.string.toolsui_pc_or_email, to), null, K03.h(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                float f13 = 12;
                String str3 = (String) AbstractC4244g8.i(c9113zb17, f13, to, interfaceC1367Nd19);
                C6013nC0 c6013nC0 = new C6013nC0(0, null, 6, 0, 123);
                InterfaceC0216Cb1 e20 = d.e(c9113zb17);
                to.b0(-1506107310);
                Object Q5 = to.Q();
                if (Q5 == c0767Hj0) {
                    Q5 = new TR0(interfaceC1367Nd19, 11);
                    to.l0(Q5);
                }
                to.u();
                AbstractC6028nG.i(str3, (InterfaceC0543Ff0) Q5, e20, false, false, null, EN.a, null, null, null, null, null, null, false, null, c6013nC0, null, true, 0, 0, null, null, to, 1573296, 12779520, 0, 4030392);
                float f14 = 10;
                String str4 = (String) AbstractC4244g8.i(c9113zb17, f14, to, interfaceC1367Nd110);
                C4923iq1 c4923iq1 = new C4923iq1();
                C6013nC0 c6013nC02 = new C6013nC0(0, null, 7, 0, 123);
                InterfaceC0216Cb1 e21 = d.e(c9113zb17);
                to.b0(-1506097291);
                Object Q6 = to.Q();
                if (Q6 == c0767Hj0) {
                    Q6 = new TR0(interfaceC1367Nd110, 13);
                    to.l0(Q6);
                }
                to.u();
                AbstractC6028nG.i(str4, (InterfaceC0543Ff0) Q6, e21, false, false, null, EN.b, null, null, null, null, null, null, false, c4923iq1, c6013nC02, null, true, 0, 0, null, null, to, 1573296, 12779520, 0, 4014008);
                AbstractC8216w03.a(to, d.f(c9113zb17, 16));
                C8803yM1 b12 = AbstractC8553xM1.b(AbstractC3385ci.g(f13), c2553Yo2, to, 6);
                int b13 = AbstractC7216s03.b(to);
                InterfaceC3431ct1 B5 = to.B();
                InterfaceC0216Cb1 h6 = CP0.h(to, c9113zb17);
                C0995Jo0 a7 = JO.a();
                if (!(to.A() instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.E()) {
                    to.m(a7);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.c(), b12);
                YQ2.c(to, JO.e(), B5);
                C6060nO b14 = JO.b();
                if (to.E() || !TX2.b(to.Q(), Integer.valueOf(b13))) {
                    AbstractC4244g8.n(b13, to, b13, b14);
                }
                YQ2.c(to, JO.d(), h6);
                OV0.a(p13.g(R.string.toolsui_pc_login, to), new C2463Xr1(context, a, interfaceC1367Nd19, interfaceC1367Nd110, interfaceC1367Nd112, interfaceC1367Nd111, c4971j2, interfaceC1367Nd13, interfaceC1367Nd14, 0), null, null, !c(interfaceC1367Nd111), 0L, to, 0, 44);
                OV0.c(p13.g(R.string.toolsui_pc_create_account, to), new C2463Xr1(context, a, interfaceC1367Nd19, interfaceC1367Nd110, interfaceC1367Nd112, interfaceC1367Nd111, c4971j2, interfaceC1367Nd13, interfaceC1367Nd14, 1), null, null, !c(interfaceC1367Nd111), 0L, to, 0, 44);
                to.t();
                AbstractC8216w03.a(to, d.f(c9113zb17, f14));
                if (e(interfaceC1367Nd113)) {
                    to.b0(558778146);
                    AbstractC2020Tk2.b(IB0.h(c9113zb17, 6, to, R.string.toolsui_pc_enter_code, to), null, K03.h(), 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65018);
                    String str5 = (String) AbstractC4244g8.i(c9113zb17, f14, to, interfaceC1367Nd114);
                    C6013nC0 c6013nC03 = new C6013nC0(0, null, 3, 0, 123);
                    InterfaceC0216Cb1 e22 = d.e(c9113zb17);
                    to.b0(-1505987626);
                    Object Q7 = to.Q();
                    if (Q7 == c0767Hj0) {
                        Q7 = new TR0(interfaceC1367Nd114, 14);
                        to.l0(Q7);
                    }
                    to.u();
                    AbstractC6028nG.i(str5, (InterfaceC0543Ff0) Q7, e22, false, false, null, EN.d, null, null, null, null, null, null, false, null, c6013nC03, null, true, 0, 0, null, null, to, 1573296, 12779520, 0, 4030392);
                    String str6 = (String) AbstractC4244g8.i(c9113zb17, f14, to, interfaceC1367Nd115);
                    C4923iq1 c4923iq12 = new C4923iq1();
                    C6013nC0 c6013nC04 = new C6013nC0(0, null, 7, 0, 123);
                    InterfaceC0216Cb1 e23 = d.e(c9113zb17);
                    to.b0(-1505976200);
                    Object Q8 = to.Q();
                    if (Q8 == c0767Hj0) {
                        Q8 = new TR0(interfaceC1367Nd115, 15);
                        to.l0(Q8);
                    }
                    to.u();
                    AbstractC6028nG.i(str6, (InterfaceC0543Ff0) Q8, e23, false, false, null, EN.e, null, null, null, null, null, null, false, c4923iq12, c6013nC04, null, true, 0, 0, null, null, to, 1573296, 12779520, 0, 4014008);
                    AbstractC8216w03.a(to, d.f(c9113zb17, f13));
                    C8803yM1 b15 = AbstractC8553xM1.b(AbstractC3385ci.g(f13), c2553Yo2, to, 6);
                    int b16 = AbstractC7216s03.b(to);
                    InterfaceC3431ct1 B6 = to.B();
                    InterfaceC0216Cb1 h7 = CP0.h(to, c9113zb17);
                    C0995Jo0 a8 = JO.a();
                    if (!(to.A() instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.E()) {
                        to.m(a8);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.c(), b15);
                    YQ2.c(to, JO.e(), B6);
                    C6060nO b17 = JO.b();
                    if (to.E() || !TX2.b(to.Q(), Integer.valueOf(b16))) {
                        AbstractC4244g8.n(b16, to, b16, b17);
                    }
                    YQ2.c(to, JO.d(), h7);
                    String g8 = p13.g(R.string.toolsui_pc_set_new_pw, to);
                    boolean z = !c(interfaceC1367Nd111);
                    T20 t20 = new T20(context, a, interfaceC1367Nd114, interfaceC1367Nd115, interfaceC1367Nd112, interfaceC1367Nd111, c4971j2, interfaceC1367Nd19, interfaceC1367Nd113, interfaceC1367Nd110, interfaceC1367Nd13, interfaceC1367Nd14);
                    c9113zb16 = c9113zb17;
                    i11 = 16;
                    to7 = to;
                    OV0.a(g8, t20, null, null, z, 0L, to, 0, 44);
                    String g9 = p13.g(R.string.toolsui_common_back, to7);
                    boolean z2 = !c(interfaceC1367Nd111);
                    to7.b0(261287205);
                    Object Q9 = to.Q();
                    if (Q9 == c0767Hj0) {
                        interfaceC1367Nd12 = interfaceC1367Nd112;
                        Q9 = new C3131bh(interfaceC1367Nd113, interfaceC1367Nd12, 8);
                        to7.l0(Q9);
                    } else {
                        interfaceC1367Nd12 = interfaceC1367Nd112;
                    }
                    to.u();
                    OV0.c(g9, (InterfaceC0439Ef0) Q9, null, null, z2, 0L, to, 48, 44);
                    to.t();
                    to.u();
                } else {
                    to.b0(557138773);
                    RX2.c(new C4316gQ(context, a, interfaceC1367Nd19, interfaceC1367Nd112, interfaceC1367Nd111, c4971j2, interfaceC1367Nd113), null, false, null, null, null, null, null, null, EN.c, to, 805306368, 510);
                    to.u();
                    c9113zb16 = c9113zb17;
                    i11 = 16;
                    to7 = to;
                    interfaceC1367Nd12 = interfaceC1367Nd112;
                }
                to.u();
                i7 = i11;
                c9113zb14 = c9113zb16;
                to5 = to7;
                interfaceC1367Nd1 = interfaceC1367Nd12;
            }
            AbstractC8216w03.a(to5, d.f(c9113zb14, i7));
            to5.b0(-1505622304);
            if (c(interfaceC1367Nd111)) {
                C1589Ph.a.a();
                to6 = to5;
                AbstractC7517tD1.a(null, C1589Ph.c().k, 0.0f, 0L, 0, to, 0, 29);
            } else {
                to6 = to5;
            }
            to.u();
            to6.b0(-1505620017);
            if (!AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue())) {
                String str7 = (String) interfaceC1367Nd1.getValue();
                C1589Ph.a.a();
                AbstractC2020Tk2.b(str7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65018);
            }
            to.u();
            to.t();
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.e(new H4(i, 11, interfaceC0439Ef0));
        }
    }

    public static final boolean c(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static final void d(InterfaceC1367Nd1 interfaceC1367Nd1, boolean z) {
        interfaceC1367Nd1.setValue(Boolean.valueOf(z));
    }

    public static final boolean e(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static final boolean f(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static final List g(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return (List) interfaceC1367Nd1.getValue();
    }

    public static final boolean h(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static final void i(C3530dH1 c3530dH1, TG tg, Q7 q7, XX1 xx1, TO to, int i) {
        to.d0(-421987090);
        j(AbstractC1416Np2.o(574831688, to, new C8225w3(c3530dH1, xx1, q7, tg)), to, 6);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) c3530dH1, (Object) tg, (Serializable) q7, (InterfaceC0439Ef0) xx1, i, 20);
        }
    }

    public static final void j(C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(769537755);
        if ((i & 14) == 0) {
            i2 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
            C6054nM1 b = AbstractC6304oM1.b(20);
            C1589Ph.a.a();
            AbstractC6028nG.f(d, b, HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(19709263, to, new C0357Dk2(c5802mM, 3)), to, 196614);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new OF0(c5802mM, i, 1);
        }
    }

    public static final void k(C0801Hr2 c0801Hr2, boolean z, Boolean bool, C6614pb1 c6614pb1, TO to, int i) {
        int i2;
        to.d0(-1258821121);
        if ((i & 14) == 0) {
            i2 = (to.g(c0801Hr2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(bool) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(c6614pb1) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            j(AbstractC1416Np2.o(-2062360487, to, new G4(c0801Hr2, bool, c6614pb1, z)), to, 6);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(c0801Hr2, z, bool, c6614pb1, i, 12);
        }
    }

    public static final void l(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C3534dI1 c3534dI1, String str) {
        interfaceC1367Nd1.setValue(Boolean.TRUE);
        interfaceC1367Nd12.setValue("");
        KX2.d(interfaceC7329sT, null, 0, new C3177bs1(c3534dI1, str, interfaceC1367Nd12, interfaceC1367Nd1, null), 3);
    }

    public static final void m(Context context, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C4971j2 c4971j2, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, boolean z) {
        if (AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue()) || AbstractC2396Xa2.p((String) interfaceC1367Nd12.getValue())) {
            interfaceC1367Nd13.setValue(AbstractC8320wQ2.h(context, R.string.toolsui_pc_enter_email_pw, new Object[0]));
            return;
        }
        d(interfaceC1367Nd14, true);
        interfaceC1367Nd13.setValue("");
        KX2.d(interfaceC7329sT, null, 0, new C2926as1(z, c4971j2, context, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd13, interfaceC7329sT, interfaceC1367Nd16, null), 3);
    }

    public static final void n(InterfaceC7329sT interfaceC7329sT, C4971j2 c4971j2, InterfaceC1367Nd1 interfaceC1367Nd1) {
        KX2.d(interfaceC7329sT, null, 0, new C3427cs1(c4971j2, interfaceC1367Nd1, null), 3);
    }

    public static final void o(String str, String str2, TO to, int i) {
        int i2;
        to.d0(1115793481);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C2449Xo c2449Xo = C7363sb1.b0;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 48);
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to, (i3 >> 3) & 14, 0, 65530);
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().q, UO2.d(10.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, (i3 & 14) | 3072, 0, 131058);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new EG0(i, 7, str, str2);
        }
    }

    public static final String p(Object obj, String str) {
        int i;
        Throwable a = SK1.a(obj);
        ZI0 zi0 = a instanceof ZI0 ? (ZI0) a : null;
        return (zi0 == null || (i = zi0.N) == 0) ? str : IB0.b(i);
    }

    public static final boolean q(int i, int i2) {
        return i == i2;
    }

    public static final C6315oP0 r(H2 h2, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        to.c0(-1408504823);
        AbstractC6217o03.m(h2, to);
        Object m = AbstractC6217o03.m(interfaceC0543Ff0, to);
        Object obj = (String) AbstractC9098zX2.b(new Object[0], null, C7711u.T, to, 3072, 6);
        C4061fP c4061fP = QK0.a;
        to.c0(1418020823);
        Q2 q2 = (Q2) to.l(QK0.a);
        if (q2 == null) {
            Object obj2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            while (true) {
                if (!(obj2 instanceof ContextWrapper)) {
                    obj2 = null;
                    break;
                }
                if (obj2 instanceof Q2) {
                    break;
                }
                obj2 = ((ContextWrapper) obj2).getBaseContext();
            }
            q2 = (Q2) obj2;
        }
        to.r(false);
        if (q2 == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner".toString());
        }
        AbstractActivityC3798eM abstractActivityC3798eM = (AbstractActivityC3798eM) q2;
        to.c0(-1672765924);
        Object Q = to.Q();
        Object obj3 = OO.a;
        if (Q == obj3) {
            Q = new Object();
            to.l0(Q);
        }
        I2 i2 = (I2) Q;
        to.r(false);
        to.c0(-1672765850);
        Object Q2 = to.Q();
        if (Q2 == obj3) {
            Q2 = new C6315oP0(i2);
            to.l0(Q2);
        }
        C6315oP0 c6315oP0 = (C6315oP0) Q2;
        to.r(false);
        to.c0(-1672765582);
        boolean g = to.g(i2);
        Object obj4 = abstractActivityC3798eM.V;
        boolean g2 = to.g(obj4) | g | to.g(obj) | to.g(h2) | to.g(m);
        Object Q3 = to.Q();
        if (g2 || Q3 == obj3) {
            Object p2 = new P2(i2, obj4, obj, h2, m, 0);
            to.l0(p2);
            Q3 = p2;
        }
        InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) Q3;
        to.r(false);
        boolean g3 = to.g(h2) | to.g(obj) | to.g(obj4);
        Object Q4 = to.Q();
        if (g3 || Q4 == obj3) {
            Q4 = new C8599xY(interfaceC0543Ff02);
            to.l0(Q4);
        }
        to.r(false);
        return c6315oP0;
    }

    public static String s(int i) {
        if (q(i, 0)) {
            return "Blocking";
        }
        if (q(i, 1)) {
            return "Optional";
        }
        if (q(i, 2)) {
            return "Async";
        }
        return "Invalid(value=" + i + ')';
    }
}
