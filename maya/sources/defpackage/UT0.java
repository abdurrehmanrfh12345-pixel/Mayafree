package defpackage;

/* loaded from: classes.dex */
public final class UT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C5129jf1 T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C5218k10 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UT0(C5129jf1 c5129jf1, InterfaceC7329sT interfaceC7329sT, String str, C5218k10 c5218k10, CS cs) {
        super(2, cs);
        this.T = c5129jf1;
        this.U = interfaceC7329sT;
        this.V = str;
        this.W = c5218k10;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((UT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        UT0 ut0 = new UT0(this.T, this.U, this.V, this.W, cs);
        ut0.S = obj;
        return ut0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            throw new RuntimeException();
        }
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
        C8601xY1 c8601xY1 = C6139nh2.n;
        C7761uC c7761uC = new C7761uC(this.T, interfaceC7329sT, this.U, this.V, this.W);
        this.R = 1;
        c8601xY1.getClass();
        C8601xY1.j(c8601xY1, c7761uC, this);
        return enumC7579tT;
    }
}
