package defpackage;

/* renamed from: qE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6771qE0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public QG1 R;
    public UG1 S;
    public SG1 T;
    public float U;
    public float V;
    public float W;
    public int X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ PW b0;
    public final /* synthetic */ C2258Vs0 c0;
    public final /* synthetic */ int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6771qE0(int i, PW pw, C2258Vs0 c2258Vs0, int i2, CS cs) {
        super(2, cs);
        this.a0 = i;
        this.b0 = pw;
        this.c0 = c2258Vs0;
        this.d0 = i2;
    }

    public static final boolean x(boolean z, C2258Vs0 c2258Vs0, int i, int i2) {
        if (z) {
            if (c2258Vs0.t() <= i && (c2258Vs0.t() != i || ((JF0) c2258Vs0.O).d.b() <= i2)) {
                return false;
            }
        } else if (c2258Vs0.t() >= i && (c2258Vs0.t() != i || ((JF0) c2258Vs0.O).d.b() >= i2)) {
            return false;
        }
        return true;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6771qE0) r((CS) obj2, (ZP1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6771qE0 c6771qE0 = new C6771qE0(this.a0, this.b0, this.c0, this.d0, cs);
        c6771qE0.Z = obj;
        return c6771qE0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x026f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024e  */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.Object, RG1] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, SG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0185 -> B:16:0x018c). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        boolean z;
        int i;
        int i2;
        EnumC7579tT enumC7579tT;
        C2258Vs0 c2258Vs0;
        ZP1 zp1;
        C6620pd i3;
        Float f;
        boolean z2;
        C5734m5 c5734m5;
        C2258Vs0 c2258Vs02;
        int i4;
        float f2;
        int i5;
        float f3;
        ZP1 zp12;
        float f4;
        QG1 qg1;
        UG1 ug1;
        SG1 sg1;
        ZP1 zp13;
        float p;
        float max;
        C6620pd i6;
        ?? obj2;
        C6521pE0 c6521pE0;
        EnumC7579tT enumC7579tT2;
        QG1 qg12;
        UG1 ug12;
        SG1 sg12;
        float f5;
        float f6;
        PW pw = this.b0;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        int i7 = this.Y;
        float f7 = 0.0f;
        int i8 = this.d0;
        C2258Vs0 c2258Vs03 = this.c0;
        int i9 = this.a0;
        boolean z3 = true;
        try {
        } catch (C1246Lz0 e) {
            e = e;
            z = true;
            i = i8;
            i2 = i9;
        }
        if (i7 == 0) {
            LX2.c(obj);
            zp1 = (ZP1) this.Z;
            if (i9 < 0.0f) {
                throw new IllegalArgumentException(("Index should be non-negative (" + i9 + ')').toString());
            }
            float B = pw.B(AbstractC7020rE0.a);
            float B2 = pw.B(AbstractC7020rE0.b);
            float B3 = pw.B(AbstractC7020rE0.c);
            ?? obj3 = new Object();
            obj3.N = true;
            ?? obj4 = new Object();
            obj4.N = AbstractC5333kT2.a(0.0f, 30);
            if (AbstractC7020rE0.a(c2258Vs03, i9)) {
                z = true;
                i = i8;
                i2 = i9;
                enumC7579tT = enumC7579tT3;
                c2258Vs0 = c2258Vs03;
                try {
                    throw new C1246Lz0(AbstractC4078fT0.e(c2258Vs0.p(i2)), (C6620pd) obj4.N);
                } catch (C1246Lz0 e2) {
                    e = e2;
                    i3 = AbstractC5333kT2.i(e.O, 0.0f);
                    float f8 = e.N + i;
                    Object obj5 = new Object();
                    f = new Float(f8);
                    if (((Number) i3.N.b.l(i3.P)).floatValue() != 0.0f) {
                    }
                    c5734m5 = new C5734m5(f8, obj5, zp1, 3);
                    this.Z = zp1;
                    this.R = null;
                    this.S = null;
                    this.T = null;
                    this.Y = 2;
                    if (AbstractC1416Np2.d(i3, f, null, !z2, c5734m5, this, 2) == enumC7579tT) {
                    }
                    ((JF0) c2258Vs0.O).k(i2, i);
                    return C0589Fq2.a;
                }
            }
            try {
                int i10 = i9 > c2258Vs03.t() ? 1 : 0;
                ?? obj6 = new Object();
                obj6.N = 1;
                f2 = B3;
                i5 = i10;
                f3 = B;
                zp12 = zp1;
                f4 = B2;
                qg1 = obj3;
                ug1 = obj4;
                sg1 = obj6;
                if (qg1.N) {
                }
            } catch (C1246Lz0 e3) {
                e = e3;
                z = true;
                i = i8;
                c2258Vs02 = c2258Vs03;
                i4 = i9;
                enumC7579tT = enumC7579tT3;
                c2258Vs0 = c2258Vs02;
                i2 = i4;
                i3 = AbstractC5333kT2.i(e.O, 0.0f);
                float f82 = e.N + i;
                Object obj52 = new Object();
                f = new Float(f82);
                if (((Number) i3.N.b.l(i3.P)).floatValue() != 0.0f) {
                }
                c5734m5 = new C5734m5(f82, obj52, zp1, 3);
                this.Z = zp1;
                this.R = null;
                this.S = null;
                this.T = null;
                this.Y = 2;
                if (AbstractC1416Np2.d(i3, f, null, !z2, c5734m5, this, 2) == enumC7579tT) {
                }
                ((JF0) c2258Vs0.O).k(i2, i);
                return C0589Fq2.a;
            }
            return C0589Fq2.a;
        }
        if (i7 != 1) {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            i = i8;
            c2258Vs0 = c2258Vs03;
            i2 = i9;
            ((JF0) c2258Vs0.O).k(i2, i);
            return C0589Fq2.a;
        }
        i5 = this.X;
        float f9 = this.W;
        float f10 = this.V;
        float f11 = this.U;
        sg1 = this.T;
        UG1 ug13 = this.S;
        QG1 qg13 = this.R;
        ZP1 zp14 = (ZP1) this.Z;
        LX2.c(obj);
        z = true;
        i = i8;
        c2258Vs02 = c2258Vs03;
        i4 = i9;
        enumC7579tT = enumC7579tT3;
        f2 = f9;
        zp12 = zp14;
        f4 = f10;
        qg1 = qg13;
        f3 = f11;
        ug1 = ug13;
        try {
            try {
                sg1.N++;
                if (qg1.N) {
                    try {
                        if (((JF0) c2258Vs03.O).h().m > 0) {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (Math.abs(p) >= f3) {
                                                                        max = i5 != 0 ? f3 : -f3;
                                                                    } else {
                                                                        try {
                                                                            max = Math.max(Math.abs(p), f2);
                                                                            if (i5 == 0) {
                                                                                max = -max;
                                                                            }
                                                                        } catch (C1246Lz0 e4) {
                                                                            e = e4;
                                                                            zp1 = zp12;
                                                                            i = i8;
                                                                            i2 = i9;
                                                                            z = true;
                                                                            enumC7579tT = enumC7579tT3;
                                                                            c2258Vs0 = c2258Vs03;
                                                                            i3 = AbstractC5333kT2.i(e.O, 0.0f);
                                                                            float f822 = e.N + i;
                                                                            Object obj522 = new Object();
                                                                            f = new Float(f822);
                                                                            if (((Number) i3.N.b.l(i3.P)).floatValue() != 0.0f) {
                                                                            }
                                                                            c5734m5 = new C5734m5(f822, obj522, zp1, 3);
                                                                            this.Z = zp1;
                                                                            this.R = null;
                                                                            this.S = null;
                                                                            this.T = null;
                                                                            this.Y = 2;
                                                                            if (AbstractC1416Np2.d(i3, f, null, !z2, c5734m5, this, 2) == enumC7579tT) {
                                                                            }
                                                                            ((JF0) c2258Vs0.O).k(i2, i);
                                                                            return C0589Fq2.a;
                                                                        }
                                                                    }
                                                                    obj2 = new Object();
                                                                    Float f12 = new Float(max);
                                                                    C6620pd c6620pd = (C6620pd) ug1.N;
                                                                    boolean z4 = ((Number) c6620pd.N.b.l(c6620pd.P)).floatValue() != 0.0f;
                                                                    this.R = qg1;
                                                                    this.S = ug1;
                                                                    this.T = sg1;
                                                                    this.U = f3;
                                                                    this.V = f4;
                                                                    this.W = f2;
                                                                    this.X = i5;
                                                                    this.Y = 1;
                                                                    enumC7579tT = enumC7579tT2;
                                                                    if (AbstractC1416Np2.d(i6, f12, null, z4, c6521pE0, this, 2) == enumC7579tT) {
                                                                        return enumC7579tT;
                                                                    }
                                                                    sg1 = sg12;
                                                                    ug1 = ug12;
                                                                    qg1 = qg12;
                                                                    f4 = f6;
                                                                    zp12 = zp13;
                                                                    f3 = f5;
                                                                    sg1.N++;
                                                                    enumC7579tT3 = enumC7579tT;
                                                                    z3 = z;
                                                                    i8 = i;
                                                                    c2258Vs03 = c2258Vs02;
                                                                    i9 = i4;
                                                                    f7 = 0.0f;
                                                                    if (qg1.N) {
                                                                    }
                                                                } catch (C1246Lz0 e5) {
                                                                    e = e5;
                                                                    enumC7579tT = enumC7579tT2;
                                                                    zp1 = zp13;
                                                                    c2258Vs0 = c2258Vs02;
                                                                    i2 = i4;
                                                                    i3 = AbstractC5333kT2.i(e.O, 0.0f);
                                                                    float f8222 = e.N + i;
                                                                    Object obj5222 = new Object();
                                                                    f = new Float(f8222);
                                                                    z2 = ((Number) i3.N.b.l(i3.P)).floatValue() != 0.0f ? z : false;
                                                                    c5734m5 = new C5734m5(f8222, obj5222, zp1, 3);
                                                                    this.Z = zp1;
                                                                    this.R = null;
                                                                    this.S = null;
                                                                    this.T = null;
                                                                    this.Y = 2;
                                                                    if (AbstractC1416Np2.d(i3, f, null, !z2, c5734m5, this, 2) == enumC7579tT) {
                                                                        return enumC7579tT;
                                                                    }
                                                                    ((JF0) c2258Vs0.O).k(i2, i);
                                                                    return C0589Fq2.a;
                                                                }
                                                                zp13 = zp12;
                                                                qg12 = qg1;
                                                                ug12 = ug1;
                                                                sg12 = sg1;
                                                                f5 = f3;
                                                                f6 = f4;
                                                                z = true;
                                                            } catch (C1246Lz0 e6) {
                                                                e = e6;
                                                                enumC7579tT = enumC7579tT3;
                                                                i4 = i9;
                                                                z = true;
                                                                zp13 = zp12;
                                                                zp1 = zp13;
                                                                c2258Vs0 = c2258Vs02;
                                                                i2 = i4;
                                                                i3 = AbstractC5333kT2.i(e.O, 0.0f);
                                                                float f82222 = e.N + i;
                                                                Object obj52222 = new Object();
                                                                f = new Float(f82222);
                                                                if (((Number) i3.N.b.l(i3.P)).floatValue() != 0.0f) {
                                                                }
                                                                c5734m5 = new C5734m5(f82222, obj52222, zp1, 3);
                                                                this.Z = zp1;
                                                                this.R = null;
                                                                this.S = null;
                                                                this.T = null;
                                                                this.Y = 2;
                                                                if (AbstractC1416Np2.d(i3, f, null, !z2, c5734m5, this, 2) == enumC7579tT) {
                                                                }
                                                                ((JF0) c2258Vs0.O).k(i2, i);
                                                                return C0589Fq2.a;
                                                            }
                                                        } catch (C1246Lz0 e7) {
                                                            e = e7;
                                                            enumC7579tT = enumC7579tT3;
                                                            c2258Vs02 = c2258Vs03;
                                                        }
                                                        i = i8;
                                                    } catch (C1246Lz0 e8) {
                                                        e = e8;
                                                        enumC7579tT = enumC7579tT3;
                                                    }
                                                    c2258Vs02 = c2258Vs03;
                                                } catch (C1246Lz0 e9) {
                                                    e = e9;
                                                    zp13 = zp12;
                                                    z = true;
                                                }
                                            } catch (C1246Lz0 e10) {
                                                e = e10;
                                                zp13 = zp12;
                                                enumC7579tT = enumC7579tT2;
                                            }
                                            enumC7579tT2 = enumC7579tT3;
                                        } catch (C1246Lz0 e11) {
                                            e = e11;
                                            i = i8;
                                            c2258Vs02 = c2258Vs03;
                                            i4 = i9;
                                            z = true;
                                            zp13 = zp12;
                                            enumC7579tT = enumC7579tT3;
                                            zp1 = zp13;
                                            c2258Vs0 = c2258Vs02;
                                            i2 = i4;
                                            i3 = AbstractC5333kT2.i(e.O, 0.0f);
                                            float f822222 = e.N + i;
                                            Object obj522222 = new Object();
                                            f = new Float(f822222);
                                            if (((Number) i3.N.b.l(i3.P)).floatValue() != 0.0f) {
                                            }
                                            c5734m5 = new C5734m5(f822222, obj522222, zp1, 3);
                                            this.Z = zp1;
                                            this.R = null;
                                            this.S = null;
                                            this.T = null;
                                            this.Y = 2;
                                            if (AbstractC1416Np2.d(i3, f, null, !z2, c5734m5, this, 2) == enumC7579tT) {
                                            }
                                            ((JF0) c2258Vs0.O).k(i2, i);
                                            return C0589Fq2.a;
                                        }
                                        i6 = AbstractC5333kT2.i((C6620pd) ug1.N, f7);
                                        ug1.N = i6;
                                    } catch (C1246Lz0 e12) {
                                        e = e12;
                                        zp13 = zp12;
                                        enumC7579tT = enumC7579tT3;
                                    }
                                    i4 = i9;
                                } catch (C1246Lz0 e13) {
                                    e = e13;
                                    zp13 = zp12;
                                    enumC7579tT = enumC7579tT2;
                                    z = true;
                                    zp1 = zp13;
                                    c2258Vs0 = c2258Vs02;
                                    i2 = i4;
                                    i3 = AbstractC5333kT2.i(e.O, 0.0f);
                                    float f8222222 = e.N + i;
                                    Object obj5222222 = new Object();
                                    f = new Float(f8222222);
                                    if (((Number) i3.N.b.l(i3.P)).floatValue() != 0.0f) {
                                    }
                                    c5734m5 = new C5734m5(f8222222, obj5222222, zp1, 3);
                                    this.Z = zp1;
                                    this.R = null;
                                    this.S = null;
                                    this.T = null;
                                    this.Y = 2;
                                    if (AbstractC1416Np2.d(i3, f, null, !z2, c5734m5, this, 2) == enumC7579tT) {
                                    }
                                    ((JF0) c2258Vs0.O).k(i2, i);
                                    return C0589Fq2.a;
                                }
                                c6521pE0 = new C6521pE0(this.c0, this.a0, max, obj2, zp12, qg1, i5 != 0, f4, sg1, this.d0, ug1);
                                this.Z = zp12;
                            } catch (C1246Lz0 e14) {
                                e = e14;
                                i = i8;
                                c2258Vs02 = c2258Vs03;
                                i4 = i9;
                                z = true;
                            }
                            p = c2258Vs03.p(i9) + i8;
                        }
                    } catch (C1246Lz0 e15) {
                        e = e15;
                        z = z3;
                        i = i8;
                        c2258Vs02 = c2258Vs03;
                        i4 = i9;
                    }
                }
            } catch (C1246Lz0 e16) {
                e = e16;
                z = z3;
                i = i8;
                c2258Vs02 = c2258Vs03;
                i4 = i9;
            }
            enumC7579tT3 = enumC7579tT;
            z3 = z;
            i8 = i;
            c2258Vs03 = c2258Vs02;
            i9 = i4;
            f7 = 0.0f;
        } catch (C1246Lz0 e17) {
            e = e17;
            zp1 = zp12;
            c2258Vs0 = c2258Vs02;
            i2 = i4;
            i3 = AbstractC5333kT2.i(e.O, 0.0f);
            float f82222222 = e.N + i;
            Object obj52222222 = new Object();
            f = new Float(f82222222);
            if (((Number) i3.N.b.l(i3.P)).floatValue() != 0.0f) {
            }
            c5734m5 = new C5734m5(f82222222, obj52222222, zp1, 3);
            this.Z = zp1;
            this.R = null;
            this.S = null;
            this.T = null;
            this.Y = 2;
            if (AbstractC1416Np2.d(i3, f, null, !z2, c5734m5, this, 2) == enumC7579tT) {
            }
            ((JF0) c2258Vs0.O).k(i2, i);
            return C0589Fq2.a;
        }
        return C0589Fq2.a;
    }
}
