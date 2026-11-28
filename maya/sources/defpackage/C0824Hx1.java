package defpackage;

/* renamed from: Hx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0824Hx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0204By1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0824Hx1(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.T = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0824Hx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0824Hx1 c0824Hx1 = new C0824Hx1(this.T, cs);
        c0824Hx1.S = obj;
        return c0824Hx1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0204By1 c0204By1 = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                this.R = 1;
                obj = C0204By1.a(c0204By1, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (AbstractC5952mx1) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        if (a != null) {
            rk1 = new C5702lx1(a.getClass().getSimpleName());
        }
        KX2.d(c0204By1.v, null, 0, new C0720Gx1(c0204By1, (AbstractC5952mx1) rk1, null), 3);
        return C0589Fq2.a;
    }
}
