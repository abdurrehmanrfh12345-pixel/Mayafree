package defpackage;

/* loaded from: classes.dex */
public final class GT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ IW1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GT0(IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.T = iw1;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GT0(this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        IW1 iw1 = this.T;
        if (i == 0) {
            LX2.c(obj);
            this.S = 1;
            obj = AbstractC7070rQ2.i(iw1.f, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1367Nd1 = this.R;
                LX2.c(obj);
                interfaceC1367Nd1.setValue(Integer.valueOf(((Number) obj).intValue()));
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        V41 v41 = (V41) obj;
        this.U.setValue(v41.h);
        this.V.setValue(v41.I);
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
        this.R = interfaceC1367Nd12;
        this.S = 2;
        Object D = iw1.D(this);
        if (D == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC1367Nd1 = interfaceC1367Nd12;
        obj = D;
        interfaceC1367Nd1.setValue(Integer.valueOf(((Number) obj).intValue()));
        return C0589Fq2.a;
    }
}
