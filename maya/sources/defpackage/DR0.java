package defpackage;

/* loaded from: classes.dex */
public final class DR0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1221Lt S;
    public final /* synthetic */ C8683xt T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DR0(C1221Lt c1221Lt, C8683xt c8683xt, CS cs) {
        super(2, cs);
        this.S = c1221Lt;
        this.T = c8683xt;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DR0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new DR0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            long j = this.T.a;
            this.R = 1;
            C1221Lt c1221Lt = this.S;
            c1221Lt.getClass();
            if (KX2.h(AbstractC7349sY.b, new C1014Jt(c1221Lt, j, null), this) == enumC7579tT) {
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
