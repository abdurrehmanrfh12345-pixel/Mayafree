package defpackage;

/* loaded from: classes.dex */
public final class XU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Throwable R;
    public int S;
    public /* synthetic */ boolean T;
    public final /* synthetic */ C4838iV U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XU(C4838iV c4838iV, int i, CS cs) {
        super(2, cs);
        this.U = c4838iV;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((XU) r((CS) obj2, bool)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        XU xu = new XU(this.U, this.V, cs);
        xu.T = ((Boolean) obj).booleanValue();
        return xu;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Throwable th;
        int i;
        boolean z;
        I92 i92;
        boolean z2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        boolean z3 = this.S;
        C4838iV c4838iV = this.U;
        try {
        } catch (Throwable th2) {
            if (z3 != 0) {
                C4103fZ1 f = c4838iV.f();
                this.R = th2;
                this.T = z3;
                this.S = 2;
                Integer a = f.a();
                if (a == enumC7579tT) {
                    return enumC7579tT;
                }
                z = z3;
                th = th2;
                obj = a;
            } else {
                boolean z4 = z3;
                th = th2;
                i = this.V;
                z = z4;
            }
        }
        if (z3 == 0) {
            LX2.c(obj);
            boolean z5 = this.T;
            this.T = z5;
            this.S = 1;
            obj = C4838iV.e(c4838iV, z5, this);
            z3 = z5;
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (z3 != 1) {
                if (z3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.T;
                th = this.R;
                LX2.c(obj);
                i = ((Number) obj).intValue();
                IE1 ie1 = new IE1(i, th);
                z2 = z;
                i92 = ie1;
                return new C1727Qp1(i92, Boolean.valueOf(z2));
            }
            boolean z6 = this.T;
            LX2.c(obj);
            z3 = z6;
        }
        i92 = (I92) obj;
        z2 = z3;
        return new C1727Qp1(i92, Boolean.valueOf(z2));
    }
}
