package defpackage;

/* renamed from: fQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4065fQ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ WP S;
    public final /* synthetic */ YP T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC0439Ef0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4065fQ(WP wp, YP yp, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.S = wp;
        this.T = yp;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4065fQ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4065fQ(this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object i;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
        if (i2 == 0) {
            LX2.c(obj);
            G03.f(interfaceC1367Nd12, true);
            interfaceC1367Nd1.setValue(null);
            String str = (String) this.W.getValue();
            this.R = 1;
            i = this.S.i(this.T, str, this);
            if (i == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            i = ((SK1) obj).N;
        }
        if (!(i instanceof RK1)) {
            G03.f(interfaceC1367Nd12, false);
            this.X.a();
        }
        Throwable a = SK1.a(i);
        if (a != null) {
            G03.f(interfaceC1367Nd12, false);
            interfaceC1367Nd1.setValue(a.getMessage());
        }
        return C0589Fq2.a;
    }
}
