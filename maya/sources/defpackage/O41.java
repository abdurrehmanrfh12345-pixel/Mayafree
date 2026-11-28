package defpackage;

/* loaded from: classes.dex */
public final class O41 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ U41 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O41(U41 u41, CS cs) {
        super(2, cs);
        this.S = u41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((O41) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new O41(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        do {
            U41 u41 = this.S;
            if (System.currentTimeMillis() >= u41.p.g && !u41.e0.R()) {
                return C0589Fq2.a;
            }
            this.R = 1;
        } while (AbstractC4040fJ2.d(100L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
