package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.draw.a;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: jc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5115jc extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5115jc(Object obj, boolean z, int i) {
        super(3);
        this.O = i;
        this.Q = obj;
        this.P = z;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        long j2;
        InterfaceC0216Cb1 m;
        switch (this.O) {
            case 0:
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) obj;
                TO to = (TO) obj2;
                ((Number) obj3).intValue();
                to.b0(-196777734);
                long j3 = ((C5405kl2) to.l(AbstractC5655ll2.a)).a;
                boolean f = to.f(j3);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.Q;
                boolean g = f | to.g(interfaceC0439Ef0);
                boolean z = this.P;
                boolean h = g | to.h(z);
                Object Q = to.Q();
                if (h || Q == OO.a) {
                    Q = new C4866ic(j3, interfaceC0439Ef0, z);
                    to.l0(Q);
                }
                InterfaceC0216Cb1 b = a.b(interfaceC0216Cb1, (InterfaceC0543Ff0) Q);
                to.r(false);
                return b;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 m2 = androidx.compose.foundation.layout.a.m(c9113zb1, 16);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, m2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z2 = to2.a instanceof InterfaceC1693Qh;
                    if (!z2) {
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
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to2, c6060nO4, h2);
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to2, c9113zb1);
                    if (!z2) {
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
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO3);
                    }
                    YQ2.c(to2, c6060nO4, h3);
                    C1854Rv0 v0 = M03.v0();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC0699Gs0.a(v0, null, d.l(c9113zb1, 18), C1589Ph.c().q, to2, 432, 0);
                    float f2 = 8;
                    AbstractC8216w03.a(to2, d.l(c9113zb1, f2));
                    String g2 = p13.g(R.string.toolsui_code_subagent_brains, to2);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to2, 0, 0, 65530);
                    to2.r(true);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f2));
                    String m3 = this.P ? AT0.m(to2, -1923044053, R.string.toolsui_code_custom_chain, to2, false) : AT0.m(to2, -1923041620, R.string.toolsui_code_default_chain, to2, false);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(m3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                    C9113zb1 c9113zb12 = c9113zb1;
                    String g3 = AT0.g(c9113zb12, 6, to2, R.string.toolsui_code_unnamed, to2);
                    String g4 = p13.g(R.string.toolsui_code_default_model, to2);
                    String g5 = p13.g(R.string.toolsui_code_off, to2);
                    to2.b0(-1923026636);
                    int i3 = 0;
                    for (Object obj4 : (List) this.Q) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            TK.s();
                            throw null;
                        }
                        C4363gb2 c4363gb2 = (C4363gb2) obj4;
                        String str = c4363gb2.b;
                        if (AbstractC2396Xa2.p(str)) {
                            str = g3;
                        }
                        String str2 = c4363gb2.e;
                        if (AbstractC2396Xa2.p(str2)) {
                            str2 = g4;
                        }
                        boolean z3 = c4363gb2.g;
                        String str3 = i4 + ". " + ((Object) str) + "  ·  " + ((Object) str2) + (!z3 ? AbstractC5894mj.s("  ·  ", g5) : "");
                        if (z3) {
                            C1589Ph.a.a();
                            j = C1589Ph.c().p;
                        } else {
                            C1589Ph.a.a();
                            j = C1589Ph.c().q;
                        }
                        AbstractC2020Tk2.b(str3, androidx.compose.foundation.layout.a.q(c9113zb12, 0.0f, 0.0f, 0.0f, 2, 7), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 48, 0, 65528);
                        i3 = i4;
                        c9113zb12 = c9113zb12;
                        g5 = g5;
                    }
                    to2.r(false);
                    to2.r(true);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    I90.f(TZ2.b(), p13.g(R.string.settings_safety_faces_pill_local, to3), 0L, to3, 0, 4);
                    boolean z4 = this.P;
                    String g6 = p13.g(z4 ? R.string.settings_safety_faces_pill_model_ready : R.string.settings_safety_faces_pill_model_missing, to3);
                    if (z4) {
                        j2 = I90.a;
                    } else {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().q;
                    }
                    I90.f(null, g6, j2, to3, 6, 0);
                    C6986r52 c6986r52 = (C6986r52) this.Q;
                    I90.f(null, p13.f(R.plurals.settings_safety_faces_pill_saved, c6986r52.size(), new Object[]{String.valueOf(c6986r52.size())}, to3), 0L, to3, 6, 4);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC8582xT2.b(((C4150fl0) this.Q).b, AbstractC0547Fg0.G, this.P ? C0651Gg0.s : C0651Gg0.i, null, 0, 0L, to4, 48, 56);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to5, 48);
                    int i5 = to5.P;
                    InterfaceC3431ct1 n3 = to5.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to5, c9113zb13);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z5 = to5.a instanceof InterfaceC1693Qh;
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo02);
                    } else {
                        to5.o0();
                    }
                    C6060nO c6060nO5 = JO.f;
                    YQ2.c(to5, c6060nO5, b3);
                    C6060nO c6060nO6 = JO.e;
                    YQ2.c(to5, c6060nO6, n3);
                    C6060nO c6060nO7 = JO.g;
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to5, i5, c6060nO7);
                    }
                    C6060nO c6060nO8 = JO.d;
                    YQ2.c(to5, c6060nO8, h4);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to5, 0);
                    int i6 = to5.P;
                    InterfaceC3431ct1 n4 = to5.n();
                    InterfaceC0216Cb1 h5 = CP0.h(to5, layoutWeightElement);
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo02);
                    } else {
                        to5.o0();
                    }
                    YQ2.c(to5, c6060nO5, a2);
                    YQ2.c(to5, c6060nO6, n4);
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to5, i6, c6060nO7);
                    }
                    YQ2.c(to5, c6060nO8, h5);
                    String g7 = p13.g(R.string.shell_yaad_autosave_title, to5);
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to5, 0, 0, 65530);
                    String g8 = p13.g(R.string.shell_yaad_autosave_sub, to5);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to5, 0, 0, 65530);
                    to5.r(true);
                    AbstractC8216w03.a(to5, d.p(c9113zb13, 8));
                    AbstractC6028nG.h(this.P, (InterfaceC0543Ff0) this.Q, null, null, false, null, null, to5, 0, 124);
                    to5.r(true);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    boolean z6 = this.P;
                    C9113zb1 c9113zb14 = C9113zb1.b;
                    if (z6) {
                        float f3 = 8;
                        m = androidx.compose.foundation.layout.a.p(c9113zb14, 16, 12, f3, f3);
                    } else {
                        m = androidx.compose.foundation.layout.a.m(c9113zb14, 16);
                    }
                    C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to6, 0);
                    int i7 = to6.P;
                    InterfaceC3431ct1 n5 = to6.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to6, m);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    if (!(to6.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to6.f0();
                    if (to6.O) {
                        to6.m(c0995Jo03);
                    } else {
                        to6.o0();
                    }
                    YQ2.c(to6, JO.f, a3);
                    YQ2.c(to6, JO.e, n5);
                    C6060nO c6060nO9 = JO.g;
                    if (to6.O || !TX2.b(to6.Q(), Integer.valueOf(i7))) {
                        AbstractC4244g8.n(i7, to6, i7, c6060nO9);
                    }
                    YQ2.c(to6, JO.d, h6);
                    ((InterfaceC0959Jf0) this.Q).j(to6, 0);
                    to6.r(true);
                }
                return C0589Fq2.a;
            case 6:
                W02.a.b((C3967f12) obj, null, this.P, (R02) this.Q, null, null, 0.0f, 0.0f, (TO) obj2, (((Number) obj3).intValue() & 14) | 100663296);
                return C0589Fq2.a;
            default:
                InterfaceC9053zM1 interfaceC9053zM1 = (InterfaceC9053zM1) obj;
                TO to7 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to7.g(interfaceC9053zM1) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to7.F()) {
                    to7.V();
                } else {
                    int i8 = (intValue & 14) | 199680;
                    AbstractC5833mT2.b(interfaceC9053zM1, AbstractC9086zU2.e(), p13.g(R.string.toolsui_snakes_roll_for_me, to7), FL1.k0, this.P, AbstractC2018Tk0.v, to7, i8, 0);
                    C1854Rv0 s0 = M03.s0();
                    String g9 = p13.g(R.string.toolsui_snakes_quit, to7);
                    to7.b0(1518150563);
                    Object Q2 = to7.Q();
                    if (Q2 == OO.a) {
                        Q2 = new C6348oX1((InterfaceC1367Nd1) this.Q, 13);
                        to7.l0(Q2);
                    }
                    to7.r(false);
                    AbstractC5833mT2.b(interfaceC9053zM1, s0, g9, (InterfaceC0439Ef0) Q2, false, AbstractC2018Tk0.w, to7, i8, 8);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5115jc(boolean z, Object obj, int i) {
        super(3);
        this.O = i;
        this.P = z;
        this.Q = obj;
    }
}
