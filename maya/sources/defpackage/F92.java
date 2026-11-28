package defpackage;

/* loaded from: classes2.dex */
public final class F92 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public int R;
    public /* synthetic */ InterfaceC1151Lb0 S;
    public /* synthetic */ int T;
    public final /* synthetic */ H92 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F92(H92 h92, CS cs) {
        super(3, cs);
        this.U = h92;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj2).intValue();
        F92 f92 = new F92(this.U, (CS) obj3);
        f92.S = (InterfaceC1151Lb0) obj;
        f92.T = intValue;
        return f92.u(C0589Fq2.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1151Lb0 interfaceC1151Lb0;
        long j;
        BY1 by1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        H92 h92 = this.U;
        if (i == 0) {
            LX2.c(obj);
            interfaceC1151Lb0 = this.S;
            if (this.T > 0) {
                BY1 by12 = BY1.N;
                this.R = 1;
                if (interfaceC1151Lb0.n(by12, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
            long j2 = h92.N;
            this.S = interfaceC1151Lb0;
            this.R = 2;
            if (AbstractC4040fJ2.d(j2, this) == enumC7579tT) {
                return enumC7579tT;
            }
            if (h92.O > 0) {
            }
            by1 = BY1.P;
            this.S = null;
            this.R = 5;
            if (interfaceC1151Lb0.n(by1, this) == enumC7579tT) {
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            if (i == 2) {
                interfaceC1151Lb0 = this.S;
                LX2.c(obj);
                if (h92.O > 0) {
                    BY1 by13 = BY1.O;
                    this.S = interfaceC1151Lb0;
                    this.R = 3;
                    if (interfaceC1151Lb0.n(by13, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    j = h92.O;
                    this.S = interfaceC1151Lb0;
                    this.R = 4;
                    if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                    }
                }
                by1 = BY1.P;
                this.S = null;
                this.R = 5;
                if (interfaceC1151Lb0.n(by1, this) == enumC7579tT) {
                }
                return C0589Fq2.a;
            }
            if (i == 3) {
                interfaceC1151Lb0 = this.S;
                LX2.c(obj);
                j = h92.O;
                this.S = interfaceC1151Lb0;
                this.R = 4;
                if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                by1 = BY1.P;
                this.S = null;
                this.R = 5;
                if (interfaceC1151Lb0.n(by1, this) == enumC7579tT) {
                }
                return C0589Fq2.a;
            }
            if (i == 4) {
                interfaceC1151Lb0 = this.S;
                LX2.c(obj);
                by1 = BY1.P;
                this.S = null;
                this.R = 5;
                if (interfaceC1151Lb0.n(by1, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
            if (i != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        LX2.c(obj);
        return C0589Fq2.a;
    }
}
