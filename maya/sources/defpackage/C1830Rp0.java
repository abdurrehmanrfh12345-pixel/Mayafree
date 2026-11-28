package defpackage;

/* renamed from: Rp0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1830Rp0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C2142Up0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;
    public final /* synthetic */ QG1 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1830Rp0(C2142Up0 c2142Up0, String str, int i, QG1 qg1, long j, String str2, CS cs) {
        super(2, cs);
        this.S = c2142Up0;
        this.T = str;
        this.U = i;
        this.V = qg1;
        this.W = j;
        this.X = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1830Rp0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1830Rp0 c1830Rp0 = new C1830Rp0(this.S, this.T, this.U, this.V, this.W, this.X, cs);
        c1830Rp0.R = obj;
        return c1830Rp0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C2142Up0 c2142Up0 = this.S;
        String str = this.T;
        int i = this.U;
        try {
            rk1 = c2142Up0.O.a(str, new V6(c2142Up0, i, 2), new C1726Qp0(c2142Up0, i, this.V, this.W, str, this.X));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        return a == null ? rk1 : new C1548Ow2(20000L, 7, a.getClass().getSimpleName());
    }
}
