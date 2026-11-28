package defpackage;

import androidx.compose.foundation.layout.d;

/* renamed from: ab1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2858ab1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ IY1 Q;
    public final /* synthetic */ C1569Pc R;
    public final /* synthetic */ InterfaceC7329sT S;
    public final /* synthetic */ InterfaceC0543Ff0 T;
    public final /* synthetic */ InterfaceC0216Cb1 U;
    public final /* synthetic */ float V;
    public final /* synthetic */ InterfaceC5352kY1 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ InterfaceC0959Jf0 a0;
    public final /* synthetic */ InterfaceC0959Jf0 b0;
    public final /* synthetic */ InterfaceC1063Kf0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2858ab1(long j, InterfaceC0439Ef0 interfaceC0439Ef0, IY1 iy1, C1569Pc c1569Pc, AS as, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, float f, InterfaceC5352kY1 interfaceC5352kY1, long j2, long j3, float f2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, C5802mM c5802mM) {
        super(2);
        this.O = j;
        this.P = interfaceC0439Ef0;
        this.Q = iy1;
        this.R = c1569Pc;
        this.S = as;
        this.T = interfaceC0543Ff0;
        this.U = interfaceC0216Cb1;
        this.V = f;
        this.W = interfaceC5352kY1;
        this.X = j2;
        this.Y = j3;
        this.Z = f2;
        this.a0 = interfaceC0959Jf0;
        this.b0 = interfaceC0959Jf02;
        this.c0 = c5802mM;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 b = AbstractC6832qT1.b(XT2.b(d.c), false, C3995f81.X);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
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
            IY1 iy1 = this.Q;
            boolean z = ((JY1) ((C2840aX) iy1.c.h).getValue()) != JY1.N;
            long j = this.O;
            InterfaceC0439Ef0 interfaceC0439Ef0 = this.P;
            AbstractC6114nb1.c(j, interfaceC0439Ef0, z, to, 0);
            AbstractC6114nb1.b(this.R, (AS) this.S, interfaceC0439Ef0, this.T, this.U, iy1, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, (C5802mM) this.c0, to, 70, 0);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
