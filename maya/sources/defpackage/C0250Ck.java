package defpackage;

/* renamed from: Ck, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0250Ck extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C9114zb2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0250Ck(boolean z, String str, String str2, C9114zb2 c9114zb2, CS cs) {
        super(2, cs);
        this.T = z;
        this.U = str;
        this.V = str2;
        this.W = c9114zb2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0250Ck) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0250Ck c0250Ck = new C0250Ck(this.T, this.U, this.V, this.W, cs);
        c0250Ck.S = obj;
        return c0250Ck;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0053 A[ORIG_RETURN, RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            C9114zb2 c9114zb2 = this.W;
            boolean z = this.T;
            String str = this.U;
            String str2 = this.V;
            if (z) {
                rk1 = new C7886uh0("", C7886uh0.p, 0, false, false, 60).c(str, str2);
                if (rk1 instanceof RK1) {
                    return rk1;
                }
                return null;
            }
            this.R = 1;
            obj = c9114zb2.o(str, str2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        rk1 = (String) obj;
        if (rk1 instanceof RK1) {
        }
    }
}
