package defpackage;

/* renamed from: oF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6276oF1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC1063Kf0 T;
    public final /* synthetic */ InterfaceC1359Nb1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6276oF1(C6776qF1 c6776qF1, InterfaceC1359Nb1 interfaceC1359Nb1, CS cs) {
        super(2, cs);
        this.T = c6776qF1;
        this.U = interfaceC1359Nb1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6276oF1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6276oF1 c6276oF1 = new C6276oF1((C6776qF1) this.T, this.U, cs);
        c6276oF1.S = obj;
        return c6276oF1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            this.R = 1;
            if (this.T.i(interfaceC7329sT, this.U, this) == enumC7579tT) {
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
