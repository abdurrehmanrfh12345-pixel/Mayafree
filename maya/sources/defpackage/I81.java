package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import com.getmaya.android.R;
import java.util.List;

/* loaded from: classes.dex */
public final class I81 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I81(int i, long j, Object obj, Object obj2, Object obj3) {
        super(3);
        this.O = i;
        this.Q = obj;
        this.P = j;
        this.R = obj2;
        this.S = obj3;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    O71 o71 = (O71) this.Q;
                    String str = o71.b;
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, UO2.e(21), 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, 0, 6, 64506);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC8216w03.a(to, d.f(c9113zb1, 8));
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                    int i = to.P;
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
                    YQ2.c(to, JO.f, b);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    String str2 = o71.o;
                    StringBuilder i2 = AbstractC1815Rl1.i(TX2.b(str2, "superseded") ? AT0.m(to, 2086615480, R.string.shell_yaad_hidden_replaced, to, false) : TX2.b(str2, "duplicate") ? AT0.m(to, 2086618550, R.string.shell_yaad_hidden_repeat, to, false) : AT0.m(to, 2086620917, R.string.shell_yaad_hidden_other, to, false), "  ·  ");
                    i2.append((String) this.R);
                    String sb = i2.toString();
                    c1589Ph.a();
                    long j = C1589Ph.c().q;
                    C6655pl2 D = C1779Rc1.D();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(sb, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, 0, 0, 65528);
                    AbstractC2127Ul1.g(p13.g(R.string.shell_yaad_restore, to), this.P, (InterfaceC0439Ef0) this.S, to, 0);
                    to.r(true);
                }
                return C0589Fq2.a;
            case 1:
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) obj;
                TO to2 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= to2.g(interfaceC0216Cb1) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && to2.F()) {
                    to2.V();
                } else {
                    J92 j92 = (J92) this.Q;
                    boolean g = to2.g(j92);
                    Object Q = to2.Q();
                    if (g || Q == OO.a) {
                        Q = new DX((C1412No2) j92, 7);
                        to2.l0(Q);
                    }
                    InterfaceC0216Cb1 a = a.a(interfaceC0216Cb1, (InterfaceC0543Ff0) Q);
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i3 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, a);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, e);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to2, i3, c6060nO2);
                    }
                    YQ2.c(to2, JO.d, h2);
                    AbstractC5401kk2.b(this.P, (C6655pl2) this.R, (InterfaceC0959Jf0) this.S, to2, 0);
                    to2.r(true);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to3, 48);
                    int i4 = to3.P;
                    InterfaceC3431ct1 n3 = to3.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to3, c9113zb12);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    boolean z = to3.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo03);
                    } else {
                        to3.o0();
                    }
                    C6060nO c6060nO3 = JO.f;
                    YQ2.c(to3, c6060nO3, b2);
                    C6060nO c6060nO4 = JO.e;
                    YQ2.c(to3, c6060nO4, n3);
                    C6060nO c6060nO5 = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to3, i4, c6060nO5);
                    }
                    C6060nO c6060nO6 = JO.d;
                    YQ2.c(to3, c6060nO6, h3);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to3, 0);
                    int i5 = to3.P;
                    InterfaceC3431ct1 n4 = to3.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to3, layoutWeightElement);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo03);
                    } else {
                        to3.o0();
                    }
                    YQ2.c(to3, c6060nO3, a2);
                    YQ2.c(to3, c6060nO4, n4);
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to3, i5, c6060nO5);
                    }
                    YQ2.c(to3, c6060nO6, h4);
                    QO0 qo0 = (QO0) this.Q;
                    String str3 = qo0.b;
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(str3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to3, 0, 0, 65530);
                    AbstractC8216w03.a(to3, d.f(c9113zb12, 4));
                    List list = qo0.e;
                    String f = p13.f(R.plurals.shell_yaad_steps, list.size(), new Object[]{String.valueOf(list.size())}, to3);
                    to3.b0(-919337487);
                    int i6 = qo0.g;
                    String h5 = i6 > 0 ? p13.h(R.string.shell_yaad_played, new Object[]{String.valueOf(i6)}, to3) : null;
                    to3.r(false);
                    to3.b0(-919331968);
                    boolean z2 = qo0.i;
                    String g2 = z2 ? p13.g(R.string.shell_yaad_builtin, to3) : null;
                    to3.r(false);
                    String R = SK.R(AbstractC6140ni.v(new String[]{f, qo0.d, h5, g2}), "  ·  ", null, null, null, 62);
                    long j2 = this.P;
                    AbstractC2020Tk2.b(R, null, ZK.b(0.85f, j2), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to3, 0, 0, 65530);
                    to3.r(true);
                    FU2.l(p13.g(R.string.shell_yaad_play, to3), j2, (InterfaceC0439Ef0) this.S, to3, 0);
                    to3.b0(-2075825066);
                    if (!z2) {
                        String f2 = AbstractC6454oy.f(c9113zb12, 8, to3, R.string.shell_common_delete, to3);
                        c1589Ph2.a();
                        FU2.l(f2, C1589Ph.c().q, (InterfaceC0439Ef0) this.R, to3, 0);
                    }
                    to3.r(false);
                    to3.r(true);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
                    AbstractC2127Ul1.a(((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), this.P, new H3(13, (AS) ((InterfaceC7329sT) this.R), interfaceC1367Nd1, (Context) this.S), to4, 0);
                }
                return C0589Fq2.a;
            default:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
                    I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                    int i7 = to5.P;
                    InterfaceC3431ct1 n5 = to5.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to5, d);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo04 = JO.b;
                    if (!(to5.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo04);
                    } else {
                        to5.o0();
                    }
                    YQ2.c(to5, JO.f, e2);
                    YQ2.c(to5, JO.e, n5);
                    C6060nO c6060nO7 = JO.g;
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i7))) {
                        AbstractC4244g8.n(i7, to5, i7, c6060nO7);
                    }
                    YQ2.c(to5, JO.d, h6);
                    String h7 = p13.h(R.string.shell_yaad_show_more, new Object[]{String.valueOf(((C6986r52) this.Q).size()), String.valueOf(FU2.m((InterfaceC1367Nd1) this.R))}, to5);
                    to5.b0(2037724408);
                    Object Q2 = to5.Q();
                    if (Q2 == OO.a) {
                        Q2 = new C2544Yl2((InterfaceC1367Nd1) this.S, 17);
                        to5.l0(Q2);
                    }
                    to5.r(false);
                    FU2.l(h7, this.P, (InterfaceC0439Ef0) Q2, to5, 384);
                    to5.r(true);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I81(long j, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, Context context) {
        super(3);
        this.O = 3;
        this.P = j;
        this.Q = interfaceC1367Nd1;
        this.R = as;
        this.S = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I81(long j, VZ1 vz1, QO0 qo0, C6614pb1 c6614pb1) {
        super(3);
        this.O = 2;
        this.P = j;
        this.S = vz1;
        this.Q = qo0;
        this.R = c6614pb1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I81(O71 o71, String str, long j, C1461Ob c1461Ob) {
        super(3);
        this.O = 0;
        this.Q = o71;
        this.R = str;
        this.P = j;
        this.S = c1461Ob;
    }
}
