package defpackage;

/* loaded from: classes.dex */
public final class VP1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC6370od U;
    public final /* synthetic */ RG1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VP1(float f, InterfaceC6370od interfaceC6370od, RG1 rg1, CS cs) {
        super(2, cs);
        this.T = f;
        this.U = interfaceC6370od;
        this.V = rg1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VP1) r((CS) obj2, (ZP1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        VP1 vp1 = new VP1(this.T, this.U, this.V, cs);
        vp1.S = obj;
        return vp1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            int i2 = 2;
            C0176Br1 c0176Br1 = new C0176Br1(i2, this.V, (ZP1) this.S);
            this.R = 1;
            if (AbstractC1416Np2.c(0.0f, this.T, this.U, c0176Br1, this, 4) == enumC7579tT) {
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
