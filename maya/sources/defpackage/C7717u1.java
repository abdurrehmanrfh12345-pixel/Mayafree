package defpackage;

/* renamed from: u1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7717u1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ C2663Zp1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7717u1(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.S = interfaceC0543Ff0;
        this.T = interfaceC1367Nd1;
        this.U = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7717u1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7717u1(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        C2663Zp1 c2663Zp1 = this.U;
        try {
            if (i == 0) {
                LX2.c(obj);
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.S;
                this.R = 1;
                if (interfaceC0543Ff0.l(this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            interfaceC1367Nd1.setValue(Boolean.FALSE);
            AbstractC4244g8.o(1, c2663Zp1);
            return C0589Fq2.a;
        } catch (Throwable th) {
            interfaceC1367Nd1.setValue(Boolean.FALSE);
            AbstractC4244g8.o(1, c2663Zp1);
            throw th;
        }
    }
}
