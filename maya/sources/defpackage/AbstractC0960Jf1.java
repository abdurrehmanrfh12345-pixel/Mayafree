package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: Jf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0960Jf1 {
    public static final List a = TK.m(new ZK(AbstractC5216k03.d(4294926290L)), new ZK(AbstractC5216k03.d(4290276351L)), new ZK(AbstractC5216k03.d(4284134655L)), new ZK(AbstractC5216k03.d(4294933176L)));

    public static final void a(float f, TO to, int i) {
        int i2;
        to.d0(1061404293);
        if ((i & 14) == 0) {
            i2 = (to.d(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            FX2.a(d.f(d.p(C9113zb1.b, 190), 10), null, false, AbstractC1416Np2.o(-748553125, to, new AG(f, 1)), to, 3078);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0752Hf1(f, i);
        }
    }

    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        C2945ax0 c2945ax0;
        to.d0(2005247478);
        if ((((i & 14) == 0 ? (to.g(interfaceC0216Cb1) ? 4 : 2) | i : i) & 11) == 2 && to.F()) {
            to.V();
        } else {
            C3696dx0 e = BX2.e(0, to, "neonSplash");
            C2945ax0 a2 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(6000, 0, AbstractC5473l20.d, 2), 0, 6), "clock", to, 29112, 0);
            XT xt = AbstractC5473l20.a;
            C2945ax0 a3 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1600, 0, xt, 2), 2, 4), "breath", to, 29112, 0);
            C2945ax0 a4 = BX2.a(e, 1.04f, 1.13f, AbstractC4833iT2.m(AbstractC4833iT2.q(9000, 0, xt, 2), 2, 4), "zoom", to, 29112, 0);
            C2945ax0 a5 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1400, 0, xt, 2), 0, 6), "bar", to, 29112, 0);
            to.b0(1001708717);
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = AbstractC6209nz0.a(0.0f);
                to.l0(Q);
            }
            C1569Pc c1569Pc = (C1569Pc) Q;
            to.r(false);
            AbstractC6793qJ2.e(to, new C0856If1(c1569Pc, null), C0589Fq2.a);
            to.b0(1001713099);
            Object Q2 = to.Q();
            float f = 0.6f;
            if (Q2 == obj) {
                MF2 a6 = AbstractC9086zU2.a(7);
                int i2 = 11;
                ArrayList arrayList = new ArrayList(11);
                int i3 = 0;
                while (i3 < i2) {
                    float d = (a6.d() * 0.88f) + 0.06f;
                    float d2 = (a6.d() * 13.0f) + 9.0f;
                    float d3 = (a6.d() * 0.8f) + f;
                    float d4 = a6.d();
                    float d5 = (a6.d() * 14.0f) + 6.0f;
                    List list = a;
                    arrayList.add(new C2546Ym0(d, d2, d3, d4, d5, ((ZK) list.get(i3 % list.size())).a));
                    i3++;
                    a5 = a5;
                    i2 = 11;
                    f = 0.6f;
                }
                c2945ax0 = a5;
                to.l0(arrayList);
                Q2 = arrayList;
            } else {
                c2945ax0 = a5;
            }
            List list2 = (List) Q2;
            Object k = AbstractC2628Zg2.k(1001714442, to, false);
            if (k == obj) {
                MF2 a7 = AbstractC9086zU2.a(21);
                ArrayList arrayList2 = new ArrayList(22);
                for (int i4 = 0; i4 < 22; i4++) {
                    arrayList2.add(new C8752y92((a7.d() * 0.9f) + 0.05f, (a7.d() * 0.3f) + 0.02f, (a7.d() * 2.4f) + 1.2f, a7.d()));
                }
                to.l0(arrayList2);
                k = arrayList2;
            }
            List list3 = (List) k;
            to.r(false);
            FillElement fillElement = d.c;
            InterfaceC0216Cb1 f2 = LZ2.f(interfaceC0216Cb1.k(fillElement), PO2.a);
            I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, f2);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, e2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            b bVar = b.a;
            AbstractC1519Op1 d6 = NQ2.d(R.drawable.splash_neon_night, to);
            q13 q13Var = JR.a;
            C9113zb1 c9113zb1 = C9113zb1.b;
            AbstractC4088fV2.a(d6, null, a.a(fillElement, new C80(28, c1569Pc, a4)), null, q13Var, 0.0f, null, to, 24632, 104);
            FY2.a(fillElement, new C5480l4(list3, list2, a3, a2, 23), to, 6);
            InterfaceC0216Cb1 a8 = AbstractC6829qS2.a(androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.a.q(XT2.c(d.d(bVar.b(c9113zb1, C7363sb1.V), 1.0f)), 0.0f, 0.0f, 0.0f, 54, 7), 0.0f, (1.0f - ((Number) c1569Pc.d()).floatValue()) * 24, 1), ((Number) c1569Pc.d()).floatValue());
            C7547tL a9 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, a8);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, a9);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            long b = ZK.b((((Number) a3.Q.getValue()).floatValue() * 0.45f) + 0.55f, AbstractC5216k03.d(4285511935L));
            String upperCase = p13.g(R.string.shell_app_brand_maya, to).toUpperCase(Locale.ROOT);
            C0639Gd0 c0639Gd0 = AbstractC2734a61.a;
            AbstractC2020Tk2.b(upperCase, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new C6655pl2(AbstractC5216k03.d(4294113023L), UO2.e(52), C3370ce0.W, c0639Gd0, UO2.e(14), new C4601hY1((((Number) a3.Q.getValue()).floatValue() * 22.0f) + 28.0f, b, 0L), 3, 0L, null, 16736088), to, 0, 0, 65534);
            AbstractC2020Tk2.b(IB0.h(c9113zb1, 6, to, R.string.shell_app_splash_loading, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new C6655pl2(AbstractC5216k03.d(4290761983L), UO2.e(14), C3370ce0.V, c0639Gd0, UO2.d(1.5d), new C4601hY1(14.0f, ZK.b(0.6f, AbstractC5216k03.d(4294930392L)), 0L), 0, 0L, null, 16768856), to, 0, 0, 65534);
            AbstractC8216w03.a(to, d.f(c9113zb1, 22));
            a(((Number) c2945ax0.Q.getValue()).floatValue(), to, 0);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5175jr(interfaceC0216Cb1, i, 7);
        }
    }
}
