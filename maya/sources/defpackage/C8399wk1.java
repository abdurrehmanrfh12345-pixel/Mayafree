package defpackage;

/* renamed from: wk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8399wk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0460Ek1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C0248Cj1 U;
    public final /* synthetic */ C8895yj1 V;
    public final /* synthetic */ InterfaceC0439Ef0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8399wk1(C0460Ek1 c0460Ek1, String str, C0248Cj1 c0248Cj1, C8895yj1 c8895yj1, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.S = c0460Ek1;
        this.T = str;
        this.U = c0248Cj1;
        this.V = c8895yj1;
        this.W = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8399wk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8399wk1(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC5592lW g = C0460Ek1.g(this.S, this.T, this.U.a, this.V.a, this.W);
            this.R = 1;
            obj = g.J(this);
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
