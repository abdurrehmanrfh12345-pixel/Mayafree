package defpackage;

/* loaded from: classes.dex */
public final class IP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public BT1 R;
    public QP0 S;
    public String T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ BT1 W;
    public final /* synthetic */ QP0 X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IP0(ET1 et1, QP0 qp0, String str, CS cs) {
        super(2, cs);
        this.W = et1;
        this.X = qp0;
        this.Y = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((IP0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        IP0 ip0 = new IP0((ET1) this.W, this.X, this.Y, cs);
        ip0.V = obj;
        return ip0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:1|(1:(1:(9:5|6|7|8|9|(1:11)(1:20)|12|13|14)(2:25|26))(1:27))(2:36|(1:38)(1:39))|28|29|(1:31)(7:32|8|9|(0)(0)|12|13|14)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0067, code lost:
    
        r0 = r9;
        r9 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Type inference failed for: r5v1, types: [BT1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        ET1 et1;
        QP0 qp0;
        String str;
        BT1 bt1;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        Object obj2 = null;
        if (i == 0) {
            LX2.c(obj);
            this.V = (InterfaceC7329sT) this.V;
            BT1 bt12 = this.W;
            this.R = bt12;
            QP0 qp02 = this.X;
            this.S = qp02;
            String str2 = this.Y;
            this.T = str2;
            this.U = 1;
            et1 = (ET1) bt12;
            if (et1.a(this) == enumC7579tT) {
                return enumC7579tT;
            }
            qp0 = qp02;
            str = str2;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bt1 = (BT1) this.V;
                try {
                    LX2.c(obj);
                    rk1 = (U42) obj;
                } catch (Throwable th) {
                    Throwable th2 = th;
                    try {
                        rk1 = new RK1(th2);
                        if (rk1 instanceof RK1) {
                        }
                        return (U42) obj2;
                    } finally {
                        ((ET1) bt1).c();
                    }
                }
                if (rk1 instanceof RK1) {
                    obj2 = rk1;
                }
                return (U42) obj2;
            }
            str = this.T;
            qp0 = this.S;
            ?? r5 = this.R;
            LX2.c(obj);
            et1 = r5;
        }
        this.V = et1;
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = 2;
        Object g = qp0.g(str, this);
        if (g == enumC7579tT) {
            return enumC7579tT;
        }
        bt1 = et1;
        obj = g;
        rk1 = (U42) obj;
        if (rk1 instanceof RK1) {
        }
        return (U42) obj2;
    }
}
