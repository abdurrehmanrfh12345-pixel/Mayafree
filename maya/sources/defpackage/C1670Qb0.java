package defpackage;

/* renamed from: Qb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1670Qb0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ BI0 T;
    public final /* synthetic */ EnumC6037nI0 U;
    public final /* synthetic */ InterfaceC5580lT V;
    public final /* synthetic */ InterfaceC1047Kb0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1670Qb0(BI0 bi0, EnumC6037nI0 enumC6037nI0, InterfaceC5580lT interfaceC5580lT, InterfaceC1047Kb0 interfaceC1047Kb0, CS cs) {
        super(2, cs);
        this.T = bi0;
        this.U = enumC6037nI0;
        this.V = interfaceC5580lT;
        this.W = interfaceC1047Kb0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1670Qb0) r((CS) obj2, (RC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1670Qb0 c1670Qb0 = new C1670Qb0(this.T, this.U, this.V, this.W, cs);
        c1670Qb0.S = obj;
        return c1670Qb0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            RC1 rc1 = (RC1) this.S;
            C1566Pb0 c1566Pb0 = new C1566Pb0(this.V, this.W, rc1, null);
            this.R = 1;
            if (CX2.b(this.T, this.U, c1566Pb0, this) == enumC7579tT) {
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
