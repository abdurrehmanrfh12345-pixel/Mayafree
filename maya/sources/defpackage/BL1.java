package defpackage;

/* loaded from: classes.dex */
public final class BL1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ CL1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BL1(CL1 cl1, CS cs) {
        super(2, cs);
        this.T = cl1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((BL1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        BL1 bl1 = new BL1(this.T, cs);
        bl1.S = obj;
        return bl1;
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
            return C0589Fq2.a;
        }
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
        CL1 cl1 = this.T;
        C8601xY1 c8601xY1 = cl1.a0.a;
        C3112bc0 c3112bc0 = new C3112bc0(7, cl1, interfaceC7329sT);
        this.R = 1;
        c8601xY1.getClass();
        C8601xY1.j(c8601xY1, c3112bc0, this);
        return enumC7579tT;
    }
}
