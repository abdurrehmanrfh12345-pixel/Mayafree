package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class NF extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ float P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ InterfaceC0751Hf0 V;
    public final /* synthetic */ InterfaceC0751Hf0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NF(float f, C9169zp1 c9169zp1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, long j, C5802mM c5802mM, long j2) {
        super(2);
        this.O = 0;
        this.P = f;
        this.S = c9169zp1;
        this.T = null;
        this.U = interfaceC0959Jf0;
        this.V = interfaceC0959Jf02;
        this.Q = j;
        this.W = c5802mM;
        this.R = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v20, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v87 */
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2657Zo c2657Zo;
        boolean z;
        ?? r3;
        boolean z2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 l = a.l(d.b(c9113zb1, 0.0f, this.P, 1), (InterfaceC8669xp1) this.S);
                    C1561Pa c1561Pa = C1561Pa.f;
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, l);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z3 = to.a instanceof InterfaceC1693Qh;
                    if (!z3) {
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
                    YQ2.c(to, c6060nO, c1561Pa);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to, c6060nO4, h);
                    to.b0(-1293169671);
                    C2657Zo c2657Zo2 = C7363sb1.S;
                    InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.T;
                    InterfaceC0959Jf0 interfaceC0959Jf02 = (InterfaceC0959Jf0) this.U;
                    if (interfaceC0959Jf0 == null && interfaceC0959Jf02 == null) {
                        c2657Zo = c2657Zo2;
                        r3 = 0;
                    } else {
                        InterfaceC0216Cb1 c = androidx.compose.ui.layout.a.c(c9113zb1, "leadingIcon");
                        I61 e = AbstractC5426kr.e(c2657Zo2, false);
                        int i2 = to.P;
                        InterfaceC3431ct1 n2 = to.n();
                        InterfaceC0216Cb1 h2 = CP0.h(to, c);
                        if (!z3) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        c2657Zo = c2657Zo2;
                        if (to.O) {
                            to.m(c0995Jo0);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, c6060nO, e);
                        YQ2.c(to, c6060nO2, n2);
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                            AbstractC4244g8.n(i2, to, i2, c6060nO3);
                        }
                        YQ2.c(to, c6060nO4, h2);
                        if (interfaceC0959Jf0 != null) {
                            to.b0(832680499);
                            interfaceC0959Jf0.j(to, 0);
                            to.r(false);
                            z = false;
                        } else if (interfaceC0959Jf02 != null) {
                            to.b0(832788565);
                            AbstractC8466x03.a(AbstractC6072nR.a.a(new ZK(this.Q)), interfaceC0959Jf02, to, 8);
                            z = false;
                            to.r(false);
                        } else {
                            z = false;
                            to.b0(833040347);
                            to.r(false);
                        }
                        to.r(true);
                        r3 = z;
                    }
                    to.r(r3);
                    InterfaceC0216Cb1 n3 = a.n(androidx.compose.ui.layout.a.c(c9113zb1, "label"), SF.a, (float) r3);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 54);
                    int i3 = to.P;
                    InterfaceC3431ct1 n4 = to.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to, n3);
                    if (!z3) {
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
                    YQ2.c(to, c6060nO2, n4);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to, i3, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h3);
                    ((InterfaceC0959Jf0) this.W).j(to, 0);
                    to.r(true);
                    to.b0(-1293135324);
                    InterfaceC0959Jf0 interfaceC0959Jf03 = (InterfaceC0959Jf0) this.V;
                    if (interfaceC0959Jf03 != null) {
                        InterfaceC0216Cb1 c2 = androidx.compose.ui.layout.a.c(c9113zb1, "trailingIcon");
                        I61 e2 = AbstractC5426kr.e(c2657Zo, false);
                        int i4 = to.P;
                        InterfaceC3431ct1 n5 = to.n();
                        InterfaceC0216Cb1 h4 = CP0.h(to, c2);
                        if (!z3) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo0);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, c6060nO, e2);
                        YQ2.c(to, c6060nO2, n5);
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                            AbstractC4244g8.n(i4, to, i4, c6060nO3);
                        }
                        YQ2.c(to, c6060nO4, h4);
                        AbstractC8466x03.a(AbstractC6072nR.a.a(new ZK(this.R)), interfaceC0959Jf03, to, 8);
                        z2 = true;
                        to.r(true);
                    } else {
                        z2 = true;
                    }
                    to.r(false);
                    to.r(z2);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    float f = X51.e;
                    InterfaceC0216Cb1 h5 = d.h(d.d(a.o(c9113zb12, f, 0.0f, 2), 1.0f), 0.0f, this.P, 1);
                    ZK zk = new ZK(ZK.b(0.45f, this.R));
                    float f2 = 8;
                    Y51 y51 = JZ2.i() ? Y51.U : Y51.T;
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    InterfaceC0216Cb1 e3 = FY2.e(a.m(OS2.b(h5, (C6054nM1) this.S, this.Q, zk, f2, y51, (O31) this.T, C1589Ph.b().O * 24, false), f), FY2.d(0, to2, 0, 1));
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i5 = to2.P;
                    InterfaceC3431ct1 n6 = to2.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to2, e3);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z4 = to2.a instanceof InterfaceC1693Qh;
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    C6060nO c6060nO5 = JO.f;
                    YQ2.c(to2, c6060nO5, a);
                    C6060nO c6060nO6 = JO.e;
                    YQ2.c(to2, c6060nO6, n6);
                    C6060nO c6060nO7 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to2, i5, c6060nO7);
                    }
                    C6060nO c6060nO8 = JO.d;
                    YQ2.c(to2, c6060nO8, h6);
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
                    int i6 = to2.P;
                    InterfaceC3431ct1 n7 = to2.n();
                    InterfaceC0216Cb1 h7 = CP0.h(to2, c9113zb12);
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO5, b2);
                    YQ2.c(to2, c6060nO6, n7);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to2, i6, c6060nO7);
                    }
                    YQ2.c(to2, c6060nO8, h7);
                    InterfaceC0216Cb1 f3 = LZ2.f(d.l(c9113zb12, 38), AbstractC6304oM1.a);
                    long j = this.R;
                    InterfaceC0216Cb1 b3 = androidx.compose.foundation.a.b(f3, ZK.b(0.22f, j), PO2.a);
                    I61 e4 = AbstractC5426kr.e(C7363sb1.S, false);
                    int i7 = to2.P;
                    InterfaceC3431ct1 n8 = to2.n();
                    InterfaceC0216Cb1 h8 = CP0.h(to2, b3);
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO5, e4);
                    YQ2.c(to2, c6060nO6, n8);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i7))) {
                        AbstractC4244g8.n(i7, to2, i7, c6060nO7);
                    }
                    YQ2.c(to2, c6060nO8, h8);
                    AbstractC0699Gs0.a(VS2.o(), null, d.l(c9113zb12, 20), j, to2, 432, 0);
                    to2.r(true);
                    float f4 = X51.c;
                    String f5 = AbstractC6454oy.f(c9113zb12, f4, to2, R.string.shell_comp_stt_title, to2);
                    C6655pl2 z5 = C1779Rc1.z();
                    c1589Ph.a();
                    AbstractC2020Tk2.b(f5, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z5, to2, 0, 0, 65530);
                    to2.r(true);
                    AbstractC8216w03.a(to2, d.f(c9113zb12, f4));
                    String g = p13.g(R.string.shell_comp_stt_body, to2);
                    C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, ZK.b(0.92f, C1589Ph.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                    AbstractC2787aJ2.b(1, AT0.g(c9113zb12, X51.d, to2, R.string.shell_comp_stt_step1, to2), j, to2, 6);
                    AbstractC2787aJ2.b(2, p13.g(R.string.shell_comp_stt_step2, to2), j, to2, 6);
                    AbstractC2787aJ2.b(3, p13.g(R.string.shell_comp_stt_step3, to2), j, to2, 6);
                    AbstractC2787aJ2.b(4, p13.g(R.string.shell_comp_stt_step4, to2), j, to2, 6);
                    String g2 = AT0.g(c9113zb12, X51.a, to2, R.string.shell_comp_stt_billing, to2);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                    OV0.a(AT0.g(c9113zb12, f, to2, R.string.shell_comp_stt_get_key, to2), new E0((Context) this.U, 16), d.d(c9113zb12, 1.0f), M03.M(), false, j, to2, 384, 16);
                    float f6 = X51.b;
                    AbstractC8216w03.a(to2, d.f(c9113zb12, f6));
                    InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
                    C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.g(f6), C7363sb1.X, to2, 6);
                    int i8 = to2.P;
                    InterfaceC3431ct1 n9 = to2.n();
                    InterfaceC0216Cb1 h9 = CP0.h(to2, d);
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO5, b4);
                    YQ2.c(to2, c6060nO6, n9);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i8))) {
                        AbstractC4244g8.n(i8, to2, i8, c6060nO7);
                    }
                    YQ2.c(to2, c6060nO8, h9);
                    String g3 = p13.g(R.string.shell_common_where_to_paste, to2);
                    C1854Rv0 o0 = M03.o0();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    OV0.c(g3, (InterfaceC0439Ef0) this.V, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), o0, false, 0L, to2, 0, 48);
                    String g4 = p13.g(R.string.shell_common_later, to2);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    OV0.c(g4, (InterfaceC0439Ef0) this.W, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), null, false, 0L, to2, 0, 56);
                    to2.r(true);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NF(float f, C6054nM1 c6054nM1, long j, long j2, O31 o31, Context context, YT0 yt0) {
        super(2);
        this.O = 1;
        C7294sK0 c7294sK0 = C7294sK0.d0;
        this.P = f;
        this.S = c6054nM1;
        this.Q = j;
        this.R = j2;
        this.T = o31;
        this.U = context;
        this.V = yt0;
        this.W = c7294sK0;
    }
}
