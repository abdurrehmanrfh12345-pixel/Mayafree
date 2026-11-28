package defpackage;

/* loaded from: classes.dex */
public final class QR1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1569Pc S;
    public final /* synthetic */ float T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC1139Ky0 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QR1(C1569Pc c1569Pc, float f, boolean z, InterfaceC1139Ky0 interfaceC1139Ky0, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c1569Pc;
        this.T = f;
        this.U = z;
        this.V = interfaceC1139Ky0;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((QR1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new QR1(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1139Ky0 interfaceC1139Ky0 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        if (i == 0) {
            LX2.c(obj);
            C1569Pc c1569Pc = this.S;
            float f = ((LZ) c1569Pc.e.getValue()).N;
            float f2 = this.T;
            if (!LZ.a(f, f2)) {
                if (this.U) {
                    InterfaceC1139Ky0 interfaceC1139Ky02 = (InterfaceC1139Ky0) interfaceC1367Nd1.getValue();
                    this.R = 2;
                    if (F20.a(c1569Pc, f2, interfaceC1139Ky02, interfaceC1139Ky0, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    LZ lz = new LZ(f2);
                    this.R = 1;
                    if (c1569Pc.e(this, lz) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
            }
            return C0589Fq2.a;
        }
        if (i != 1 && i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        interfaceC1367Nd1.setValue(interfaceC1139Ky0);
        return C0589Fq2.a;
    }
}
