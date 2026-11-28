package defpackage;

/* loaded from: classes.dex */
public final class A81 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public int R;
    public final /* synthetic */ G81 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ EnumC3772eF1 U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A81(G81 g81, String str, EnumC3772eF1 enumC3772eF1, long j, CS cs) {
        super(1, cs);
        this.S = g81;
        this.T = str;
        this.U = enumC3772eF1;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        EnumC3772eF1 enumC3772eF1 = this.U;
        long j = this.V;
        return new A81(this.S, this.T, enumC3772eF1, j, (CS) obj).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = G81.c(this.S, this.T, this.U, this.V, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
