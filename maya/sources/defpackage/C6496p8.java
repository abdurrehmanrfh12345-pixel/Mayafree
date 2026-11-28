package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: p8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6496p8 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6496p8(int i, Set set, Set set2, C8060vO0 c8060vO0, PM0 pm0, ArrayList arrayList, int i2) {
        super(3);
        this.P = i;
        this.R = set;
        this.S = set2;
        this.T = c8060vO0;
        this.U = pm0;
        this.V = arrayList;
        this.Q = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x02c5, code lost:
    
        if (defpackage.TX2.b(r1.Q(), java.lang.Integer.valueOf(r12)) == false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object obj4;
        Object obj5;
        Set set;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj6 = this.T;
        Object obj7 = this.R;
        int i = this.Q;
        Object obj8 = this.V;
        Object obj9 = this.U;
        C9113zb1 c9113zb1 = C9113zb1.b;
        Object obj10 = this.S;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                    return c0589Fq2;
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj6;
                FU2.c((IW1) obj7, (C3233c6) obj10, this.P, (C8758yB0) interfaceC0439Ef0, to, 3080);
                AbstractC8216w03.a(to, d.f(c9113zb1, JZ2.i() ? 12 : 6));
                to.b0(-1117751395);
                boolean i2 = JZ2.i();
                C3233c6 c3233c6 = (C3233c6) obj10;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj8;
                Context context = (Context) obj9;
                InterfaceC1693Qh interfaceC1693Qh = to.a;
                if (!i2) {
                    to.r(false);
                    C8758yB0 c8758yB0 = (C8758yB0) interfaceC0439Ef0;
                    AbstractC5106jZ2.f("Gemini voice", null, i == 1, new C5746m8(context, c8758yB0, 1), null, false, null, null, false, null, "voice_engine.mouth", to, 54, 6, 1008);
                    float f = 8;
                    AbstractC8216w03.a(to, d.f(c9113zb1, f));
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(f), C7363sb1.X, to, 6);
                    int i3 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, d);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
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
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to, i3, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    to.b0(-1617209962);
                    EnumC8867yc1[] values = EnumC8867yc1.values();
                    int length = values.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        EnumC8867yc1 enumC8867yc1 = values[i4];
                        String str = enumC8867yc1.O;
                        boolean z = ((EnumC8867yc1) interfaceC1367Nd1.getValue()) == enumC8867yc1;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        AbstractC5579lS2.b(str, z, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), new C6246o8(context, enumC8867yc1, c8758yB0, interfaceC1367Nd1, 0), to, 0);
                    }
                    to.r(false);
                    to.r(true);
                    AbstractC9070zQ2.a(c3233c6, c8758yB0, to, 0);
                    return c0589Fq2;
                }
                boolean z2 = i == 1;
                float f2 = 14;
                InterfaceC0216Cb1 p = a.p(JZ2.g(d.d(c9113zb1, 1.0f), z2 ? EnumC6528pG.R : EnumC6528pG.Q, 24), f2, 10, f2, f2);
                C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                int i5 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, p);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                boolean z3 = interfaceC1693Qh instanceof InterfaceC1693Qh;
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
                C6060nO c6060nO2 = JO.f;
                YQ2.c(to, c6060nO2, a);
                C6060nO c6060nO3 = JO.e;
                YQ2.c(to, c6060nO3, n2);
                C6060nO c6060nO4 = JO.g;
                if (!to.O) {
                    obj4 = "invalid weight 1.0; must be greater than zero";
                    break;
                } else {
                    obj4 = "invalid weight 1.0; must be greater than zero";
                }
                AbstractC4244g8.n(i5, to, i5, c6060nO4);
                C6060nO c6060nO5 = JO.d;
                YQ2.c(to, c6060nO5, h2);
                C8758yB0 c8758yB02 = (C8758yB0) interfaceC0439Ef0;
                InterfaceC0216Cb1 e = androidx.compose.foundation.a.e(d.h(d.d(c9113zb1, 1.0f), 48, 0.0f, 2), false, null, null, new C5746m8(context, c8758yB02, 0), 7);
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                int i6 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, e);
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
                YQ2.c(to, c6060nO2, b2);
                YQ2.c(to, c6060nO3, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to, i6, c6060nO4);
                }
                YQ2.c(to, c6060nO5, h3);
                C1854Rv0 c1854Rv0 = AbstractC6607pZ2.b;
                if (c1854Rv0 == null) {
                    C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.SettingsVoice", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i7 = AbstractC8936yt2.a;
                    L62 l62 = new L62(ZK.b);
                    C0622Fz d2 = AbstractC5894mj.d(8.0f, 24.0f, 8.0f, 24.0f);
                    d2.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    d2.r(0.0f);
                    d2.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    d2.i(0.0f);
                    d2.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    d2.r(0.0f);
                    d2.f(7.0f, 23.55f, 7.45f, 24.0f, 8.0f, 24.0f);
                    IB0.j(d2, 12.0f, 24.0f, 12.0f, 24.0f);
                    d2.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    d2.r(0.0f);
                    d2.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    d2.i(0.0f);
                    d2.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    d2.r(0.0f);
                    d2.f(11.0f, 23.55f, 11.45f, 24.0f, 12.0f, 24.0f);
                    IB0.j(d2, 16.0f, 24.0f, 16.0f, 24.0f);
                    d2.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    d2.r(0.0f);
                    d2.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    d2.i(0.0f);
                    d2.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    d2.r(0.0f);
                    d2.f(15.0f, 23.55f, 15.45f, 24.0f, 16.0f, 24.0f);
                    d2.e();
                    d2.l(9.0f, 10.0f);
                    d2.q(4.0f);
                    d2.g(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
                    d2.n(3.0f, 1.34f, 3.0f, 3.0f);
                    d2.r(6.0f);
                    d2.g(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
                    d2.m(9.0f, 11.66f, 9.0f, 10.0f);
                    d2.e();
                    d2.l(17.91f, 10.0f);
                    d2.g(0.61f, 0.0f, 1.09f, 0.54f, 1.0f, 1.14f);
                    d2.g(-0.49f, 3.0f, -2.89f, 5.34f, -5.91f, 5.78f);
                    d2.q(19.0f);
                    d2.g(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                    d2.i(0.0f);
                    d2.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                    d2.r(-2.08f);
                    d2.g(-3.02f, -0.44f, -5.42f, -2.78f, -5.91f, -5.78f);
                    d2.g(-0.1f, -0.6f, 0.39f, -1.14f, 1.0f, -1.14f);
                    d2.i(0.0f);
                    d2.g(0.49f, 0.0f, 0.9f, 0.36f, 0.98f, 0.85f);
                    d2.f(7.48f, 13.21f, 9.53f, 15.0f, 12.0f, 15.0f);
                    d2.n(4.52f, -1.79f, 4.93f, -4.15f);
                    d2.f(17.01f, 10.36f, 17.42f, 10.0f, 17.91f, 10.0f);
                    d2.j(17.91f, 10.0f);
                    d2.e();
                    C1750Qv0.a(c1750Qv0, d2.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c1854Rv0 = c1750Qv0.b();
                    AbstractC6607pZ2.b = c1854Rv0;
                }
                FG.c(c1854Rv0, 44, 16, z2, false, 22, to, 197040, 16);
                float f3 = 12;
                AbstractC8216w03.a(to, d.p(c9113zb1, f3));
                C6655pl2 M = C7562tO2.M(16.0f, C3370ce0.W, 0.0f);
                long d3 = z2 ? EnumC6528pG.R.a().d : AbstractC2772aG.d();
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(obj4.toString());
                }
                AbstractC2020Tk2.b("Gemini voice", new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), d3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, M, to, 6, 0, 65528);
                FG.h(z2, 0.0f, null, to, 0, 6);
                to.r(true);
                AbstractC8216w03.a(to, d.f(c9113zb1, f3));
                FG.i(AbstractC6140ni.K(EnumC8867yc1.values()), (EnumC8867yc1) interfaceC1367Nd1.getValue(), G1.g0, new C5996n8(context, c8758yB02, interfaceC1367Nd1, 0), null, to, 392);
                to.r(true);
                AbstractC9070zQ2.a(c3233c6, c8758yB02, to, 0);
                to.r(false);
                return c0589Fq2;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
                    int i8 = to2.P;
                    InterfaceC3431ct1 n4 = to2.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to2, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo03);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, b3);
                    YQ2.c(to2, JO.e, n4);
                    C6060nO c6060nO6 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i8))) {
                        AbstractC4244g8.n(i8, to2, i8, c6060nO6);
                    }
                    YQ2.c(to2, JO.d, h4);
                    int i9 = AbstractC5557lN0.c;
                    AbstractC5833mT2.n(AbstractC5557lN0.b((PM0) obj9), null, to2, 0);
                    AbstractC8216w03.a(to2, d.p(c9113zb1, 4));
                    int i10 = this.P;
                    if (i10 >= 0) {
                        List list = (List) obj8;
                        if (i10 <= TK.l(list)) {
                            obj5 = list.get(i10);
                            set = (Set) obj7;
                            AbstractC2020Tk2.b((String) obj5, null, !set.contains(Integer.valueOf(i10)) ? C0651Gg0.k : C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, i10 != i ? AbstractC0547Fg0.N : AbstractC0547Fg0.M, to2, 0, 3120, 55290);
                            to2.r(true);
                            if (!set.contains(Integer.valueOf(i10))) {
                                to2.b0(-1324305689);
                                AbstractC2020Tk2.b(p13.g(R.string.toolsui_plobby_seat_left, to2), null, C0651Gg0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.U, to2, 0, 1575936, 57338);
                                to2.r(false);
                            } else if (((Set) obj10).contains(Integer.valueOf(i10))) {
                                to2.b0(-1324160857);
                                AbstractC2020Tk2.b(p13.g(R.string.toolsui_plobby_seat_away, to2), null, C0651Gg0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.U, to2, 0, 1575936, 57338);
                                to2.r(false);
                            } else {
                                to2.b0(-1324018195);
                                AbstractC2020Tk2.b(p13.h(R.string.toolsui_ludo_home_count, new Object[]{String.valueOf(((C8060vO0) obj6).g(i10))}, to2), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.U, to2, 0, 1575936, 57338);
                                to2.r(false);
                            }
                        }
                    }
                    obj5 = "?";
                    set = (Set) obj7;
                    AbstractC2020Tk2.b((String) obj5, null, !set.contains(Integer.valueOf(i10)) ? C0651Gg0.k : C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, i10 != i ? AbstractC0547Fg0.N : AbstractC0547Fg0.M, to2, 0, 3120, 55290);
                    to2.r(true);
                    if (!set.contains(Integer.valueOf(i10))) {
                    }
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6496p8(IW1 iw1, C3233c6 c3233c6, int i, C8758yB0 c8758yB0, int i2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(3);
        this.R = iw1;
        this.S = c3233c6;
        this.P = i;
        this.T = c8758yB0;
        this.Q = i2;
        this.U = context;
        this.V = interfaceC1367Nd1;
    }
}
