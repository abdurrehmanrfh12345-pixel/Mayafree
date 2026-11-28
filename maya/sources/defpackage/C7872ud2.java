package defpackage;

/* renamed from: ud2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7872ud2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ UG1 O;
    public final /* synthetic */ float P;
    public final /* synthetic */ InterfaceC5370kd Q;
    public final /* synthetic */ C6620pd R;
    public final /* synthetic */ InterfaceC0543Ff0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7872ud2(UG1 ug1, float f, InterfaceC5370kd interfaceC5370kd, C6620pd c6620pd, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(1);
        this.O = ug1;
        this.P = f;
        this.Q = interfaceC5370kd;
        this.R = c6620pd;
        this.S = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long longValue = ((Number) obj).longValue();
        AbstractC1416Np2.l((C6120nd) this.O.N, longValue, this.P, this.Q, this.R, this.S);
        return C0589Fq2.a;
    }
}
