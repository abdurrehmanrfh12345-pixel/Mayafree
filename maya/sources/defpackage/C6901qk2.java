package defpackage;

/* renamed from: qk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6901qk2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C7121rd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6901qk2(InterfaceC1367Nd1 interfaceC1367Nd1, boolean z, C7121rd1 c7121rd1, CS cs) {
        super(2, cs);
        this.T = interfaceC1367Nd1;
        this.U = z;
        this.V = c7121rd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6901qk2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6901qk2(this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            interfaceC1367Nd1 = this.T;
            SB1 sb1 = (SB1) interfaceC1367Nd1.getValue();
            if (sb1 != null) {
                InterfaceC1139Ky0 tb1 = this.U ? new TB1(sb1) : new RB1(sb1);
                C7121rd1 c7121rd1 = this.V;
                if (c7121rd1 != null) {
                    this.R = interfaceC1367Nd1;
                    this.S = 1;
                    if (c7121rd1.a(tb1, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC1367Nd12 = interfaceC1367Nd1;
                }
                interfaceC1367Nd1.setValue(null);
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC1367Nd12 = this.R;
        LX2.c(obj);
        interfaceC1367Nd1 = interfaceC1367Nd12;
        interfaceC1367Nd1.setValue(null);
        return C0589Fq2.a;
    }
}
