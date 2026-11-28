package defpackage;

import androidx.compose.foundation.selection.b;
import androidx.compose.material3.MinimumInteractiveModifier;

/* renamed from: ad2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2867ad2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0216Cb1 O;
    public final /* synthetic */ InterfaceC5352kY1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ C0794Hq S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C7121rd1 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ InterfaceC0439Ef0 W;
    public final /* synthetic */ float X;
    public final /* synthetic */ InterfaceC0959Jf0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2867ad2(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, long j, float f, C0794Hq c0794Hq, boolean z, C7121rd1 c7121rd1, boolean z2, InterfaceC0439Ef0 interfaceC0439Ef0, float f2, C5802mM c5802mM) {
        super(2);
        this.O = interfaceC0216Cb1;
        this.P = interfaceC5352kY1;
        this.Q = j;
        this.R = f;
        this.S = c0794Hq;
        this.T = z;
        this.U = c7121rd1;
        this.V = z2;
        this.W = interfaceC0439Ef0;
        this.X = f2;
        this.Y = c5802mM;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            C3356ca2 c3356ca2 = AbstractC1346My0.a;
            InterfaceC0216Cb1 c = AbstractC3118bd2.c(this.O.k(MinimumInteractiveModifier.b), this.P, AbstractC3118bd2.d(this.Q, this.R, to), this.S, ((PW) to.l(AbstractC3560dP.f)).B(this.X));
            InterfaceC0091Aw0 b = AbstractC9049zL1.b(false, 0.0f, 0L, to, 0, 7);
            InterfaceC0216Cb1 a = b.a(c, this.T, this.U, b, this.V, null, this.W);
            I61 e = AbstractC5426kr.e(C7363sb1.O, true);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, a);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            this.Y.j(to, 0);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
