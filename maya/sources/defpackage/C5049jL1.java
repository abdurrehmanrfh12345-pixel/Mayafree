package defpackage;

/* renamed from: jL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5049jL1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C7121rd1 T;
    public final /* synthetic */ AbstractC8799yL1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5049jL1(C7121rd1 c7121rd1, C2605Zb c2605Zb, CS cs) {
        super(2, cs);
        this.T = c7121rd1;
        this.U = c2605Zb;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5049jL1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5049jL1 c5049jL1 = new C5049jL1(this.T, (C2605Zb) this.U, cs);
        c5049jL1.S = obj;
        return c5049jL1;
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
        C8601xY1 c8601xY1 = this.T.a;
        C3112bc0 c3112bc0 = new C3112bc0(6, (C2605Zb) this.U, interfaceC7329sT);
        this.R = 1;
        c8601xY1.getClass();
        C8601xY1.j(c8601xY1, c3112bc0, this);
        return enumC7579tT;
    }
}
