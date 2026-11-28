package defpackage;

/* loaded from: classes.dex */
public final class G31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ InterfaceC0543Ff0 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G31(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = interfaceC0543Ff0;
        this.T = interfaceC0543Ff02;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((G31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new G31(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        O12 o12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        try {
            try {
                if (i == 0) {
                    LX2.c(obj);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.S;
                    this.R = 1;
                    obj = interfaceC0543Ff0.l(this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                o12 = (O12) obj;
            } catch (Exception unused) {
                o12 = H12.a;
            }
            if (o12 instanceof I12) {
                this.T.l(o12);
            } else {
                this.V.setValue(EX2.a(o12));
            }
            return C0589Fq2.a;
        } finally {
            L03.g(interfaceC1367Nd1, false);
        }
    }
}
