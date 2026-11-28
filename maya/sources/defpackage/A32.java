package defpackage;

/* loaded from: classes.dex */
public final class A32 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public Object S;
    public int T;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((A32) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AbstractC8122vd2(2, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0165, code lost:
    
        if (r1 == null) goto L84;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0108 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0157 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ff A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0165  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0155 -> B:10:0x0158). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C5057jN1 c5057jN1;
        C8482x42 c8482x42;
        C5057jN1 c5057jN12;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC3872ee1 interfaceC3872ee12;
        Object obj2;
        AbstractC8478x32 abstractC8478x32;
        InterfaceC3872ee1 interfaceC3872ee13;
        C5057jN1 c5057jN13;
        C8482x42 c8482x422;
        Object d;
        C3857ea2 c3857ea2;
        long j;
        long g;
        long j2;
        InterfaceC3872ee1 interfaceC3872ee14;
        Object d2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        switch (this.T) {
            case 0:
                LX2.c(obj);
                try {
                    C4625he1 c4625he1 = N32.c;
                    this.R = c4625he1;
                    this.T = 1;
                    d2 = c4625he1.d(this, null);
                    interfaceC3872ee14 = c4625he1;
                    if (d2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c8482x42 = N32.h;
                    C5057jN1 c5057jN14 = N32.g.a;
                    if (c8482x42 != null && c5057jN14 != null) {
                        A42 a42 = c8482x42.a;
                        if (!a42.b() && a42.c != 0) {
                            this.R = c8482x42;
                            this.S = c5057jN14;
                            this.T = 2;
                            if (N32.a(true, this) != enumC7579tT) {
                                return enumC7579tT;
                            }
                            try {
                                c5057jN1 = c5057jN14;
                                c3857ea2 = (C3857ea2) SK.T(c8482x42.b);
                                MF2 mf2 = N32.n;
                                if (c3857ea2 == null) {
                                    long size = (c3857ea2.a().size() * 170) + 700;
                                    int C = AbstractC8195vw.C(c3857ea2.f);
                                    if (C == 0) {
                                        j2 = 0;
                                    } else if (C == 1) {
                                        j2 = 900;
                                    } else {
                                        if (C != 2) {
                                            throw new RuntimeException();
                                        }
                                        j2 = 1200;
                                    }
                                    j = size + j2 + 250;
                                } else {
                                    j = 0;
                                }
                                g = j + 900 + mf2.g(0, 800);
                                this.R = c5057jN1;
                                this.S = null;
                                this.T = 3;
                                if (AbstractC4040fJ2.d(g, this) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c5057jN12 = c5057jN1;
                                C4625he1 c4625he12 = N32.c;
                                this.R = c5057jN12;
                                this.S = c4625he12;
                                this.T = 4;
                                d = c4625he12.d(this, null);
                                interfaceC3872ee13 = c4625he12;
                                if (d == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c5057jN13 = N32.g.a;
                                c8482x422 = N32.h;
                                if (c5057jN13 != null && c8482x422 != null) {
                                    A42 a422 = c8482x422.a;
                                    if (c5057jN13.c == c5057jN12.c && !a422.b() && a422.c != 0) {
                                        N32 n32 = N32.a;
                                        int g2 = N32.n.g(1, 7);
                                        this.R = interfaceC3872ee12;
                                        this.S = null;
                                        this.T = 5;
                                        obj2 = n32.h(c5057jN13, c8482x422, g2, false, this);
                                        if (obj2 == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        abstractC8478x32 = (AbstractC8478x32) obj2;
                                        ((C4625he1) interfaceC3872ee12).f(null);
                                        N32 n322 = N32.a;
                                        this.R = abstractC8478x32;
                                        this.S = null;
                                        this.T = 6;
                                        if (N32.a(false, this) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        if (abstractC8478x32 instanceof C7978v32) {
                                            N32.a.n((C7978v32) abstractC8478x32);
                                        }
                                        C4625he1 c4625he13 = N32.c;
                                        this.R = c4625he13;
                                        this.T = 1;
                                        d2 = c4625he13.d(this, null);
                                        interfaceC3872ee14 = c4625he13;
                                        if (d2 == enumC7579tT) {
                                        }
                                        c8482x42 = N32.h;
                                        C5057jN1 c5057jN142 = N32.g.a;
                                        if (c8482x42 != null) {
                                            A42 a423 = c8482x42.a;
                                            if (!a423.b()) {
                                                this.R = c8482x42;
                                                this.S = c5057jN142;
                                                this.T = 2;
                                                if (N32.a(true, this) != enumC7579tT) {
                                                }
                                            }
                                        }
                                    }
                                }
                                abstractC8478x32 = null;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                N32 n3222 = N32.a;
                                this.R = abstractC8478x32;
                                this.S = null;
                                this.T = 6;
                                if (N32.a(false, this) == enumC7579tT) {
                                }
                                if (abstractC8478x32 instanceof C7978v32) {
                                }
                                C4625he1 c4625he132 = N32.c;
                                this.R = c4625he132;
                                this.T = 1;
                                d2 = c4625he132.d(this, null);
                                interfaceC3872ee14 = c4625he132;
                                if (d2 == enumC7579tT) {
                                }
                                c8482x42 = N32.h;
                                C5057jN1 c5057jN1422 = N32.g.a;
                                if (c8482x42 != null) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                interfaceC3872ee1 = interfaceC3872ee12;
                                throw th;
                            }
                            interfaceC3872ee12 = interfaceC3872ee13;
                        }
                    }
                    N32 n323 = N32.a;
                    this.R = null;
                    this.T = 7;
                    if (N32.a(false, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return C0589Fq2.a;
                } finally {
                    ((C4625he1) interfaceC3872ee14).f(null);
                }
            case 1:
                InterfaceC3872ee1 interfaceC3872ee15 = (InterfaceC3872ee1) this.R;
                LX2.c(obj);
                interfaceC3872ee14 = interfaceC3872ee15;
                c8482x42 = N32.h;
                C5057jN1 c5057jN14222 = N32.g.a;
                if (c8482x42 != null) {
                }
                N32 n3232 = N32.a;
                this.R = null;
                this.T = 7;
                if (N32.a(false, this) == enumC7579tT) {
                }
                return C0589Fq2.a;
            case 2:
                c5057jN1 = (C5057jN1) this.S;
                c8482x42 = (C8482x42) this.R;
                LX2.c(obj);
                c3857ea2 = (C3857ea2) SK.T(c8482x42.b);
                MF2 mf22 = N32.n;
                if (c3857ea2 == null) {
                }
                g = j + 900 + mf22.g(0, 800);
                this.R = c5057jN1;
                this.S = null;
                this.T = 3;
                if (AbstractC4040fJ2.d(g, this) == enumC7579tT) {
                }
                c5057jN12 = c5057jN1;
                C4625he1 c4625he122 = N32.c;
                this.R = c5057jN12;
                this.S = c4625he122;
                this.T = 4;
                d = c4625he122.d(this, null);
                interfaceC3872ee13 = c4625he122;
                if (d == enumC7579tT) {
                }
                interfaceC3872ee12 = interfaceC3872ee13;
                c5057jN13 = N32.g.a;
                c8482x422 = N32.h;
                if (c5057jN13 != null) {
                    A42 a4222 = c8482x422.a;
                    if (c5057jN13.c == c5057jN12.c) {
                        N32 n324 = N32.a;
                        int g22 = N32.n.g(1, 7);
                        this.R = interfaceC3872ee12;
                        this.S = null;
                        this.T = 5;
                        obj2 = n324.h(c5057jN13, c8482x422, g22, false, this);
                        if (obj2 == enumC7579tT) {
                        }
                        abstractC8478x32 = (AbstractC8478x32) obj2;
                        ((C4625he1) interfaceC3872ee12).f(null);
                        N32 n32222 = N32.a;
                        this.R = abstractC8478x32;
                        this.S = null;
                        this.T = 6;
                        if (N32.a(false, this) == enumC7579tT) {
                        }
                        if (abstractC8478x32 instanceof C7978v32) {
                        }
                        C4625he1 c4625he1322 = N32.c;
                        this.R = c4625he1322;
                        this.T = 1;
                        d2 = c4625he1322.d(this, null);
                        interfaceC3872ee14 = c4625he1322;
                        if (d2 == enumC7579tT) {
                        }
                        c8482x42 = N32.h;
                        C5057jN1 c5057jN142222 = N32.g.a;
                        if (c8482x42 != null) {
                        }
                        N32 n32322 = N32.a;
                        this.R = null;
                        this.T = 7;
                        if (N32.a(false, this) == enumC7579tT) {
                        }
                        return C0589Fq2.a;
                    }
                }
                abstractC8478x32 = null;
                ((C4625he1) interfaceC3872ee12).f(null);
                N32 n322222 = N32.a;
                this.R = abstractC8478x32;
                this.S = null;
                this.T = 6;
                if (N32.a(false, this) == enumC7579tT) {
                }
                if (abstractC8478x32 instanceof C7978v32) {
                }
                C4625he1 c4625he13222 = N32.c;
                this.R = c4625he13222;
                this.T = 1;
                d2 = c4625he13222.d(this, null);
                interfaceC3872ee14 = c4625he13222;
                if (d2 == enumC7579tT) {
                }
                c8482x42 = N32.h;
                C5057jN1 c5057jN1422222 = N32.g.a;
                if (c8482x42 != null) {
                }
                N32 n323222 = N32.a;
                this.R = null;
                this.T = 7;
                if (N32.a(false, this) == enumC7579tT) {
                }
                return C0589Fq2.a;
            case 3:
                c5057jN1 = (C5057jN1) this.R;
                LX2.c(obj);
                c5057jN12 = c5057jN1;
                C4625he1 c4625he1222 = N32.c;
                this.R = c5057jN12;
                this.S = c4625he1222;
                this.T = 4;
                d = c4625he1222.d(this, null);
                interfaceC3872ee13 = c4625he1222;
                if (d == enumC7579tT) {
                }
                interfaceC3872ee12 = interfaceC3872ee13;
                c5057jN13 = N32.g.a;
                c8482x422 = N32.h;
                if (c5057jN13 != null) {
                }
                abstractC8478x32 = null;
                ((C4625he1) interfaceC3872ee12).f(null);
                N32 n3222222 = N32.a;
                this.R = abstractC8478x32;
                this.S = null;
                this.T = 6;
                if (N32.a(false, this) == enumC7579tT) {
                }
                if (abstractC8478x32 instanceof C7978v32) {
                }
                C4625he1 c4625he132222 = N32.c;
                this.R = c4625he132222;
                this.T = 1;
                d2 = c4625he132222.d(this, null);
                interfaceC3872ee14 = c4625he132222;
                if (d2 == enumC7579tT) {
                }
                c8482x42 = N32.h;
                C5057jN1 c5057jN14222222 = N32.g.a;
                if (c8482x42 != null) {
                }
                N32 n3232222 = N32.a;
                this.R = null;
                this.T = 7;
                if (N32.a(false, this) == enumC7579tT) {
                }
                return C0589Fq2.a;
            case 4:
                InterfaceC3872ee1 interfaceC3872ee16 = (InterfaceC3872ee1) this.S;
                c5057jN12 = (C5057jN1) this.R;
                LX2.c(obj);
                interfaceC3872ee13 = interfaceC3872ee16;
                interfaceC3872ee12 = interfaceC3872ee13;
                c5057jN13 = N32.g.a;
                c8482x422 = N32.h;
                if (c5057jN13 != null) {
                }
                abstractC8478x32 = null;
                ((C4625he1) interfaceC3872ee12).f(null);
                N32 n32222222 = N32.a;
                this.R = abstractC8478x32;
                this.S = null;
                this.T = 6;
                if (N32.a(false, this) == enumC7579tT) {
                }
                if (abstractC8478x32 instanceof C7978v32) {
                }
                C4625he1 c4625he1322222 = N32.c;
                this.R = c4625he1322222;
                this.T = 1;
                d2 = c4625he1322222.d(this, null);
                interfaceC3872ee14 = c4625he1322222;
                if (d2 == enumC7579tT) {
                }
                c8482x42 = N32.h;
                C5057jN1 c5057jN142222222 = N32.g.a;
                if (c8482x42 != null) {
                }
                N32 n32322222 = N32.a;
                this.R = null;
                this.T = 7;
                if (N32.a(false, this) == enumC7579tT) {
                }
                return C0589Fq2.a;
            case 5:
                interfaceC3872ee1 = (InterfaceC3872ee1) this.R;
                try {
                    LX2.c(obj);
                    interfaceC3872ee12 = interfaceC3872ee1;
                    obj2 = obj;
                    abstractC8478x32 = (AbstractC8478x32) obj2;
                    ((C4625he1) interfaceC3872ee12).f(null);
                    N32 n322222222 = N32.a;
                    this.R = abstractC8478x32;
                    this.S = null;
                    this.T = 6;
                    if (N32.a(false, this) == enumC7579tT) {
                    }
                    if (abstractC8478x32 instanceof C7978v32) {
                    }
                    C4625he1 c4625he13222222 = N32.c;
                    this.R = c4625he13222222;
                    this.T = 1;
                    d2 = c4625he13222222.d(this, null);
                    interfaceC3872ee14 = c4625he13222222;
                    if (d2 == enumC7579tT) {
                    }
                    c8482x42 = N32.h;
                    C5057jN1 c5057jN1422222222 = N32.g.a;
                    if (c8482x42 != null) {
                    }
                    N32 n323222222 = N32.a;
                    this.R = null;
                    this.T = 7;
                    if (N32.a(false, this) == enumC7579tT) {
                    }
                    return C0589Fq2.a;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            case 6:
                abstractC8478x32 = (AbstractC8478x32) this.R;
                LX2.c(obj);
                if (abstractC8478x32 instanceof C7978v32) {
                }
                C4625he1 c4625he132222222 = N32.c;
                this.R = c4625he132222222;
                this.T = 1;
                d2 = c4625he132222222.d(this, null);
                interfaceC3872ee14 = c4625he132222222;
                if (d2 == enumC7579tT) {
                }
                c8482x42 = N32.h;
                C5057jN1 c5057jN14222222222 = N32.g.a;
                if (c8482x42 != null) {
                }
                N32 n3232222222 = N32.a;
                this.R = null;
                this.T = 7;
                if (N32.a(false, this) == enumC7579tT) {
                }
                return C0589Fq2.a;
            case 7:
                LX2.c(obj);
                return C0589Fq2.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
