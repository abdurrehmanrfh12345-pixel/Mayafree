package defpackage;

/* loaded from: classes.dex */
public final class DO extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ HO S;
    public final /* synthetic */ Runnable T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DO(HO ho, Runnable runnable, CS cs) {
        super(2, cs);
        this.S = ho;
        this.T = runnable;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DO) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new DO(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        HO ho = this.S;
        if (i == 0) {
            LX2.c(obj);
            C0787Ho0 c0787Ho0 = ho.e;
            this.R = 1;
            Object b = c0787Ho0.b(0.0f - c0787Ho0.b, this);
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        SP1 sp1 = ho.c;
        sp1.a.setValue(Boolean.FALSE);
        this.T.run();
        return c0589Fq2;
    }
}
