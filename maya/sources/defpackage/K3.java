package defpackage;

/* loaded from: classes.dex */
public final class K3 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K3(IW1 iw1, boolean z, boolean z2, CS cs) {
        super(2, cs);
        this.S = iw1;
        this.T = z;
        this.U = z2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((K3) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new K3(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        boolean z = this.T;
        IW1 iw1 = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (iw1.P(z, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        if (this.U) {
            this.R = 2;
            if (DT2.c(UU1.a(IW1.g, iw1.a), new C5344kW1(z, null), this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
