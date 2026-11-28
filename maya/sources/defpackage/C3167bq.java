package defpackage;

/* renamed from: bq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3167bq extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C1621Pp T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ C6986r52 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3167bq(boolean z, C1621Pp c1621Pp, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C6986r52 c6986r52, CS cs) {
        super(2, cs);
        this.S = z;
        this.T = c1621Pp;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = c6986r52;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3167bq) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3167bq(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
        try {
            if (i == 0) {
                LX2.c(obj);
                if (!this.S) {
                    return c0589Fq2;
                }
                C1621Pp c1621Pp = this.T;
                interfaceC1367Nd12.setValue(c1621Pp.e(true));
                if (((EnumC6418op) interfaceC1367Nd12.getValue()) != null) {
                    return c0589Fq2;
                }
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                I i2 = new I(this.W, 10);
                this.R = 1;
                obj = c1621Pp.f(8000L, i2, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            EnumC6418op enumC6418op = (EnumC6418op) obj;
            if (enumC6418op != null) {
                interfaceC1367Nd12.setValue(enumC6418op);
            }
            return c0589Fq2;
        } finally {
            interfaceC1367Nd1.setValue(Boolean.FALSE);
        }
    }
}
