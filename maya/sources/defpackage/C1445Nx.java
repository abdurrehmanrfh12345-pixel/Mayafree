package defpackage;

/* renamed from: Nx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1445Nx extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public EC1 R;
    public C1237Lx S;
    public int T;
    public final /* synthetic */ C3699dy U;
    public final /* synthetic */ String V = "front";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1445Nx(C3699dy c3699dy, CS cs) {
        super(2, cs);
        this.U = c3699dy;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1445Nx) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1445Nx(this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EC1 ec1;
        C1237Lx c1237Lx;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C3699dy c3699dy = this.U;
        if (i == 0) {
            LX2.c(obj);
            this.T = 1;
            obj = C3699dy.a(c3699dy, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1237Lx = this.S;
                ec1 = this.R;
                LX2.c(obj);
                byte[] bArr = (byte[]) obj;
                ec1.e();
                c1237Lx.c();
                return bArr;
            }
            LX2.c(obj);
        }
        EC1 ec12 = (EC1) obj;
        if (ec12 == null) {
            return null;
        }
        C1237Lx c1237Lx2 = new C1237Lx(0);
        c1237Lx2.O.g(EnumC6037nI0.R);
        C1322Ms0 c1322Ms0 = new C1322Ms0(1);
        c1322Ms0.b.p(C3931et0.O, 1);
        C3680dt0 d = c1322Ms0.d();
        try {
            ec12.e();
            ec12.a(c1237Lx2, C3699dy.b(c3699dy, this.V), d);
            this.R = ec12;
            this.S = c1237Lx2;
            this.T = 2;
            C1865Ry c1865Ry = new C1865Ry(1, UX2.b(this));
            c1865Ry.w();
            d.I(RQ2.c(c3699dy.a), new C1341Mx(c1865Ry));
            Object u = c1865Ry.u();
            if (u == enumC7579tT) {
                return enumC7579tT;
            }
            ec1 = ec12;
            obj = u;
            c1237Lx = c1237Lx2;
            byte[] bArr2 = (byte[]) obj;
            ec1.e();
            c1237Lx.c();
            return bArr2;
        } catch (Exception unused) {
            c1237Lx2.c();
            return null;
        }
    }
}
