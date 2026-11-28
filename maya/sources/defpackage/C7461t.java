package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7461t extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7461t(InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = context;
        this.R = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                c cVar = (c) obj;
                TO to = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to.g(cVar) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to.F()) {
                    to.V();
                    return c0589Fq2;
                }
                C9113zb1 c9113zb1 = C9113zb1.b;
                float f = 32;
                InterfaceC0216Cb1 m = a.m(d.h(FY2.e(d.d(c9113zb1, 1.0f), FY2.d(0, to, 0, 1)), cVar.b(), 0.0f, 2), f);
                C2449Xo c2449Xo = C7363sb1.b0;
                C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g, c2449Xo, to, 54);
                int i = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, m);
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
                YQ2.c(to, c6060nO, a);
                C6060nO c6060nO2 = JO.e;
                YQ2.c(to, c6060nO2, n);
                C6060nO c6060nO3 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                    AbstractC4244g8.n(i, to, i, c6060nO3);
                }
                C6060nO c6060nO4 = JO.d;
                YQ2.c(to, c6060nO4, h);
                C3841eW2 c3841eW2 = AbstractC3385ci.c;
                C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 48);
                int i2 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
                YQ2.c(to, c6060nO, a2);
                YQ2.c(to, c6060nO2, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                    AbstractC4244g8.n(i2, to, i2, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h2);
                AbstractC8216w03.a(to, d.f(c9113zb1, 60));
                C1854Rv0 d = RP2.d();
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                AbstractC0699Gs0.a(d, null, d.l(c9113zb1, 56), C1589Ph.c().k, to, 432, 0);
                float f2 = 16;
                String g = AT0.g(c9113zb1, f2, to, R.string.settings_core_hub_maya_title, to);
                c1589Ph.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, UO2.e(4), null, null, 0L, 0, false, 0, 0, null, C1779Rc1.A(), to, 12582912, 0, 65402);
                String g2 = p13.g(R.string.settings_core_about_tagline, to);
                c1589Ph.a();
                AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65530);
                float f3 = 40;
                String g3 = AT0.g(c9113zb1, f3, to, R.string.settings_core_about_created_by, to);
                c1589Ph.a();
                AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                AbstractC8216w03.a(to, d.f(c9113zb1, 4));
                c1589Ph.a();
                AbstractC2020Tk2.b("The Hunter AI", null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to, 6, 0, 65530);
                String g4 = AT0.g(c9113zb1, f3, to, R.string.settings_core_about_blurb, to);
                c1589Ph.a();
                AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65018);
                to.r(true);
                C7547tL a3 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 48);
                int i3 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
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
                YQ2.c(to, c6060nO, a3);
                YQ2.c(to, c6060nO2, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                    AbstractC4244g8.n(i3, to, i3, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h3);
                AbstractC8216w03.a(to, d.f(c9113zb1, f));
                C1854Rv0 V = M03.V();
                String g5 = p13.g(R.string.settings_core_ui_language_title, to);
                Object obj4 = C6425oq2.a;
                C3180bt0 c3180bt0 = EnumC5425kq2.O;
                Context context = this.Q;
                String a4 = C6425oq2.a(context);
                c3180bt0.getClass();
                EnumC5425kq2 h4 = C3180bt0.h(a4);
                String g6 = h4 != null ? AbstractC7820uQ2.g(h4) : null;
                to.b0(1658561044);
                String h5 = g6 == null ? p13.h(R.string.settings_core_ui_language_follow, new Object[]{AbstractC7820uQ2.g(C6425oq2.e(context))}, to) : g6;
                to.r(false);
                to.b0(1658568754);
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                boolean g7 = to.g(interfaceC1367Nd1);
                Object Q = to.Q();
                Object obj5 = OO.a;
                if (g7 || Q == obj5) {
                    Q = new r(interfaceC1367Nd1, 2);
                    to.l0(Q);
                }
                to.r(false);
                AbstractC5106jZ2.i(V, g5, h5, (InterfaceC0439Ef0) Q, null, 0L, "about.ui_language", to, 1572864);
                AbstractC8216w03.a(to, d.f(c9113zb1, 12));
                C1854Rv0 e = AbstractC7542tJ2.e();
                String g8 = p13.g(R.string.settings_core_oss_title, to);
                String g9 = p13.g(R.string.settings_core_oss_sub, to);
                to.b0(1658587696);
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                boolean g10 = to.g(interfaceC1367Nd12);
                Object Q2 = to.Q();
                if (g10 || Q2 == obj5) {
                    Q2 = new r(interfaceC1367Nd12, 3);
                    to.l0(Q2);
                }
                to.r(false);
                AbstractC5106jZ2.i(e, g8, g9, (InterfaceC0439Ef0) Q2, null, 0L, "about.licences", to, 1572864);
                String str = "v5.2.67  •  " + AT0.g(c9113zb1, f2, to, R.string.settings_core_about_powered_by, to);
                c1589Ph.a();
                AbstractC2020Tk2.b(str, null, ZK.b(0.5f, C1589Ph.c().q), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                to.r(true);
                to.r(true);
                return c0589Fq2;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g11 = p13.g(R.string.settings_safety_screenlock_swipe_body, to2);
                    C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g11, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    AbstractC8216w03.a(to2, d.f(c9113zb12, X51.c));
                    to2.b0(1848050119);
                    EnumC0537Fd2[] values = EnumC0537Fd2.values();
                    int length = values.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        EnumC0537Fd2 enumC0537Fd2 = values[i4];
                        String str2 = enumC0537Fd2.O;
                        InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
                        AbstractC5106jZ2.f(str2, enumC0537Fd2.R, ((EnumC0537Fd2) interfaceC1367Nd13.getValue()) == enumC0537Fd2, new C6614pb1(enumC0537Fd2, this.Q, interfaceC1367Nd13, this.R, 5), a.q(c9113zb12, 0.0f, 0.0f, 0.0f, X51.b, 7), false, null, null, false, null, "screenlock.swipe", to2, 24576, 6, 992);
                    }
                    to2.r(false);
                    String g12 = p13.g(R.string.settings_safety_screenlock_swipe_note, to2);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g12, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7461t(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.Q = context;
        this.P = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
    }
}
