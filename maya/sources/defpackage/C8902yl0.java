package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: yl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8902yl0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8902yl0(String str, int i, String str2) {
        super(3);
        this.O = i;
        this.P = str;
        this.Q = str2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to;
        boolean z;
        TO to2;
        boolean z2;
        switch (this.O) {
            case 0:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b(this.P, AbstractC6832qT1.b(C9113zb1.b, false, C7652tl0.V), C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.t, to3, 0, 1572864, 65528);
                    String str = this.Q;
                    if (str != null && !AbstractC2396Xa2.p(str)) {
                        AbstractC2020Tk2.b(this.Q, null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to3, 0, 1572864, 65530);
                    }
                }
                return C0589Fq2.a;
            case 1:
                InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) obj;
                TO to4 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to4.i(interfaceC0959Jf0) ? 4 : 2;
                }
                int i = intValue;
                if ((i & 91) == 18 && to4.F()) {
                    to4.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i2 = to4.P;
                    InterfaceC3431ct1 n = to4.n();
                    InterfaceC0216Cb1 h = CP0.h(to4, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to4.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to4.f0();
                    if (to4.O) {
                        to4.m(c0995Jo0);
                    } else {
                        to4.o0();
                    }
                    YQ2.c(to4, JO.f, e);
                    YQ2.c(to4, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to4, i2, c6060nO);
                    }
                    YQ2.c(to4, JO.d, h);
                    to4.b0(830509622);
                    if (this.P.length() == 0) {
                        C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(this.Q, null, C1589Ph.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to4, 0, 0, 65530);
                        to = to4;
                        z = false;
                    } else {
                        to = to4;
                        z = false;
                    }
                    to.r(z);
                    interfaceC0959Jf0.j(to, Integer.valueOf(i & 14));
                    to.r(true);
                }
                return C0589Fq2.a;
            case 2:
                InterfaceC0959Jf0 interfaceC0959Jf02 = (InterfaceC0959Jf0) obj;
                TO to5 = (TO) obj2;
                int intValue2 = ((Number) obj3).intValue();
                if ((intValue2 & 14) == 0) {
                    intValue2 |= to5.i(interfaceC0959Jf02) ? 4 : 2;
                }
                int i3 = intValue2;
                if ((i3 & 91) == 18 && to5.F()) {
                    to5.V();
                } else {
                    C2657Zo c2657Zo = C7363sb1.R;
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    I61 e2 = AbstractC5426kr.e(c2657Zo, false);
                    int i4 = to5.P;
                    InterfaceC3431ct1 n2 = to5.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to5, c9113zb12);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to5.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo02);
                    } else {
                        to5.o0();
                    }
                    YQ2.c(to5, JO.f, e2);
                    YQ2.c(to5, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to5, i4, c6060nO2);
                    }
                    YQ2.c(to5, JO.d, h2);
                    to5.b0(2073914816);
                    if (this.P.length() == 0) {
                        to5.b0(2073917171);
                        String str2 = this.Q;
                        if (str2 == null) {
                            str2 = p13.g(R.string.shell_comp_input_placeholder, to5);
                        }
                        to5.r(false);
                        C6655pl2 I2 = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(str2, null, C1589Ph.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to5, 0, 0, 65530);
                        to2 = to5;
                        z2 = false;
                    } else {
                        to2 = to5;
                        z2 = false;
                    }
                    to2.r(z2);
                    interfaceC0959Jf02.j(to2, Integer.valueOf(i3 & 14));
                    to2.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    InterfaceC0216Cb1 m = a.m(c9113zb13, 16);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to6, 0);
                    int i5 = to6.P;
                    InterfaceC3431ct1 n3 = to6.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to6, m);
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
                    YQ2.c(to6, JO.f, a);
                    YQ2.c(to6, JO.e, n3);
                    C6060nO c6060nO3 = JO.g;
                    if (to6.O || !TX2.b(to6.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to6, i5, c6060nO3);
                    }
                    YQ2.c(to6, JO.d, h3);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(this.P, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to6, 0, 0, 65530);
                    AbstractC8216w03.a(to6, d.f(c9113zb13, 6));
                    c1589Ph.a();
                    AbstractC2020Tk2.b(this.Q, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, UO2.e(19), 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to6, 0, 6, 64506);
                    to6.r(true);
                }
                return C0589Fq2.a;
        }
    }
}
