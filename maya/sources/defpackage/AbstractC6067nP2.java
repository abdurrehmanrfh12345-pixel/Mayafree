package defpackage;

/* renamed from: nP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6067nP2 {
    public static final Object a = new Object();
    public static C1854Rv0 b;

    public static final void a(C2906an1 c2906an1, int i, int i2) {
        int i3 = 1 << i;
        int i4 = c2906an1.i;
        if ((i4 & i3) == 0) {
            c2906an1.i = i3 | i4;
            c2906an1.e[(c2906an1.f - c2906an1.c[c2906an1.d - 1].a) + i] = i2;
        } else {
            BT2.g("Already pushed argument " + c2906an1.c[c2906an1.d - 1].b(i));
            throw null;
        }
    }

    public static final void b(C2906an1 c2906an1, int i, Object obj) {
        int i2 = 1 << i;
        int i3 = c2906an1.j;
        if ((i3 & i2) == 0) {
            c2906an1.j = i2 | i3;
            c2906an1.g[(c2906an1.h - c2906an1.c[c2906an1.d - 1].b) + i] = obj;
        } else {
            BT2.g("Already pushed argument " + c2906an1.c[c2906an1.d - 1].c(i));
            throw null;
        }
    }

    public static final Object c(RunnableC4156fm2 runnableC4156fm2, InterfaceC0959Jf0 interfaceC0959Jf0) {
        Object rl;
        Object i0;
        AbstractC3599dY2.f(runnableC4156fm2, false, new DY(AbstractC4040fJ2.e(runnableC4156fm2.Q.h()).c0(runnableC4156fm2.R, runnableC4156fm2, runnableC4156fm2.P), 0), 3);
        try {
            if (interfaceC0959Jf0 instanceof AbstractC8163vo) {
                AbstractC1416Np2.h(2, interfaceC0959Jf0);
                rl = interfaceC0959Jf0.j(runnableC4156fm2, runnableC4156fm2);
            } else {
                rl = UX2.d(runnableC4156fm2, interfaceC0959Jf0, runnableC4156fm2);
            }
        } catch (Throwable th) {
            rl = new RL(th, false);
        }
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        if (rl == enumC7579tT || (i0 = runnableC4156fm2.i0(rl)) == WJ2.b) {
            return enumC7579tT;
        }
        if (i0 instanceof RL) {
            Throwable th2 = ((RL) i0).a;
            if (!(th2 instanceof C3905em2)) {
                throw th2;
            }
            if (((C3905em2) th2).N != runnableC4156fm2) {
                throw th2;
            }
            if (rl instanceof RL) {
                throw ((RL) rl).a;
            }
        } else {
            rl = WJ2.c(i0);
        }
        return rl;
    }

    public static final void d() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(long j, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C4407gm2 c4407gm2;
        int i;
        UG1 ug1;
        if (cs instanceof C4407gm2) {
            C4407gm2 c4407gm22 = (C4407gm2) cs;
            int i2 = c4407gm22.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4407gm22.S = i2 - Integer.MIN_VALUE;
                c4407gm2 = c4407gm22;
                Object obj = c4407gm2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4407gm2.S;
                if (i != 0) {
                    LX2.c(obj);
                    if (j <= 0) {
                        return null;
                    }
                    ?? obj2 = new Object();
                    try {
                        c4407gm2.getClass();
                        c4407gm2.Q = obj2;
                        c4407gm2.S = 1;
                        RunnableC4156fm2 runnableC4156fm2 = new RunnableC4156fm2(j, c4407gm2);
                        obj2.N = runnableC4156fm2;
                        obj = c(runnableC4156fm2, interfaceC0959Jf0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } catch (C3905em2 e) {
                        e = e;
                        ug1 = obj2;
                        if (e.N != ug1.N) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ug1 = c4407gm2.Q;
                    try {
                        LX2.c(obj);
                    } catch (C3905em2 e2) {
                        e = e2;
                        if (e.N != ug1.N) {
                            return null;
                        }
                        throw e;
                    }
                }
                return obj;
            }
        }
        c4407gm2 = new DS(cs);
        Object obj3 = c4407gm2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4407gm2.S;
        if (i != 0) {
        }
        return obj3;
    }
}
