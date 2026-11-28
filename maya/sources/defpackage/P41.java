package defpackage;

/* loaded from: classes.dex */
public final class P41 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ U41 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C8741y7 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P41(U41 u41, boolean z, String str, C8741y7 c8741y7, CS cs) {
        super(2, cs);
        this.S = u41;
        this.T = z;
        this.U = str;
        this.V = c8741y7;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((P41) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new P41(this.S, this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0047 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        boolean z;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            O41 o41 = new O41(this.S, null);
            this.R = 1;
            if (AbstractC6067nP2.e(20000L, o41, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                z = this.S.v;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (z) {
                    return c0589Fq2;
                }
                String j = this.T ? AbstractC5894mj.j(this.U, " (yahin beech me ruk gayi)") : this.U;
                long currentTimeMillis = System.currentTimeMillis();
                if (this.S.o.a || this.S.o.a(currentTimeMillis)) {
                    this.V.j("[PC wali Maya]: " + j);
                    return c0589Fq2;
                }
                if (this.S.p0.incrementAndGet() == 40) {
                    U41.s(this.S);
                }
                C8741y7 c8741y7 = this.V;
                if (!c8741y7.t0 && !AbstractC2396Xa2.p(j)) {
                    c8741y7.r.l("DUET line chars=" + j.length() + " by=peer via=line");
                    C8741y7.N0(c8741y7, "[PC wali Maya]: ".concat(j), true, null, true, null, true, false, null, 212);
                }
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        this.R = 2;
        if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
            return enumC7579tT;
        }
        z = this.S.v;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (z) {
        }
    }
}
