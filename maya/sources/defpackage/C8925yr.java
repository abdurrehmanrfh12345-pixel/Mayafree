package defpackage;

/* renamed from: yr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8925yr extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC5592lW T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8925yr(InterfaceC5592lW interfaceC5592lW, CS cs) {
        super(2, cs);
        this.T = interfaceC5592lW;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8925yr) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8925yr c8925yr = new C8925yr(this.T, cs);
        c8925yr.S = obj;
        return c8925yr;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC5592lW interfaceC5592lW = this.T;
                this.R = 1;
                obj = interfaceC5592lW.J(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (C3124bf0) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
