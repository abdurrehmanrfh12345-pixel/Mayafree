package defpackage;

/* loaded from: classes.dex */
public final class N41 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C8741y7 T;
    public final /* synthetic */ U41 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N41(String str, C8741y7 c8741y7, U41 u41, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = c8741y7;
        this.U = u41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((N41) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new N41(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        U41 u41 = this.U;
        if (i == 0) {
            LX2.c(obj);
            M41 m41 = new M41(u41, null);
            this.R = 1;
            if (AbstractC6067nP2.e(10000L, m41, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        String g = AbstractC6454oy.g(new StringBuilder("[DUET] Boss ne dusre device pe kaha: \""), this.S, "\". Jawab wahan wali Maya degi; tum tabhi bolo jab baat tum par aaye.");
        if (this.T != null) {
            InterfaceC3945ew2 interfaceC3945ew2 = u41.W;
            (interfaceC3945ew2 != null ? interfaceC3945ew2 : null).j(g);
        } else {
            InterfaceC3945ew2 interfaceC3945ew22 = u41.W;
            (interfaceC3945ew22 != null ? interfaceC3945ew22 : null).h(g);
        }
        return C0589Fq2.a;
    }
}
