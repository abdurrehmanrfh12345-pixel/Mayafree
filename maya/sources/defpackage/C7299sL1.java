package defpackage;

/* renamed from: sL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7299sL1 {
    public C7891ui1 a;
    public final float b;
    public final boolean c;
    public Float d;
    public C7891ui1 e;
    public final C1569Pc f = AbstractC6209nz0.a(0.0f);
    public final C1569Pc g = AbstractC6209nz0.a(0.0f);
    public final C1569Pc h = AbstractC6209nz0.a(0.0f);
    public final NL i = new NL(null);
    public final C3419cq1 j;
    public final C3419cq1 k;

    public C7299sL1(C7891ui1 c7891ui1, float f, boolean z) {
        this.a = c7891ui1;
        this.b = f;
        this.c = z;
        Boolean bool = Boolean.FALSE;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.j = AbstractC6217o03.g(bool, c7562tO2);
        this.k = AbstractC6217o03.g(bool, c7562tO2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(CS cs) {
        C5550lL1 c5550lL1;
        EnumC7579tT enumC7579tT;
        int i;
        C0589Fq2 c0589Fq2;
        C7299sL1 c7299sL1;
        Object c;
        if (cs instanceof C5550lL1) {
            c5550lL1 = (C5550lL1) cs;
            int i2 = c5550lL1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5550lL1.T = i2 - Integer.MIN_VALUE;
                Object obj = c5550lL1.R;
                enumC7579tT = EnumC7579tT.N;
                i = c5550lL1.T;
                c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    c5550lL1.Q = this;
                    c5550lL1.T = 1;
                    Object c2 = AbstractC5815mP0.c(new C6550pL1(this, null), c5550lL1);
                    if (c2 != enumC7579tT) {
                        c2 = c0589Fq2;
                    }
                    if (c2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7299sL1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c7299sL1 = c5550lL1.Q;
                        LX2.c(obj);
                        c5550lL1.Q = null;
                        c5550lL1.T = 3;
                        c7299sL1.getClass();
                        c = AbstractC5815mP0.c(new C7049rL1(c7299sL1, null), c5550lL1);
                        if (c != enumC7579tT) {
                            c = c0589Fq2;
                        }
                        return c == enumC7579tT ? enumC7579tT : c0589Fq2;
                    }
                    c7299sL1 = c5550lL1.Q;
                    LX2.c(obj);
                }
                c7299sL1.j.setValue(Boolean.TRUE);
                c5550lL1.Q = c7299sL1;
                c5550lL1.T = 2;
                if (c7299sL1.i.x(c5550lL1) == enumC7579tT) {
                    return enumC7579tT;
                }
                c5550lL1.Q = null;
                c5550lL1.T = 3;
                c7299sL1.getClass();
                c = AbstractC5815mP0.c(new C7049rL1(c7299sL1, null), c5550lL1);
                if (c != enumC7579tT) {
                }
                if (c == enumC7579tT) {
                }
            }
        }
        c5550lL1 = new C5550lL1(this, cs);
        Object obj2 = c5550lL1.R;
        enumC7579tT = EnumC7579tT.N;
        i = c5550lL1.T;
        c0589Fq2 = C0589Fq2.a;
        if (i != 0) {
        }
        c7299sL1.j.setValue(Boolean.TRUE);
        c5550lL1.Q = c7299sL1;
        c5550lL1.T = 2;
        if (c7299sL1.i.x(c5550lL1) == enumC7579tT) {
        }
        c5550lL1.Q = null;
        c5550lL1.T = 3;
        c7299sL1.getClass();
        c = AbstractC5815mP0.c(new C7049rL1(c7299sL1, null), c5550lL1);
        if (c != enumC7579tT) {
        }
        if (c == enumC7579tT) {
        }
    }
}
