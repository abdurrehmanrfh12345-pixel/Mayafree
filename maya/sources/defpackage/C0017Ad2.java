package defpackage;

/* renamed from: Ad2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0017Ad2 implements PW, CS {
    public final CS N;
    public final /* synthetic */ C0329Dd2 O;
    public InterfaceC1761Qy P;
    public IA1 Q = IA1.O;
    public final /* synthetic */ C0329Dd2 R;

    public C0017Ad2(C0329Dd2 c0329Dd2, C1865Ry c1865Ry) {
        this.R = c0329Dd2;
        this.N = c1865Ry;
        this.O = c0329Dd2;
    }

    @Override // defpackage.PW
    public final float B(float f) {
        return this.O.a() * f;
    }

    @Override // defpackage.PW
    public final float B0(float f) {
        return f / this.O.a();
    }

    @Override // defpackage.PW
    public final int J(long j) {
        return this.O.J(j);
    }

    @Override // defpackage.PW
    public final float L(long j) {
        return this.O.L(j);
    }

    @Override // defpackage.PW
    public final int T(float f) {
        return this.O.T(f);
    }

    @Override // defpackage.PW
    public final float a() {
        return this.O.a();
    }

    public final Object b(IA1 ia1, CS cs) {
        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(cs));
        c1865Ry.w();
        this.Q = ia1;
        this.P = c1865Ry;
        return c1865Ry.u();
    }

    public final long e() {
        C0329Dd2 c0329Dd2 = this.R;
        c0329Dd2.getClass();
        long f0 = c0329Dd2.f0(AbstractC4793iJ2.g(c0329Dd2).g0.g());
        long j = c0329Dd2.j0;
        return KZ2.a(Math.max(0.0f, C5716m02.d(f0) - ((int) (j >> 32))) / 2.0f, Math.max(0.0f, C5716m02.b(f0) - ((int) (j & 4294967295L))) / 2.0f);
    }

    @Override // defpackage.PW
    public final long f0(long j) {
        return this.O.f0(j);
    }

    public final InterfaceC5194jv2 g() {
        C0329Dd2 c0329Dd2 = this.R;
        c0329Dd2.getClass();
        return AbstractC4793iJ2.g(c0329Dd2).g0;
    }

    @Override // defpackage.CS
    public final InterfaceC5580lT h() {
        return F30.N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [Sz0] */
    /* JADX WARN: Type inference failed for: r7v4, types: [Sz0] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(long j, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C8622xd2 c8622xd2;
        int i;
        InterfaceC1761Qy interfaceC1761Qy;
        try {
            if (cs instanceof C8622xd2) {
                c8622xd2 = (C8622xd2) cs;
                int i2 = c8622xd2.T;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c8622xd2.T = i2 - Integer.MIN_VALUE;
                    Object obj = c8622xd2.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c8622xd2.T;
                    if (i != 0) {
                        LX2.c(obj);
                        if (j <= 0 && (interfaceC1761Qy = this.P) != null) {
                            interfaceC1761Qy.k(new RK1(new JA1(j)));
                        }
                        F82 d = KX2.d(this.R.E0(), null, 0, new C8872yd2(j, null, this), 3);
                        c8622xd2.Q = d;
                        c8622xd2.T = 1;
                        obj = interfaceC0959Jf0.j(this, c8622xd2);
                        j = d;
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        F82 f82 = c8622xd2.Q;
                        LX2.c(obj);
                        j = f82;
                    }
                    return obj;
                }
            }
            if (i != 0) {
            }
            return obj;
        } finally {
            j.g(C1241Ly.N);
        }
        c8622xd2 = new C8622xd2(this, cs);
        Object obj2 = c8622xd2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8622xd2.T;
    }

    @Override // defpackage.CS
    public final void k(Object obj) {
        C0329Dd2 c0329Dd2 = this.R;
        synchronized (c0329Dd2.g0) {
            c0329Dd2.g0.n(this);
        }
        this.N.k(obj);
    }

    @Override // defpackage.PW
    public final float k0(long j) {
        return this.O.k0(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(long j, C0545Ff2 c0545Ff2, CS cs) {
        C9122zd2 c9122zd2;
        int i;
        try {
            if (cs instanceof C9122zd2) {
                c9122zd2 = (C9122zd2) cs;
                int i2 = c9122zd2.S;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c9122zd2.S = i2 - Integer.MIN_VALUE;
                    Object obj = c9122zd2.Q;
                    Object obj2 = EnumC7579tT.N;
                    i = c9122zd2.S;
                    if (i != 0) {
                        LX2.c(obj);
                        c9122zd2.S = 1;
                        obj = i(j, c0545Ff2, c9122zd2);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                    }
                    return obj;
                }
            }
            if (i != 0) {
            }
            return obj;
        } catch (JA1 unused) {
            return null;
        }
        c9122zd2 = new C9122zd2(this, cs);
        Object obj3 = c9122zd2.Q;
        Object obj22 = EnumC7579tT.N;
        i = c9122zd2.S;
    }

    @Override // defpackage.PW
    public final float n() {
        return this.O.n();
    }

    @Override // defpackage.PW
    public final long r0(float f) {
        return this.O.r0(f);
    }

    @Override // defpackage.PW
    public final long x(float f) {
        return this.O.x(f);
    }

    @Override // defpackage.PW
    public final long y(long j) {
        return this.O.y(j);
    }

    @Override // defpackage.PW
    public final float y0(int i) {
        return this.O.y0(i);
    }
}
