package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.Locale;

/* loaded from: classes.dex */
public final class X31 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X31(VC1 vc1, long j, String str, VZ1 vz1, C6614pb1 c6614pb1) {
        super(3);
        this.O = 1;
        this.S = vc1;
        this.P = j;
        this.T = str;
        this.Q = vz1;
        this.R = c6614pb1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        String str;
        String h;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    R31 r31 = (R31) this.S;
                    String str2 = r31.b;
                    boolean z = r31.c;
                    if (z) {
                        C1589Ph.a.a();
                        j = C1589Ph.c().p;
                    } else {
                        C1589Ph.a.a();
                        j = C1589Ph.c().q;
                    }
                    AbstractC2020Tk2.b(str2, null, j, 0L, null, null, null, 0L, null, null, UO2.e(21), 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, 0, 6, 64506);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    float f = 8;
                    AbstractC8216w03.a(to, d.f(c9113zb1, f));
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
                    YQ2.c(to, JO.d, h2);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    long j2 = C1589Ph.c().p;
                    long j3 = this.P;
                    AbstractC6028nG.h(r31.c, (InterfaceC0543Ff0) this.T, null, null, false, AbstractC5285kH2.e(j2, j3, 0L, 0L, 0L, 0L, to, 65532), null, to, 0, 92);
                    AbstractC8216w03.a(to, d.p(c9113zb1, f));
                    String g = p13.g(z ? R.string.shell_common_on : R.string.shell_common_off, to);
                    long b2 = ZK.b(0.85f, j3);
                    C6655pl2 B = C1779Rc1.B();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(g, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), b2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65528);
                    Q03.c(p13.g(R.string.shell_common_edit, to), j3, this.Q, to, 0);
                    String f2 = AbstractC6454oy.f(c9113zb1, 4, to, R.string.shell_common_delete, to);
                    c1589Ph.a();
                    Q03.c(f2, C1589Ph.c().q, this.R, to, 0);
                    to.r(true);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    VC1 vc1 = (VC1) this.S;
                    AbstractC2020Tk2.b(AbstractC2127Ul1.j(vc1.a, to2), null, ZK.b(0.85f, this.P), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    AbstractC8216w03.a(to2, d.f(c9113zb12, 2));
                    boolean contains = ZC1.c.contains(vc1.a);
                    String str3 = vc1.b;
                    if (contains) {
                        StringBuilder sb = new StringBuilder();
                        int length = str3.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            char charAt = str3.charAt(i2);
                            if (Character.isLetterOrDigit(charAt)) {
                                sb.append(charAt);
                            }
                        }
                        str = "•••• ".concat(AbstractC1564Pa2.q0(4, sb.toString()));
                    } else {
                        str = str3;
                    }
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, UO2.e(21), 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to2, 0, 6, 64506);
                    AbstractC8216w03.a(to2, d.f(c9113zb12, 8));
                    C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
                    int i3 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to2, c9113zb12);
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
                    YQ2.c(to2, JO.f, b3);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to2, i3, c6060nO2);
                    }
                    YQ2.c(to2, JO.d, h3);
                    String str4 = vc1.c;
                    boolean b4 = TX2.b(str4, "document");
                    String str5 = (String) this.T;
                    if (b4) {
                        to2.b0(-42633654);
                        h = p13.h(R.string.shell_yaad_source_doc, new Object[]{vc1.d, str5}, to2);
                        to2.r(false);
                    } else if (TX2.b(str4, "inferred")) {
                        to2.b0(-42629826);
                        h = p13.h(R.string.shell_yaad_source_inferred, new Object[]{str5}, to2);
                        to2.r(false);
                    } else {
                        to2.b0(-42627046);
                        h = p13.h(R.string.shell_yaad_source_said, new Object[]{str5}, to2);
                        to2.r(false);
                    }
                    c1589Ph2.a();
                    long j4 = C1589Ph.c().q;
                    C6655pl2 D = C1779Rc1.D();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(h, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to2, 0, 0, 65528);
                    AbstractC2127Ul1.g(p13.g(R.string.shell_common_edit, to2), this.P, this.Q, to2, 0);
                    String f3 = AbstractC6454oy.f(c9113zb12, 4, to2, R.string.shell_common_delete, to2);
                    c1589Ph2.a();
                    AbstractC2127Ul1.g(f3, C1589Ph.c().q, this.R, to2, 0);
                    to2.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    O71 o71 = (O71) this.S;
                    String str6 = o71.b;
                    C1589Ph c1589Ph3 = C1589Ph.a;
                    c1589Ph3.a();
                    AbstractC2020Tk2.b(str6, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, UO2.e(21), 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to3, 0, 6, 64506);
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    AbstractC8216w03.a(to3, d.f(c9113zb13, 8));
                    C8803yM1 b5 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to3, 48);
                    int i4 = to3.P;
                    InterfaceC3431ct1 n3 = to3.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to3, c9113zb13);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    if (!(to3.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo03);
                    } else {
                        to3.o0();
                    }
                    YQ2.c(to3, JO.f, b5);
                    YQ2.c(to3, JO.e, n3);
                    C6060nO c6060nO3 = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to3, i4, c6060nO3);
                    }
                    YQ2.c(to3, JO.d, h4);
                    StringBuilder i5 = AbstractC1815Rl1.i(o71.c.toUpperCase(Locale.getDefault()), "  ·  ");
                    i5.append((String) this.T);
                    String sb2 = i5.toString();
                    long j5 = this.P;
                    long b6 = ZK.b(0.85f, j5);
                    C6655pl2 D2 = C1779Rc1.D();
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(sb2, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), b6, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D2, to3, 0, 0, 65528);
                    FU2.l(p13.g(R.string.shell_common_edit, to3), j5, this.Q, to3, 0);
                    String f4 = AbstractC6454oy.f(c9113zb13, 4, to3, R.string.shell_common_delete, to3);
                    c1589Ph3.a();
                    FU2.l(f4, C1589Ph.c().q, this.R, to3, 0);
                    to3.r(true);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X31(Object obj, Serializable serializable, long j, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, int i) {
        super(3);
        this.O = i;
        this.S = obj;
        this.T = serializable;
        this.P = j;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC0439Ef02;
    }
}
