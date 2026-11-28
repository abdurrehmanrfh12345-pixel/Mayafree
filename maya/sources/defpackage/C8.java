package defpackage;

import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.a;

/* loaded from: classes.dex */
public final class C8 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0959Jf0 O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ InterfaceC0959Jf0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, long j, long j2, long j3, long j4, C5802mM c5802mM) {
        super(2);
        this.O = interfaceC0959Jf0;
        this.P = interfaceC0959Jf02;
        this.Q = interfaceC0959Jf03;
        this.R = j;
        this.S = j2;
        this.T = j3;
        this.U = j4;
        this.V = c5802mM;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6060nO c6060nO;
        int i = 1;
        int i2 = 0;
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 l = a.l(C9113zb1.b, M8.e);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, l);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to, c6060nO2, a);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO4);
            }
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to, c6060nO5, h);
            to.b0(-1924971291);
            InterfaceC0959Jf0 interfaceC0959Jf0 = this.O;
            if (interfaceC0959Jf0 != null) {
                AbstractC8466x03.a(AbstractC6072nR.a.a(new ZK(this.R)), AbstractC1416Np2.o(934657765, to, new A8(interfaceC0959Jf0, i2)), to, 56);
            }
            to.r(false);
            to.b0(-1924961479);
            InterfaceC0959Jf0 interfaceC0959Jf02 = this.P;
            if (interfaceC0959Jf02 == null) {
                c6060nO = c6060nO5;
            } else {
                c6060nO = c6060nO5;
                ZT2.b(this.S, AbstractC4423gq2.a(AbstractC4348gY.c, to), AbstractC1416Np2.o(434448772, to, new B8(interfaceC0959Jf0, interfaceC0959Jf02, i2)), to, 384);
            }
            to.r(false);
            to.b0(-1924936431);
            InterfaceC0959Jf0 interfaceC0959Jf03 = this.Q;
            if (interfaceC0959Jf03 != null) {
                ZT2.b(this.T, AbstractC4423gq2.a(AbstractC4348gY.e, to), AbstractC1416Np2.o(-796843771, to, new A8(interfaceC0959Jf03, i)), to, 384);
            }
            to.r(false);
            HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(C7363sb1.c0);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, horizontalAlignElement);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO2, e);
            YQ2.c(to, c6060nO3, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO4);
            }
            YQ2.c(to, c6060nO, h2);
            int i5 = AbstractC4348gY.a;
            ZT2.b(this.U, AbstractC4423gq2.a(10, to), this.V, to, 0);
            to.r(true);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
