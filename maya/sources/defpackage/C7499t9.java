package defpackage;

/* renamed from: t9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7499t9 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC1167Lf0 T;
    public final /* synthetic */ C6027nF2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7499t9(InterfaceC1167Lf0 interfaceC1167Lf0, C6027nF2 c6027nF2, CS cs) {
        super(2, cs);
        this.T = interfaceC1167Lf0;
        this.U = c6027nF2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7499t9) r((CS) obj2, (C1727Qp1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7499t9 c7499t9 = new C7499t9(this.T, this.U, cs);
        c7499t9.S = obj;
        return c7499t9;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1727Qp1 c1727Qp1 = (C1727Qp1) this.S;
            C8064vP0 c8064vP0 = (C8064vP0) c1727Qp1.N;
            C7749u9 c7749u9 = (C7749u9) this.U.n;
            this.R = 1;
            if (this.T.q(c7749u9, c8064vP0, c1727Qp1.O, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
