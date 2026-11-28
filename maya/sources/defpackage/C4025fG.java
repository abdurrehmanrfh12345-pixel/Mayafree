package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;

/* renamed from: fG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4025fG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0959Jf0 O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ InterfaceC0959Jf0 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0959Jf0 T;
    public final /* synthetic */ InterfaceC0959Jf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4025fG(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC0959Jf0 interfaceC0959Jf04, boolean z, InterfaceC0959Jf0 interfaceC0959Jf05, InterfaceC0959Jf0 interfaceC0959Jf06) {
        super(2);
        this.O = interfaceC0959Jf0;
        this.P = interfaceC0959Jf02;
        this.Q = interfaceC0959Jf03;
        this.R = interfaceC0959Jf04;
        this.S = z;
        this.T = interfaceC0959Jf05;
        this.U = interfaceC0959Jf06;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        InterfaceC0959Jf0 interfaceC0959Jf0;
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            to.b0(-2047027425);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0959Jf0 interfaceC0959Jf02 = this.O;
            if (interfaceC0959Jf02 != null) {
                interfaceC0959Jf02.j(to, 0);
                AbstractC8216w03.a(to, d.p(c9113zb1, 8));
            }
            to.r(false);
            to.b0(-2047024559);
            InterfaceC0959Jf0 interfaceC0959Jf03 = this.P;
            if (interfaceC0959Jf03 != null) {
                AbstractC2020Tk2.a(C6655pl2.a(C7562tO2.M(15.0f, C3370ce0.U, 0.0f), AbstractC2772aG.e(), 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), AbstractC1416Np2.o(-1036353066, to, new A8(interfaceC0959Jf03, 4)), to, 48);
            }
            to.r(false);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            InterfaceC0959Jf0 interfaceC0959Jf04 = this.Q;
            InterfaceC0216Cb1 q = a.q(layoutWeightElement, (interfaceC0959Jf02 != null || interfaceC0959Jf04 == null) ? 0 : 8, 0.0f, 0.0f, 0.0f, 14);
            C2657Zo c2657Zo = C7363sb1.O;
            I61 e = AbstractC5426kr.e(c2657Zo, false);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, q);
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
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            to.b0(1281210528);
            if (this.S && (interfaceC0959Jf0 = this.T) != null) {
                InterfaceC0216Cb1 f = d.f(d.d(c9113zb1, 1.0f), 20);
                I61 e2 = AbstractC5426kr.e(c2657Zo, false);
                int i2 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, f);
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
                YQ2.c(to, c6060nO, e2);
                YQ2.c(to, c6060nO2, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                    AbstractC4244g8.n(i2, to, i2, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h2);
                AbstractC2020Tk2.a(C6655pl2.a(C7562tO2.M(15.0f, C3370ce0.U, 0.0f), ZK.b(0.75f, AbstractC2772aG.e()), 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), AbstractC1416Np2.o(-231935391, to, new A8(interfaceC0959Jf0, 5)), to, 48);
                to.r(true);
            }
            to.r(false);
            this.U.j(to, 0);
            to.r(true);
            to.b0(-2047000367);
            InterfaceC0959Jf0 interfaceC0959Jf05 = this.R;
            if (interfaceC0959Jf05 != null) {
                AbstractC2020Tk2.a(C6655pl2.a(C7562tO2.M(15.0f, C3370ce0.U, 0.0f), AbstractC2772aG.e(), 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), AbstractC1416Np2.o(461093045, to, new A8(interfaceC0959Jf05, 6)), to, 48);
            }
            to.r(false);
            if (interfaceC0959Jf04 != null) {
                interfaceC0959Jf04.j(to, 0);
            }
        }
        return C0589Fq2.a;
    }
}
