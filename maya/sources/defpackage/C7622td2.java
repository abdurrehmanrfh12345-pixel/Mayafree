package defpackage;

/* renamed from: td2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7622td2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ UG1 O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ InterfaceC5370kd Q;
    public final /* synthetic */ AbstractC7869ud R;
    public final /* synthetic */ C6620pd S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC0543Ff0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7622td2(UG1 ug1, Object obj, InterfaceC5370kd interfaceC5370kd, AbstractC7869ud abstractC7869ud, C6620pd c6620pd, float f, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(1);
        this.O = ug1;
        this.P = obj;
        this.Q = interfaceC5370kd;
        this.R = abstractC7869ud;
        this.S = c6620pd;
        this.T = f;
        this.U = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long longValue = ((Number) obj).longValue();
        InterfaceC5370kd interfaceC5370kd = this.Q;
        C0897Ip2 d = interfaceC5370kd.d();
        Object e = interfaceC5370kd.e();
        C7372sd2 c7372sd2 = new C7372sd2(0, this.S);
        C6120nd c6120nd = new C6120nd(this.P, d, this.R, longValue, e, longValue, c7372sd2);
        AbstractC1416Np2.l(c6120nd, longValue, this.T, this.Q, this.S, this.U);
        this.O.N = c6120nd;
        return C0589Fq2.a;
    }
}
