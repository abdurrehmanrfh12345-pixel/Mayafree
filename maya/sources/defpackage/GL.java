package defpackage;

/* loaded from: classes.dex */
public final class GL extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7299sL1 S;
    public final /* synthetic */ HL T;
    public final /* synthetic */ SB1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GL(C7299sL1 c7299sL1, HL hl, SB1 sb1, CS cs) {
        super(2, cs);
        this.S = c7299sL1;
        this.T = hl;
        this.U = sb1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GL) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GL(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        SB1 sb1 = this.U;
        HL hl = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                C7299sL1 c7299sL1 = this.S;
                this.R = 1;
                if (c7299sL1.a(this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            hl.k0.g(sb1);
            AbstractC4044fK2.d(hl);
            return C0589Fq2.a;
        } catch (Throwable th) {
            hl.k0.g(sb1);
            AbstractC4044fK2.d(hl);
            throw th;
        }
    }
}
