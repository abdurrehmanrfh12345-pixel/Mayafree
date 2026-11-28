package defpackage;

/* loaded from: classes.dex */
public final class HP1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public BT1 R;
    public OP1 S;
    public String T;
    public int U;
    public final /* synthetic */ BT1 V;
    public final /* synthetic */ OP1 W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HP1(ET1 et1, OP1 op1, String str, CS cs) {
        super(2, cs);
        this.V = et1;
        this.W = op1;
        this.X = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HP1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new HP1((ET1) this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [BT1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ET1 et1;
        OP1 op1;
        String str;
        BT1 bt1;
        Throwable th;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        try {
            if (i == 0) {
                LX2.c(obj);
                BT1 bt12 = this.V;
                this.R = bt12;
                OP1 op12 = this.W;
                this.S = op12;
                String str2 = this.X;
                this.T = str2;
                this.U = 1;
                et1 = (ET1) bt12;
                if (et1.a(this) == enumC7579tT) {
                    return enumC7579tT;
                }
                op1 = op12;
                str = str2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bt1 = this.R;
                    try {
                        LX2.c(obj);
                        C3609db0 c3609db0 = (C3609db0) obj;
                        ((ET1) bt1).c();
                        return c3609db0;
                    } catch (Throwable th2) {
                        th = th2;
                        ((ET1) bt1).c();
                        throw th;
                    }
                }
                str = this.T;
                op1 = this.S;
                ?? r4 = this.R;
                LX2.c(obj);
                et1 = r4;
            }
            GP1 gp1 = new GP1(op1, str, null);
            this.R = et1;
            this.S = null;
            this.T = null;
            this.U = 2;
            Object e = AbstractC6067nP2.e(120000L, gp1, this);
            if (e == enumC7579tT) {
                return enumC7579tT;
            }
            bt1 = et1;
            obj = e;
            C3609db0 c3609db02 = (C3609db0) obj;
            ((ET1) bt1).c();
            return c3609db02;
        } catch (Throwable th3) {
            bt1 = et1;
            th = th3;
            ((ET1) bt1).c();
            throw th;
        }
    }
}
