package defpackage;

/* loaded from: classes.dex */
public final class T41 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ U41 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T41(U41 u41, CS cs) {
        super(2, cs);
        this.S = u41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((T41) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new T41(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(12000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        if ((this.S.c0.B instanceof C0918Iv) && this.S.c0.r().equals("duet")) {
            this.S.c0.l("hangup");
        }
        return C0589Fq2.a;
    }
}
