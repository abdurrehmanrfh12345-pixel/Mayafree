package defpackage;

/* loaded from: classes.dex */
public final class QS0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QS0(C0204By1 c0204By1, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = c0204By1;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((QS0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new QS0(this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
        if (i == 0) {
            LX2.c(obj);
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = this.T.R(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        C0624Fz1 c0624Fz1 = (C0624Fz1) obj;
        if (c0624Fz1 == null) {
            C4061fP c4061fP = TS0.a;
            c0624Fz1 = (C0624Fz1) interfaceC1367Nd12.getValue();
        }
        C4061fP c4061fP2 = TS0.a;
        interfaceC1367Nd1.setValue(c0624Fz1);
        return C0589Fq2.a;
    }
}
