package defpackage;

/* renamed from: Yc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2508Yc2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0216Cb1 O;
    public final /* synthetic */ InterfaceC5352kY1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ C0794Hq S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC0959Jf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2508Yc2(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, long j, float f, C0794Hq c0794Hq, float f2, C5802mM c5802mM) {
        super(2);
        this.O = interfaceC0216Cb1;
        this.P = interfaceC5352kY1;
        this.Q = j;
        this.R = f;
        this.S = c0794Hq;
        this.T = f2;
        this.U = c5802mM;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [vd2, Jf0] */
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        int intValue = ((Number) obj2).intValue() & 3;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (intValue == 2 && to.F()) {
            to.V();
        } else {
            long d = AbstractC3118bd2.d(this.Q, this.R, to);
            float B = ((PW) to.l(AbstractC3560dP.f)).B(this.T);
            InterfaceC0216Cb1 a = AbstractC8372wd2.a(AbstractC6832qT1.b(AbstractC3118bd2.c(this.O, this.P, d, this.S, B), false, C7002r92.X), c0589Fq2, new AbstractC8122vd2(2, null));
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
            this.U.j(to, 0);
            to.r(true);
        }
        return c0589Fq2;
    }
}
