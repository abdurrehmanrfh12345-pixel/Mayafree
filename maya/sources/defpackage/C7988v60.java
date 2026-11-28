package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: v60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7988v60 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7988v60(C8400wk2 c8400wk2, boolean z, C7121rd1 c7121rd1) {
        super(3);
        this.O = 5;
        this.Q = c8400wk2;
        this.P = z;
        this.R = c7121rd1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        String m;
        int i = 2;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean z2 = this.P;
        Object obj4 = this.R;
        Object obj5 = this.Q;
        switch (this.O) {
            case 0:
                K61 k61 = (K61) obj;
                F61 f61 = (F61) obj2;
                long j = ((JQ) obj3).a;
                float f = B60.a;
                int i2 = I03.i(((C2663Zp1) obj5).h(), j);
                int h = I03.h(((C2663Zp1) obj4).h(), j);
                int k = z2 ? i2 : JQ.k(j);
                if (!z2) {
                    i2 = JQ.i(j);
                }
                AbstractC8693xv1 b = f61.b(JQ.b(j, k, i2, 0, h, 4));
                return k61.o(b.N, b.O, I30.N, new C2189Vb(b, 5));
            case 1:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    to.b0(1812010903);
                    C3649dl0 c3649dl0 = (C3649dl0) obj5;
                    if (c3649dl0.b != null) {
                        InterfaceC0216Cb1 l = d.l(c9113zb1, AbstractC0443Eg0.h1);
                        long j2 = c3649dl0.b.a;
                        C6054nM1 c6054nM1 = AbstractC6304oM1.a;
                        InterfaceC0216Cb1 c = BX2.c(1, C0651Gg0.B, a.b(l, j2, c6054nM1), c6054nM1);
                        z = false;
                        AbstractC5426kr.a(c, to, 0);
                        AbstractC8216w03.a(to, d.p(c9113zb1, 6));
                    } else {
                        z = false;
                    }
                    to.r(z);
                    AbstractC8582xT2.b(c3649dl0.a, (C6655pl2) obj4, z2 ? C0651Gg0.s : C0651Gg0.i, null, 0, 0L, to, 0, 56);
                }
                return c0589Fq2;
            case 2:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                    return c0589Fq2;
                }
                float f2 = 16;
                InterfaceC0216Cb1 m2 = androidx.compose.foundation.layout.a.m(c9113zb1, f2);
                C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                int i3 = to2.P;
                InterfaceC3431ct1 n = to2.n();
                InterfaceC0216Cb1 h2 = CP0.h(to2, m2);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                boolean z3 = to2.a instanceof InterfaceC1693Qh;
                if (!z3) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    to2.m(c0995Jo0);
                } else {
                    to2.o0();
                }
                C6060nO c6060nO = JO.f;
                YQ2.c(to2, c6060nO, a);
                C6060nO c6060nO2 = JO.e;
                YQ2.c(to2, c6060nO2, n);
                C6060nO c6060nO3 = JO.g;
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                    AbstractC4244g8.n(i3, to2, i3, c6060nO3);
                }
                C6060nO c6060nO4 = JO.d;
                YQ2.c(to2, c6060nO4, h2);
                C6100nY c6100nY = (C6100nY) obj5;
                String str = c6100nY.a.b;
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to2, 0, 0, 65530);
                C7164ro0 c7164ro0 = c6100nY.a;
                String h3 = p13.h(R.string.toolsui_home_id, new Object[]{c7164ro0.a}, to2);
                List list = c7164ro0.e;
                String str2 = h3 + " • " + p13.f(R.plurals.toolsui_home_channels_n, list.size(), new Object[]{String.valueOf(list.size())}, to2);
                c1589Ph.a();
                AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                if (c7164ro0.g < 3) {
                    m = AT0.m(to2, 1195000376, R.string.toolsui_home_old_fw, to2, false);
                } else if (c7164ro0.h) {
                    to2.b0(1195003416);
                    m = p13.h(R.string.toolsui_home_default_pw, new Object[]{"admin"}, to2);
                    to2.r(false);
                } else {
                    m = AT0.m(to2, 1195006744, R.string.toolsui_home_has_pw, to2, false);
                }
                String str3 = m;
                c1589Ph.a();
                AbstractC2020Tk2.b(str3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                AbstractC8216w03.a(to2, d.f(c9113zb1, 10));
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
                int i4 = to2.P;
                InterfaceC3431ct1 n2 = to2.n();
                InterfaceC0216Cb1 h4 = CP0.h(to2, c9113zb1);
                if (!z3) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    to2.m(c0995Jo0);
                } else {
                    to2.o0();
                }
                YQ2.c(to2, c6060nO, b2);
                YQ2.c(to2, c6060nO2, n2);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                    AbstractC4244g8.n(i4, to2, i4, c6060nO3);
                }
                YQ2.c(to2, c6060nO4, h4);
                float f3 = 12;
                C6054nM1 b3 = AbstractC6304oM1.b(f3);
                C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                c1589Ph.a();
                AbstractC6028nG.c((InterfaceC0439Ef0) obj4, null, !z2, b3, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to2, 14), null, null, null, null, AbstractC7555tN.c, to2, 805306368, 482);
                to2.b0(753380212);
                if (z2) {
                    AbstractC8216w03.a(to2, d.p(c9113zb1, f3));
                    c1589Ph.a();
                    AbstractC7517tD1.a(d.l(c9113zb1, f2), C1589Ph.c().k, 2, 0L, 0, to2, 390, 24);
                }
                AbstractC8232w42.k(to2, false, true, true);
                return c0589Fq2;
            case 3:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj4;
                    boolean z4 = z2 || ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                    to3.b0(214886302);
                    if (!z2 && ((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                        AbstractC5106jZ2.a(p13.g(R.string.shell_setup_battery_missing, to3), null, EnumC2685Zv.O, to3, 384, 2);
                        AbstractC8216w03.a(to3, d.f(c9113zb1, X51.b));
                    }
                    to3.r(false);
                    OV0.a(p13.g(R.string.shell_setup_finish, to3), (InterfaceC0439Ef0) obj5, d.d(c9113zb1, 1.0f), M03.q(), z4, 0L, to3, 384, 32);
                    if (!z4) {
                        String h5 = IB0.h(c9113zb1, X51.a, to3, R.string.shell_setup_finish_needs_battery, to3);
                        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(h5, d.d(c9113zb1, 1.0f), C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I, to3, 48, 0, 65016);
                    }
                }
                return c0589Fq2;
            case 4:
                ((Number) obj3).intValue();
                W02.a.a((C7121rd1) obj5, null, (R02) obj4, this.P, 0L, (TO) obj2, 196608);
                return c0589Fq2;
            default:
                TO to4 = (TO) obj2;
                ((Number) obj3).intValue();
                to4.b0(805428266);
                C8400wk2 c8400wk2 = (C8400wk2) obj5;
                boolean z5 = ((EnumC2135Un1) c8400wk2.e.getValue()) == EnumC2135Un1.N || !(to4.l(AbstractC3560dP.l) == HD0.O);
                boolean g = to4.g(c8400wk2);
                Object Q = to4.Q();
                Object obj6 = OO.a;
                if (g || Q == obj6) {
                    Q = new C0121Bd2(c8400wk2, 4);
                    to4.l0(Q);
                }
                InterfaceC1367Nd1 m3 = AbstractC6217o03.m((InterfaceC0543Ff0) Q, to4);
                Object Q2 = to4.Q();
                if (Q2 == obj6) {
                    Object xv = new XV(new DX(m3, i));
                    to4.l0(xv);
                    Q2 = xv;
                }
                InterfaceC8069vQ1 interfaceC8069vQ1 = (InterfaceC8069vQ1) Q2;
                boolean g2 = to4.g(interfaceC8069vQ1) | to4.g(c8400wk2);
                Object Q3 = to4.Q();
                if (g2 || Q3 == obj6) {
                    Q3 = new C8150vk2(interfaceC8069vQ1, c8400wk2);
                    to4.l0(Q3);
                }
                InterfaceC0216Cb1 b4 = androidx.compose.foundation.gestures.a.b(C9113zb1.b, (C8150vk2) Q3, (EnumC2135Un1) c8400wk2.e.getValue(), null, z2 && c8400wk2.b.h() != 0.0f, z5, null, (C7121rd1) obj4, null);
                to4.r(false);
                return b4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7988v60(Object obj, Object obj2, boolean z, int i) {
        super(3);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7988v60(boolean z, Object obj, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(3);
        this.O = i;
        this.P = z;
        this.Q = obj;
        this.R = interfaceC1367Nd1;
    }
}
