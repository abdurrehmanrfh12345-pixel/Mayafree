package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.selection.b;

/* renamed from: Ye2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2516Ye2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0216Cb1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ C7121rd1 Q;
    public final /* synthetic */ InterfaceC0091Aw0 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC1063Kf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2516Ye2(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, C7121rd1 c7121rd1, InterfaceC0091Aw0 interfaceC0091Aw0, boolean z2, InterfaceC0439Ef0 interfaceC0439Ef0, C5802mM c5802mM) {
        super(2);
        this.O = interfaceC0216Cb1;
        this.P = z;
        this.Q = c7121rd1;
        this.R = interfaceC0091Aw0;
        this.S = z2;
        this.T = interfaceC0439Ef0;
        this.U = c5802mM;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            JL1 jl1 = new JL1(4);
            InterfaceC0216Cb1 d = d.d(b.a(this.O, this.P, this.Q, this.R, this.S, jl1, this.T), 1.0f);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.e, C7363sb1.b0, to, 54);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            this.U.i(C7797uL.a, to, 6);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
