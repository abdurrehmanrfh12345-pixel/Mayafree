package defpackage;

/* renamed from: Sw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1963Sw1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1963Sw1(C0204By1 c0204By1, String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.T = c0204By1;
        this.U = str;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1963Sw1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1963Sw1(this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            C0555Fi0 c0555Fi0 = C0204By1.Y;
            C0204By1 c0204By1 = this.T;
            c0204By1.getClass();
            Object i2 = C0204By1.i(c0204By1, 0L, new C8036vI0(this.U, (String) null), this, 3);
            if (i2 == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
            obj = i2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((AbstractC4701hx1) obj);
        this.W.setValue(2);
        return C0589Fq2.a;
    }
}
