package defpackage;

/* loaded from: classes.dex */
public final class QB1 implements PW {
    public final /* synthetic */ PW N;
    public boolean O;
    public boolean P;
    public final C4625he1 Q = new C4625he1(false);

    public QB1(PW pw) {
        this.N = pw;
    }

    @Override // defpackage.PW
    public final float B(float f) {
        return this.N.B(f);
    }

    @Override // defpackage.PW
    public final float B0(float f) {
        return this.N.B0(f);
    }

    @Override // defpackage.PW
    public final int J(long j) {
        return this.N.J(j);
    }

    @Override // defpackage.PW
    public final float L(long j) {
        return this.N.L(j);
    }

    @Override // defpackage.PW
    public final int T(float f) {
        return this.N.T(f);
    }

    @Override // defpackage.PW
    public final float a() {
        return this.N.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(CS cs) {
        OB1 ob1;
        int i;
        QB1 qb1;
        if (cs instanceof OB1) {
            ob1 = (OB1) cs;
            int i2 = ob1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ob1.T = i2 - Integer.MIN_VALUE;
                Object obj = ob1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ob1.T;
                if (i != 0) {
                    LX2.c(obj);
                    ob1.Q = this;
                    ob1.T = 1;
                    if (this.Q.d(ob1, null) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    qb1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qb1 = ob1.Q;
                    LX2.c(obj);
                }
                qb1.O = false;
                qb1.P = false;
                return C0589Fq2.a;
            }
        }
        ob1 = new OB1(this, cs);
        Object obj2 = ob1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ob1.T;
        if (i != 0) {
        }
        qb1.O = false;
        qb1.P = false;
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(CS cs) {
        PB1 pb1;
        int i;
        QB1 qb1;
        if (cs instanceof PB1) {
            pb1 = (PB1) cs;
            int i2 = pb1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pb1.T = i2 - Integer.MIN_VALUE;
                Object obj = pb1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = pb1.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (this.O || this.P) {
                        qb1 = this;
                        return Boolean.valueOf(qb1.O);
                    }
                    pb1.Q = this;
                    pb1.T = 1;
                    if (this.Q.d(pb1, null) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    qb1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qb1 = pb1.Q;
                    LX2.c(obj);
                }
                qb1.Q.f(null);
                return Boolean.valueOf(qb1.O);
            }
        }
        pb1 = new PB1(this, cs);
        Object obj2 = pb1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = pb1.T;
        if (i != 0) {
        }
        qb1.Q.f(null);
        return Boolean.valueOf(qb1.O);
    }

    @Override // defpackage.PW
    public final long f0(long j) {
        return this.N.f0(j);
    }

    @Override // defpackage.PW
    public final float k0(long j) {
        return this.N.k0(j);
    }

    @Override // defpackage.PW
    public final float n() {
        return this.N.n();
    }

    @Override // defpackage.PW
    public final long r0(float f) {
        return this.N.r0(f);
    }

    @Override // defpackage.PW
    public final long x(float f) {
        return this.N.x(f);
    }

    @Override // defpackage.PW
    public final long y(long j) {
        return this.N.y(j);
    }

    @Override // defpackage.PW
    public final float y0(int i) {
        return this.N.y0(i);
    }
}
