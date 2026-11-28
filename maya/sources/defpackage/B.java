package defpackage;

/* loaded from: classes.dex */
public final class B extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public boolean R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ QB1 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ C7121rd1 W;
    public final /* synthetic */ H X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(QB1 qb1, long j, C7121rd1 c7121rd1, H h, CS cs) {
        super(2, cs);
        this.U = qb1;
        this.V = j;
        this.W = c7121rd1;
        this.X = h;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((B) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        B b = new B(this.U, this.V, this.W, this.X, cs);
        b.T = obj;
        return b;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008b  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1974Sz0 d;
        Object c;
        boolean z;
        TB1 tb1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        H h = this.X;
        C7121rd1 c7121rd1 = this.W;
        if (i == 0) {
            LX2.c(obj);
            d = KX2.d((InterfaceC7329sT) this.T, null, 0, new A(this.X, this.V, this.W, null), 3);
            this.T = d;
            this.S = 1;
            c = this.U.c(this);
            if (c == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        h.m0 = null;
                        return C0589Fq2.a;
                    }
                    tb1 = (TB1) this.T;
                    LX2.c(obj);
                    this.T = null;
                    this.S = 4;
                    if (c7121rd1.a(tb1, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    h.m0 = null;
                    return C0589Fq2.a;
                }
                z = this.R;
                LX2.c(obj);
                if (z) {
                    SB1 sb1 = new SB1(this.V);
                    TB1 tb12 = new TB1(sb1);
                    this.T = tb12;
                    this.S = 3;
                    if (c7121rd1.a(sb1, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    tb1 = tb12;
                    this.T = null;
                    this.S = 4;
                    if (c7121rd1.a(tb1, this) == enumC7579tT) {
                    }
                }
                h.m0 = null;
                return C0589Fq2.a;
            }
            d = (InterfaceC1974Sz0) this.T;
            LX2.c(obj);
            c = obj;
        }
        boolean booleanValue = ((Boolean) c).booleanValue();
        if (d.c()) {
            this.T = null;
            this.R = booleanValue;
            this.S = 2;
            if (AbstractC3599dY2.c(d, this) == enumC7579tT) {
                return enumC7579tT;
            }
            z = booleanValue;
            if (z) {
            }
            h.m0 = null;
            return C0589Fq2.a;
        }
        SB1 sb12 = h.m0;
        if (sb12 != null) {
            InterfaceC1139Ky0 tb13 = booleanValue ? new TB1(sb12) : new RB1(sb12);
            this.T = null;
            this.S = 5;
            if (c7121rd1.a(tb13, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        h.m0 = null;
        return C0589Fq2.a;
    }
}
