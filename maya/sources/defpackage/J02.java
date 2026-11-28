package defpackage;

/* loaded from: classes.dex */
public final class J02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ B02 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J02(B02 b02, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, CS cs) {
        super(2, cs);
        this.S = b02;
        this.T = z;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = interfaceC1367Nd14;
        this.Y = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((J02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new J02(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        B02 b02 = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            b02.getClass();
            obj = KX2.h(AbstractC7349sY.b, new C8215w02(this.T, b02, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                this.X.setValue(b02.a());
                this.Y.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        SB sb = (SB) obj;
        this.U.setValue(sb.a);
        this.V.setValue(sb.c);
        this.W.setValue(Boolean.valueOf(sb.b == 4));
        this.R = 2;
        if (b02.m(this) == enumC7579tT) {
            return enumC7579tT;
        }
        this.X.setValue(b02.a());
        this.Y.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
