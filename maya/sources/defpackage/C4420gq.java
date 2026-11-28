package defpackage;

/* renamed from: gq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4420gq extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2723a32 S;
    public final /* synthetic */ C6668pp T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC0543Ff0 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4420gq(C2723a32 c2723a32, C6668pp c6668pp, String str, SC sc, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.S = c2723a32;
        this.T = c6668pp;
        this.U = str;
        this.V = sc;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
        this.Y = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4420gq) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        return new C4420gq(this.S, this.T, this.U, (SC) this.V, interfaceC1367Nd1, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        O12 d12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        try {
            try {
                if (i == 0) {
                    LX2.c(obj);
                    C2723a32 c2723a32 = this.S;
                    String str = this.T.a;
                    String str2 = this.U;
                    this.R = 1;
                    c2723a32.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C3972f22(null, c2723a32, str, str2), this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                d12 = (O12) obj;
            } catch (Exception unused) {
                d12 = new D12(EnumC6418op.Z);
            }
            if (d12 instanceof I12) {
                this.V.l(d12);
            } else if (TX2.b(d12, J12.a)) {
                this.X.setValue(Boolean.TRUE);
            } else {
                this.Y.setValue(EX2.a(d12));
            }
            return C0589Fq2.a;
        } finally {
            interfaceC1367Nd1.setValue(Boolean.FALSE);
        }
    }
}
