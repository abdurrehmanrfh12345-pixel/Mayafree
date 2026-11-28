package defpackage;

/* loaded from: classes.dex */
public final class SS0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C7486t52 R;
    public String S;
    public int T;
    public final /* synthetic */ C7486t52 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C0204By1 W;
    public final /* synthetic */ C7486t52 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SS0(C7486t52 c7486t52, String str, C0204By1 c0204By1, C7486t52 c7486t522, CS cs) {
        super(2, cs);
        this.U = c7486t52;
        this.V = str;
        this.W = c0204By1;
        this.X = c7486t522;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SS0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SS0(this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C7486t52 c7486t52;
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        String str2 = this.V;
        if (i == 0) {
            LX2.c(obj);
            c7486t52 = this.U;
            this.R = c7486t52;
            this.S = str2;
            this.T = 1;
            obj = this.W.b(str2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            str = str2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.S;
            c7486t52 = this.R;
            LX2.c(obj);
        }
        c7486t52.put(str, obj);
        this.X.remove(str2);
        return C0589Fq2.a;
    }
}
