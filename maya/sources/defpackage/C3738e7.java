package defpackage;

/* renamed from: e7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3738e7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C8487x6 T;
    public final /* synthetic */ C6484p5 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3738e7(C8487x6 c8487x6, C6484p5 c6484p5, long j, long j2, CS cs) {
        super(2, cs);
        this.T = c8487x6;
        this.U = c6484p5;
        this.V = j;
        this.W = j2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3738e7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3738e7 c3738e7 = new C3738e7(this.T, this.U, this.V, this.W, cs);
        c3738e7.S = obj;
        return c3738e7;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005d  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        ML ml;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C8487x6 c8487x6 = this.T;
            NL nl = c8487x6.d;
            C6484p5 c6484p5 = this.U;
            long j = this.V;
            long j2 = this.W;
            try {
                InterfaceC1167Lf0 interfaceC1167Lf0 = (InterfaceC1167Lf0) c6484p5.c;
                Long l = new Long(j);
                Long l2 = new Long(j2);
                C8461x c8461x = new C8461x(c8487x6, 2);
                this.S = nl;
                this.R = 1;
                obj = interfaceC1167Lf0.q(l, l2, c8461x, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                ml = nl;
            } catch (Throwable th) {
                th = th;
                ml = nl;
                rk1 = new RK1(th);
                EnumC1385Ni enumC1385Ni = EnumC1385Ni.Q;
                if (rk1 instanceof RK1) {
                }
                ((NL) ml).h0(rk1);
                return C0589Fq2.a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ml = (ML) this.S;
            try {
                LX2.c(obj);
            } catch (Throwable th2) {
                th = th2;
                rk1 = new RK1(th);
                EnumC1385Ni enumC1385Ni2 = EnumC1385Ni.Q;
                if (rk1 instanceof RK1) {
                }
                ((NL) ml).h0(rk1);
                return C0589Fq2.a;
            }
        }
        rk1 = (EnumC1385Ni) obj;
        EnumC1385Ni enumC1385Ni22 = EnumC1385Ni.Q;
        if (rk1 instanceof RK1) {
            rk1 = enumC1385Ni22;
        }
        ((NL) ml).h0(rk1);
        return C0589Fq2.a;
    }
}
