package defpackage;

/* loaded from: classes.dex */
public abstract class G00 extends AbstractC9091zW implements RA1, ZO {
    public EnumC2135Un1 c0;
    public InterfaceC0543Ff0 d0;
    public boolean e0;
    public C7121rd1 f0;
    public InterfaceC5262kC g0;
    public I00 h0;
    public boolean i0;
    public C0329Dd2 j0;

    public G00(InterfaceC0543Ff0 interfaceC0543Ff0, boolean z, C7121rd1 c7121rd1, EnumC2135Un1 enumC2135Un1) {
        this.c0 = enumC2135Un1;
        this.d0 = interfaceC0543Ff0;
        this.e0 = z;
        this.f0 = c7121rd1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object T0(G00 g00, CS cs) {
        B00 b00;
        int i;
        g00.getClass();
        if (cs instanceof B00) {
            b00 = (B00) cs;
            int i2 = b00.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b00.T = i2 - Integer.MIN_VALUE;
                Object obj = b00.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = b00.T;
                if (i != 0) {
                    LX2.c(obj);
                    I00 i00 = g00.h0;
                    if (i00 != null) {
                        C7121rd1 c7121rd1 = g00.f0;
                        if (c7121rd1 != null) {
                            H00 h00 = new H00(i00);
                            b00.Q = g00;
                            b00.T = 1;
                            if (c7121rd1.a(h00, b00) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                    }
                    g00.Z0(0L);
                    return C0589Fq2.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g00 = b00.Q;
                LX2.c(obj);
                g00.h0 = null;
                g00.Z0(0L);
                return C0589Fq2.a;
            }
        }
        b00 = new B00(g00, cs);
        Object obj2 = b00.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = b00.T;
        if (i != 0) {
        }
        g00.h0 = null;
        g00.Z0(0L);
        return C0589Fq2.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r8v4, types: [Ky0, I00, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object U0(G00 g00, C5213k00 c5213k00, CS cs) {
        C00 c00;
        int i;
        C7121rd1 c7121rd1;
        C7121rd1 c7121rd12;
        G00 g002;
        I00 i00;
        I00 i002;
        g00.getClass();
        if (cs instanceof C00) {
            c00 = (C00) cs;
            int i2 = c00.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00.V = i2 - Integer.MIN_VALUE;
                Object obj = c00.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c00.V;
                if (i != 0) {
                    LX2.c(obj);
                    I00 i003 = g00.h0;
                    if (i003 != null && (c7121rd1 = g00.f0) != null) {
                        H00 h00 = new H00(i003);
                        c00.Q = g00;
                        c00.R = c5213k00;
                        c00.V = 1;
                        if (c7121rd1.a(h00, c00) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i00 = c00.S;
                        c5213k00 = c00.R;
                        g002 = c00.Q;
                        LX2.c(obj);
                        i002 = i00;
                        g00 = g002;
                        g00.h0 = i002;
                        g00.Y0(c5213k00.a);
                        return C0589Fq2.a;
                    }
                    c5213k00 = c00.R;
                    g00 = c00.Q;
                    LX2.c(obj);
                }
                ?? obj2 = new Object();
                c7121rd12 = g00.f0;
                i002 = obj2;
                if (c7121rd12 != 0) {
                    c00.Q = g00;
                    c00.R = c5213k00;
                    c00.S = obj2;
                    c00.V = 2;
                    if (c7121rd12.a(obj2, c00) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    g002 = g00;
                    i00 = obj2;
                    i002 = i00;
                    g00 = g002;
                }
                g00.h0 = i002;
                g00.Y0(c5213k00.a);
                return C0589Fq2.a;
            }
        }
        c00 = new C00(g00, cs);
        Object obj3 = c00.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c00.V;
        if (i != 0) {
        }
        ?? obj22 = new Object();
        c7121rd12 = g00.f0;
        i002 = obj22;
        if (c7121rd12 != 0) {
        }
        g00.h0 = i002;
        g00.Y0(c5213k00.a);
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object V0(G00 g00, C5464l00 c5464l00, CS cs) {
        D00 d00;
        int i;
        g00.getClass();
        if (cs instanceof D00) {
            d00 = (D00) cs;
            int i2 = d00.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d00.U = i2 - Integer.MIN_VALUE;
                Object obj = d00.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = d00.U;
                if (i != 0) {
                    LX2.c(obj);
                    I00 i00 = g00.h0;
                    if (i00 != null) {
                        C7121rd1 c7121rd1 = g00.f0;
                        if (c7121rd1 != null) {
                            J00 j00 = new J00(i00);
                            d00.Q = g00;
                            d00.R = c5464l00;
                            d00.U = 1;
                            if (c7121rd1.a(j00, d00) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                    }
                    g00.Z0(c5464l00.a);
                    return C0589Fq2.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5464l00 = d00.R;
                g00 = d00.Q;
                LX2.c(obj);
                g00.h0 = null;
                g00.Z0(c5464l00.a);
                return C0589Fq2.a;
            }
        }
        d00 = new D00(g00, cs);
        Object obj2 = d00.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = d00.U;
        if (i != 0) {
        }
        g00.h0 = null;
        g00.Z0(c5464l00.a);
        return C0589Fq2.a;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        this.i0 = false;
        W0();
    }

    @Override // defpackage.RA1
    public void K(HA1 ha1, IA1 ia1, long j) {
        if (this.e0 && this.j0 == null) {
            A00 a00 = new A00(this, null);
            HA1 ha12 = AbstractC8372wd2.a;
            C0329Dd2 c0329Dd2 = new C0329Dd2(null, null, null, a00);
            Q0(c0329Dd2);
            this.j0 = c0329Dd2;
        }
        C0329Dd2 c0329Dd22 = this.j0;
        if (c0329Dd22 != null) {
            c0329Dd22.K(ha1, ia1, j);
        }
    }

    public final void W0() {
        I00 i00 = this.h0;
        if (i00 != null) {
            C7121rd1 c7121rd1 = this.f0;
            if (c7121rd1 != null) {
                c7121rd1.b(new H00(i00));
            }
            this.h0 = null;
        }
    }

    public abstract Object X0(E00 e00, CS cs);

    public abstract void Y0(long j);

    public abstract void Z0(long j);

    public abstract boolean a1();

    public final void b1(InterfaceC0543Ff0 interfaceC0543Ff0, boolean z, C7121rd1 c7121rd1, EnumC2135Un1 enumC2135Un1, boolean z2) {
        C0329Dd2 c0329Dd2;
        this.d0 = interfaceC0543Ff0;
        boolean z3 = true;
        if (this.e0 != z) {
            this.e0 = z;
            if (!z) {
                W0();
                C0329Dd2 c0329Dd22 = this.j0;
                if (c0329Dd22 != null) {
                    R0(c0329Dd22);
                }
                this.j0 = null;
            }
            z2 = true;
        }
        if (!TX2.b(this.f0, c7121rd1)) {
            W0();
            this.f0 = c7121rd1;
        }
        if (this.c0 != enumC2135Un1) {
            this.c0 = enumC2135Un1;
        } else {
            z3 = z2;
        }
        if (!z3 || (c0329Dd2 = this.j0) == null) {
            return;
        }
        c0329Dd2.S0();
    }

    @Override // defpackage.RA1
    public final void m0() {
        C0329Dd2 c0329Dd2 = this.j0;
        if (c0329Dd2 != null) {
            c0329Dd2.m0();
        }
    }
}
