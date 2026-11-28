package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class KG extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KG(C7996v80 c7996v80, boolean z, EnumC6462p enumC6462p, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(3);
        this.Q = c7996v80;
        this.P = z;
        this.R = enumC6462p;
        this.S = c2663Zp1;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = context;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7121rd1 c7121rd1;
        String f;
        boolean z;
        String f2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                ((Number) obj3).intValue();
                to.b0(1969174843);
                InterfaceC0091Aw0 interfaceC0091Aw0 = (InterfaceC0091Aw0) to.l(e.a);
                if (interfaceC0091Aw0 instanceof InterfaceC0507Ew0) {
                    to.b0(-1726989699);
                    to.r(false);
                    c7121rd1 = null;
                } else {
                    to.b0(-1726881726);
                    Object Q = to.Q();
                    if (Q == OO.a) {
                        Q = AbstractC6454oy.b(to);
                    }
                    c7121rd1 = (C7121rd1) Q;
                    to.r(false);
                }
                InterfaceC0216Cb1 f3 = a.f(C9113zb1.b, c7121rd1, interfaceC0091Aw0, this.P, (String) this.Q, (JL1) this.S, (String) this.R, (InterfaceC0439Ef0) this.T, (InterfaceC0439Ef0) this.U, (InterfaceC0439Ef0) this.V);
                to.r(false);
                return f3;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C2663Zp1 c2663Zp1 = (C2663Zp1) this.S;
                    int h = c2663Zp1.h();
                    C7996v80 c7996v80 = (C7996v80) this.Q;
                    boolean z2 = h >= 0 && c7996v80.a.getBoolean("app_lock_on", false);
                    String g = p13.g(R.string.settings_safety_flset_app_lock, to2);
                    boolean z3 = this.P || z2;
                    String g2 = p13.g(R.string.settings_safety_flset_app_lock_sub, to2);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.U;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.T;
                    AbstractC5106jZ2.l(g, z2, new C5480l4((Object) c7996v80, (Object) c2663Zp1, interfaceC1367Nd12, interfaceC1367Nd1, 11), g2, null, z3, "face_lock.app_lock", to2, 1572864, 16);
                    AbstractC5106jZ2.g(null, to2, 0);
                    int size = c7996v80.a().size();
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    float f4 = 10;
                    InterfaceC0216Cb1 f5 = LZ2.f(d.d(c9113zb1, 1.0f), AbstractC6304oM1.b(f4));
                    to2.b0(801792252);
                    Object Q2 = to2.Q();
                    if (Q2 == OO.a) {
                        Q2 = new XH(interfaceC1367Nd12, 21);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(a.e(f5, false, null, null, (InterfaceC0439Ef0) Q2, 7), 0.0f, 6, 1);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
                    int i = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, o);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z4 = to2.a instanceof InterfaceC1693Qh;
                    if (!z4) {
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
                    YQ2.c(to2, c6060nO, b);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to2, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to2, c6060nO4, h2);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to2, layoutWeightElement);
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO, a);
                    YQ2.c(to2, c6060nO2, n2);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO3);
                    }
                    YQ2.c(to2, c6060nO4, h3);
                    String g3 = p13.g(R.string.settings_safety_flset_choose_apps, to2);
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                    if (size == 0) {
                        f = AT0.f(to2, 1164149313, R.string.settings_safety_flset_none_chosen, to2, false);
                    } else {
                        to2.b0(1164152153);
                        f = p13.f(R.plurals.settings_safety_flset_apps_locked, size, new Object[]{String.valueOf(size)}, to2);
                        to2.r(false);
                    }
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(f, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                    to2.r(true);
                    String g4 = p13.g(R.string.settings_safety_common_edit, to2);
                    C6655pl2 x = C1779Rc1.x();
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to2, 0, 0, 65530);
                    to2.r(true);
                    if (z2) {
                        EnumC6462p enumC6462p = EnumC6462p.N;
                        EnumC6462p enumC6462p2 = (EnumC6462p) this.R;
                        if (enumC6462p2 != enumC6462p && enumC6462p2 != EnumC6462p.O) {
                            to2.b0(-913368739);
                            AbstractC8216w03.a(to2, d.f(c9113zb1, f4));
                            if (enumC6462p2 == EnumC6462p.P) {
                                z = false;
                                f2 = AT0.f(to2, 801824036, R.string.settings_safety_flset_a11y_stopped, to2, false);
                            } else {
                                z = false;
                                f2 = AT0.f(to2, 801826752, R.string.settings_safety_flset_a11y_off, to2, false);
                            }
                            AbstractC5106jZ2.a(f2, null, EnumC2685Zv.P, to2, 384, 2);
                            RX2.c(new E0((Context) this.V, 22), null, false, null, null, null, null, null, null, AbstractC3051bN.a, to2, 805306368, 510);
                            to2.r(z);
                        }
                    }
                    if (z2) {
                        to2.b0(-912858665);
                        String h4 = IB0.h(c9113zb1, 8, to2, R.string.settings_safety_flset_a11y_note, to2);
                        C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to2, 0, 0, 65530);
                        to2.r(false);
                    } else {
                        to2.b0(-912610727);
                        to2.r(false);
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KG(boolean z, String str, JL1 jl1, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02) {
        super(3);
        C7690tu2 c7690tu2 = C7690tu2.V;
        this.P = z;
        this.Q = str;
        this.S = jl1;
        this.R = str2;
        this.T = interfaceC0439Ef0;
        this.U = interfaceC0439Ef02;
        this.V = c7690tu2;
    }
}
