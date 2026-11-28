package defpackage;

/* loaded from: classes.dex */
public final class LG extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ QB1 T;
    public /* synthetic */ long U;
    public final /* synthetic */ H V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LG(H h, CS cs, int i) {
        super(3, cs);
        this.R = i;
        this.V = h;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        QB1 qb1 = (QB1) obj;
        C7891ui1 c7891ui1 = (C7891ui1) obj2;
        switch (this.R) {
            case 0:
                long j = c7891ui1.a;
                LG lg = new LG((MG) this.V, (CS) obj3, 0);
                lg.T = qb1;
                lg.U = j;
                return lg.u(C0589Fq2.a);
            default:
                long j2 = c7891ui1.a;
                LG lg2 = new LG((AL) this.V, (CS) obj3, 1);
                lg2.T = qb1;
                lg2.U = j2;
                return lg2.u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.R) {
            case 0:
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i = this.S;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i == 0) {
                    LX2.c(obj);
                    QB1 qb1 = this.T;
                    long j = this.U;
                    MG mg = (MG) this.V;
                    if (mg.g0) {
                        this.S = 1;
                        C7121rd1 c7121rd1 = mg.c0;
                        if (c7121rd1 == null || (obj2 = AbstractC5815mP0.c(new B(qb1, j, c7121rd1, mg, null), this)) != enumC7579tT) {
                            obj2 = c0589Fq2;
                        }
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return c0589Fq2;
            default:
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                int i2 = this.S;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                if (i2 == 0) {
                    LX2.c(obj);
                    QB1 qb12 = this.T;
                    long j2 = this.U;
                    AL al = (AL) this.V;
                    if (al.g0) {
                        this.S = 1;
                        C7121rd1 c7121rd12 = al.c0;
                        if (c7121rd12 == null || (obj3 = AbstractC5815mP0.c(new B(qb12, j2, c7121rd12, al, null), this)) != enumC7579tT2) {
                            obj3 = c0589Fq22;
                        }
                        if (obj3 == enumC7579tT2) {
                            return enumC7579tT2;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return c0589Fq22;
        }
    }
}
