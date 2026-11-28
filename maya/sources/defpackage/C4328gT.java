package defpackage;

/* renamed from: gT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4328gT extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC2640Zj2 T;
    public final /* synthetic */ C8900yk2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4328gT(InterfaceC2640Zj2 interfaceC2640Zj2, C8900yk2 c8900yk2, CS cs) {
        super(2, cs);
        this.T = interfaceC2640Zj2;
        this.U = c8900yk2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4328gT) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4328gT c4328gT = new C4328gT(this.T, this.U, cs);
        c4328gT.S = obj;
        return c4328gT;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C4077fT c4077fT = new C4077fT((C0329Dd2) this.S, this.T, this.U, null);
            this.R = 1;
            if (AbstractC5815mP0.c(c4077fT, this) == enumC7579tT) {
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
