package defpackage;

import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.a;

/* loaded from: classes.dex */
public final class B8 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B8(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, int i) {
        super(2);
        this.O = i;
        this.P = interfaceC0959Jf0;
        this.Q = interfaceC0959Jf02;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = 1;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.P;
        InterfaceC0959Jf0 interfaceC0959Jf02 = this.Q;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    InterfaceC0216Cb1 k = a.l(C9113zb1.b, M8.g).k(new HorizontalAlignElement(interfaceC0959Jf0 == null ? C7363sb1.a0 : C7363sb1.b0));
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i2 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, k);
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
                    YQ2.c(to, JO.f, e);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to, i2, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    interfaceC0959Jf02.j(to, 0);
                    to.r(true);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                } else {
                    to2.b0(1497073862);
                    if (interfaceC0959Jf0 != null) {
                        interfaceC0959Jf0.j(to2, 0);
                    }
                    to2.r(false);
                    interfaceC0959Jf02.j(to2, 0);
                }
                return c0589Fq2;
            default:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to3.F()) {
                    to3.V();
                } else {
                    float f = M8.a;
                    M8.b(AbstractC1416Np2.o(1887135077, to3, new B8(interfaceC0959Jf0, (C5802mM) interfaceC0959Jf02, i)), to3, 438);
                }
                return c0589Fq2;
        }
    }
}
