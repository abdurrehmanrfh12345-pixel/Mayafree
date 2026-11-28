package defpackage;

/* loaded from: classes.dex */
public final class O92 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7567tQ S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC6370od U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O92(C7567tQ c7567tQ, float f, C0793Hp2 c0793Hp2, CS cs) {
        super(2, cs);
        this.S = c7567tQ;
        this.T = f;
        this.U = c0793Hp2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((O92) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new O92(this.S, this.T, (C0793Hp2) this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1569Pc c1569Pc = (C1569Pc) this.S.c;
            Float f = new Float(this.T);
            this.R = 1;
            if (C1569Pc.c(c1569Pc, f, this.U, null, this, 12) == enumC7579tT) {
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
