package defpackage;

/* loaded from: classes.dex */
public final class KM0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ long T;
    public final /* synthetic */ DE1 U;
    public final /* synthetic */ C1569Pc V;
    public final /* synthetic */ C2663Zp1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KM0(long j, MF2 mf2, C1569Pc c1569Pc, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.T = j;
        this.U = mf2;
        this.V = c1569Pc;
        this.W = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((KM0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        KM0 km0 = new KM0(this.T, (MF2) this.U, this.V, this.W, cs);
        km0.S = obj;
        return km0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1974Sz0 d;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            d = KX2.d((InterfaceC7329sT) this.S, null, 0, new JM0(this.V, null), 3);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            d = (InterfaceC1974Sz0) this.S;
            LX2.c(obj);
        }
        while (System.currentTimeMillis() - this.T < 770) {
            int g = this.U.g(1, 7);
            C0021Ae2 c0021Ae2 = NM0.a;
            this.W.i(g);
            this.S = d;
            this.R = 1;
            if (AbstractC4040fJ2.d(85L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        this.S = null;
        this.R = 2;
        if (d.r0(this) == enumC7579tT) {
            return enumC7579tT;
        }
        return C0589Fq2.a;
    }
}
