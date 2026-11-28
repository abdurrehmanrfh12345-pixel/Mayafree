package defpackage;

/* renamed from: Vt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2263Vt1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C2360Wr2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2263Vt1(C2360Wr2 c2360Wr2, CS cs) {
        super(2, cs);
        this.T = c2360Wr2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2263Vt1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2263Vt1 c2263Vt1 = new C2263Vt1(this.T, cs);
        c2263Vt1.S = obj;
        return c2263Vt1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C2360Wr2 c2360Wr2 = this.T;
                this.R = 1;
                obj = c2360Wr2.d(true, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (C0801Hr2) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
