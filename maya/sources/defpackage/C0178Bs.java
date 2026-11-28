package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.ui.browser.BrowserActivity;

/* renamed from: Bs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0178Bs extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ BrowserActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0178Bs(BrowserActivity browserActivity, int i) {
        super(2);
        this.O = i;
        this.P = browserActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C0030Ah c0030Ah = C0030Ah.N;
                    InterfaceC1367Nd1 b = AbstractC6217o03.b(C0030Ah.T, to);
                    boolean z = ((Number) b.getValue()).intValue() >= 0 && c0030Ah.e();
                    Integer valueOf = Integer.valueOf(((Number) b.getValue()).intValue());
                    BrowserActivity browserActivity = this.P;
                    AbstractC6793qJ2.e(to, new C0074As(browserActivity, null), valueOf);
                    InterfaceC0216Cb1 interfaceC0216Cb1 = C9113zb1.b;
                    FillElement fillElement = d.c;
                    C2657Zo c2657Zo = C7363sb1.O;
                    I61 e = AbstractC5426kr.e(c2657Zo, false);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, fillElement);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z2 = to.a instanceof InterfaceC1693Qh;
                    if (!z2) {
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
                    if (z) {
                        interfaceC0216Cb1 = AbstractC6832qT1.a(interfaceC0216Cb1, C2908ao.W);
                    }
                    InterfaceC0216Cb1 k = fillElement.k(interfaceC0216Cb1);
                    I61 e2 = AbstractC5426kr.e(c2657Zo, false);
                    int i2 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, k);
                    if (!z2) {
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
                    BrowserActivity.o(browserActivity, to, 8);
                    to.r(true);
                    to.b0(-300031092);
                    if (z) {
                        PU2.a(false, new C7679ts(browserActivity, 1), to, 0, 1);
                        FT2.a(C2908ao.X, null, null, null, false, to, 6, 30);
                    }
                    to.r(false);
                    to.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2734a61.a(AbstractC1416Np2.o(849349488, to2, new C0178Bs(this.P, 0)), to2, 6);
                }
                return C0589Fq2.a;
        }
    }
}
