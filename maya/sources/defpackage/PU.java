package defpackage;

/* loaded from: classes.dex */
public final class PU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4838iV T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PU(C4838iV c4838iV, CS cs) {
        super(2, cs);
        this.T = c4838iV;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((PU) r((CS) obj2, (TC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        PU pu = new PU(this.T, cs);
        pu.S = obj;
        return pu;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            TC1 tc1 = (TC1) this.S;
            C4838iV c4838iV = this.T;
            F82 d = KX2.d(tc1, null, 2, new OU(c4838iV, null), 1);
            C2190Vb0 c2190Vb0 = new C2190Vb0(new C2398Xb0(new LU(d, null), c4838iV.R), new MU(d, null, 0));
            C5862mb c5862mb = new C5862mb(tc1, 1);
            this.R = 1;
            if (c2190Vb0.a(c5862mb, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
