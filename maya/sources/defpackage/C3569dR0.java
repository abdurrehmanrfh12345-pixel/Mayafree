package defpackage;

/* renamed from: dR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3569dR0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ ML T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3569dR0(ML ml, CS cs) {
        super(2, cs);
        this.T = ml;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3569dR0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3569dR0 c3569dR0 = new C3569dR0(this.T, cs);
        c3569dR0.S = obj;
        return c3569dR0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                ML ml = this.T;
                this.R = 1;
                obj = ((NL) ml).x(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (C8072vR0) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
