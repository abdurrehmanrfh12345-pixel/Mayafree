package defpackage;

/* loaded from: classes.dex */
public final class LM0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C1569Pc U;
    public final /* synthetic */ C2918aq1 V;
    public final /* synthetic */ C2663Zp1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LM0(long j, int i, C1569Pc c1569Pc, C2918aq1 c2918aq1, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.S = j;
        this.T = i;
        this.U = c1569Pc;
        this.V = c2918aq1;
        this.W = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LM0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new LM0(this.S, this.T, this.U, this.V, this.W, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x007d  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C2663Zp1 c2663Zp1 = this.W;
        int i2 = this.T;
        long j = this.S;
        if (i == 0) {
            LX2.c(obj);
            C0021Ae2 c0021Ae2 = NM0.a;
            C2918aq1 c2918aq1 = this.V;
            if (j == c2918aq1.h()) {
                c2663Zp1.i(i2);
                return c0589Fq2;
            }
            c2918aq1.i(j);
            C7882ug0.b(C7882ug0.a, EnumC3097bY1.T, 0.0f, 6);
            Float f = new Float(0.0f);
            this.R = 1;
            if (this.U.e(this, f) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                C0021Ae2 c0021Ae22 = NM0.a;
                c2663Zp1.i(i2);
                if (i2 == 6) {
                    C7882ug0.b(C7882ug0.a, EnumC3097bY1.U, 0.0f, 6);
                }
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        KM0 km0 = new KM0(System.currentTimeMillis(), AbstractC9086zU2.b(j), this.U, this.W, null);
        this.R = 2;
        if (AbstractC5815mP0.c(km0, this) == enumC7579tT) {
            return enumC7579tT;
        }
        C0021Ae2 c0021Ae222 = NM0.a;
        c2663Zp1.i(i2);
        if (i2 == 6) {
        }
        return c0589Fq2;
    }
}
