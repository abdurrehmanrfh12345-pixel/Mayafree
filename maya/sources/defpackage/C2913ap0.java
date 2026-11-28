package defpackage;

/* renamed from: ap0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2913ap0 extends AbstractC0112Bb1 implements RA1 {
    public C7121rd1 a0;
    public C2138Uo0 b0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r5v3, types: [Ky0, Uo0, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object Q0(C2913ap0 c2913ap0, CS cs) {
        C2346Wo0 c2346Wo0;
        int i;
        C2138Uo0 c2138Uo0;
        c2913ap0.getClass();
        if (cs instanceof C2346Wo0) {
            c2346Wo0 = (C2346Wo0) cs;
            int i2 = c2346Wo0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2346Wo0.U = i2 - Integer.MIN_VALUE;
                Object obj = c2346Wo0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2346Wo0.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (c2913ap0.b0 == null) {
                        ?? obj2 = new Object();
                        C7121rd1 c7121rd1 = c2913ap0.a0;
                        c2346Wo0.Q = c2913ap0;
                        c2346Wo0.R = obj2;
                        c2346Wo0.U = 1;
                        Object a = c7121rd1.a(obj2, c2346Wo0);
                        c2138Uo0 = obj2;
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    return C0589Fq2.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C2138Uo0 c2138Uo02 = c2346Wo0.R;
                C2913ap0 c2913ap02 = c2346Wo0.Q;
                LX2.c(obj);
                c2138Uo0 = c2138Uo02;
                c2913ap0 = c2913ap02;
                c2913ap0.b0 = c2138Uo0;
                return C0589Fq2.a;
            }
        }
        c2346Wo0 = new C2346Wo0(c2913ap0, cs);
        Object obj3 = c2346Wo0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2346Wo0.U;
        if (i != 0) {
        }
        c2913ap0.b0 = c2138Uo0;
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object R0(C2913ap0 c2913ap0, CS cs) {
        C2450Xo0 c2450Xo0;
        int i;
        c2913ap0.getClass();
        if (cs instanceof C2450Xo0) {
            c2450Xo0 = (C2450Xo0) cs;
            int i2 = c2450Xo0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2450Xo0.T = i2 - Integer.MIN_VALUE;
                Object obj = c2450Xo0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2450Xo0.T;
                if (i != 0) {
                    LX2.c(obj);
                    C2138Uo0 c2138Uo0 = c2913ap0.b0;
                    if (c2138Uo0 != null) {
                        C2242Vo0 c2242Vo0 = new C2242Vo0(c2138Uo0);
                        C7121rd1 c7121rd1 = c2913ap0.a0;
                        c2450Xo0.Q = c2913ap0;
                        c2450Xo0.T = 1;
                        if (c7121rd1.a(c2242Vo0, c2450Xo0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    return C0589Fq2.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2913ap0 = c2450Xo0.Q;
                LX2.c(obj);
                c2913ap0.b0 = null;
                return C0589Fq2.a;
            }
        }
        c2450Xo0 = new C2450Xo0(c2913ap0, cs);
        Object obj2 = c2450Xo0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2450Xo0.T;
        if (i != 0) {
        }
        c2913ap0.b0 = null;
        return C0589Fq2.a;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        S0();
    }

    @Override // defpackage.RA1
    public final void K(HA1 ha1, IA1 ia1, long j) {
        if (ia1 == IA1.O) {
            int i = ha1.d;
            if (AbstractC3579dT2.c(i, 4)) {
                KX2.d(E0(), null, 0, new C2554Yo0(this, null), 3);
            } else if (AbstractC3579dT2.c(i, 5)) {
                KX2.d(E0(), null, 0, new C2658Zo0(this, null), 3);
            }
        }
    }

    public final void S0() {
        C2138Uo0 c2138Uo0 = this.b0;
        if (c2138Uo0 != null) {
            this.a0.b(new C2242Vo0(c2138Uo0));
            this.b0 = null;
        }
    }

    @Override // defpackage.RA1
    public final void m0() {
        S0();
    }
}
