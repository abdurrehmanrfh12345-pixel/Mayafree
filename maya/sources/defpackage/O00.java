package defpackage;

/* loaded from: classes.dex */
public final class O00 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0959Jf0 T;
    public final /* synthetic */ R00 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O00(E00 e00, R00 r00, CS cs) {
        super(2, cs);
        this.T = e00;
        this.U = r00;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((O00) r((CS) obj2, (C8249w9) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        O00 o00 = new O00((E00) this.T, this.U, cs);
        o00.S = obj;
        return o00;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1 c1 = new C1(24, (C8249w9) this.S, this.U);
            this.R = 1;
            if (this.T.j(c1, this) == enumC7579tT) {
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
