package defpackage;

/* loaded from: classes.dex */
public final class DQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ QP0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ U42 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DQ0(QP0 qp0, String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, U42 u42, CS cs) {
        super(2, cs);
        this.T = qp0;
        this.U = str;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
        this.Z = u42;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new DQ0(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x006a  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Object obj2;
        U42 u42;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Y;
        String str = this.U;
        QP0 qp0 = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.V;
        C7634tg2 c7634tg2 = null;
        if (i == 0) {
            LX2.c(obj);
            interfaceC1367Nd13.setValue(Boolean.TRUE);
            String str2 = (String) this.W.getValue();
            interfaceC1367Nd1 = this.X;
            this.R = interfaceC1367Nd1;
            this.S = 1;
            obj = qp0.e(str, str2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                u42 = (U42) obj;
                if (u42 != null) {
                    U42 u422 = this.Z;
                    c7634tg2 = AbstractC7098rX2.e((C5040jJ0) u42.j, u422 != null ? u422.f : null, u422 != null ? u422.g : null);
                }
                interfaceC1367Nd12.setValue(c7634tg2);
                interfaceC1367Nd13.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        U42 u423 = (U42) obj;
        if (u423 == null || (obj2 = u423.j) == null) {
            obj2 = H30.N;
        }
        interfaceC1367Nd1.setValue(obj2);
        if (((C7634tg2) interfaceC1367Nd12.getValue()) == null) {
            this.R = null;
            this.S = 2;
            obj = qp0.d(str, "1y", this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            u42 = (U42) obj;
            if (u42 != null) {
            }
            interfaceC1367Nd12.setValue(c7634tg2);
        }
        interfaceC1367Nd13.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
