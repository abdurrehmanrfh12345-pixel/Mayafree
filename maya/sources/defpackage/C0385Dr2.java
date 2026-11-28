package defpackage;

/* renamed from: Dr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0385Dr2 {
    public static final C6870qd f = new C6870qd(0.0f);
    public final InterfaceC0601Ft2 a;
    public long b = Long.MIN_VALUE;
    public C6870qd c = f;
    public boolean d;
    public float e;

    public C0385Dr2(InterfaceC6370od interfaceC6370od) {
        this.a = interfaceC6370od.a(AbstractC7936ut2.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b9, code lost:
    
        if (r13 != 0.0f) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r12v4, types: [Ef0] */
    /* JADX WARN: Type inference failed for: r13v4, types: [Ff0] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [Cr2, DS] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Dr2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00b1 -> B:24:0x00b4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(A1 a1, C4224g3 c4224g3, CS cs) {
        ?? r2;
        int i;
        float f2;
        C0385Dr2 c0385Dr2;
        C0281Cr2 c0281Cr2;
        A1 a12;
        C4224g3 c4224g32;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        C0385Dr2 c0385Dr22;
        try {
            if (cs instanceof C0281Cr2) {
                C0281Cr2 c0281Cr22 = (C0281Cr2) cs;
                int i2 = c0281Cr22.W;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c0281Cr22.W = i2 - Integer.MIN_VALUE;
                    r2 = c0281Cr22;
                    Object obj = r2.U;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = r2.W;
                    C6870qd c6870qd = f;
                    if (i != 0) {
                        LX2.c(obj);
                        if (!(!this.d)) {
                            throw new IllegalStateException("animateToZero called while previous animation is running".toString());
                        }
                        InterfaceC1983Tb1 interfaceC1983Tb1 = (InterfaceC1983Tb1) r2.O.P(C8356wZ2.V);
                        float g0 = interfaceC1983Tb1 != null ? interfaceC1983Tb1.g0() : 1.0f;
                        this.d = true;
                        f2 = g0;
                        c0385Dr2 = this;
                        c0281Cr2 = r2;
                        a12 = a1;
                        c4224g32 = c4224g3;
                        if (Math.abs(c0385Dr2.e) >= 0.01f) {
                            C5734m5 c5734m5 = new C5734m5(c0385Dr2, f2, a12, 5);
                            c0281Cr2.Q = c0385Dr2;
                            c0281Cr2.R = a12;
                            c0281Cr2.S = c4224g32;
                            c0281Cr2.T = f2;
                            c0281Cr2.W = 1;
                            if (AbstractC7542tJ2.f(c0281Cr2.O).z(c5734m5, c0281Cr2) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c4224g32.a();
                        }
                        C0385Dr2 c0385Dr23 = c0385Dr2;
                        C4224g3 c4224g33 = c4224g32;
                        C0385Dr2 c0385Dr24 = c0385Dr23;
                        if (Math.abs(c0385Dr24.e) == 0.0f) {
                            c0385Dr22 = c0385Dr24;
                            c0385Dr22.b = Long.MIN_VALUE;
                            c0385Dr22.c = c6870qd;
                            c0385Dr22.d = false;
                            return C0589Fq2.a;
                        }
                        C6401ok2 c6401ok2 = new C6401ok2(10, c0385Dr24, a12);
                        c0281Cr2.Q = c0385Dr24;
                        c0281Cr2.R = c4224g33;
                        c0281Cr2.S = null;
                        c0281Cr2.W = 2;
                        if (AbstractC7542tJ2.f(c0281Cr2.O).z(c6401ok2, c0281Cr2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC0439Ef0 = c4224g33;
                        r2 = c0385Dr24;
                        interfaceC0439Ef0.a();
                        c0385Dr22 = r2;
                        c0385Dr22.b = Long.MIN_VALUE;
                        c0385Dr22.c = c6870qd;
                        c0385Dr22.d = false;
                        return C0589Fq2.a;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC0439Ef0 = (InterfaceC0439Ef0) r2.R;
                        C0385Dr2 c0385Dr25 = r2.Q;
                        LX2.c(obj);
                        r2 = c0385Dr25;
                        interfaceC0439Ef0.a();
                        c0385Dr22 = r2;
                        c0385Dr22.b = Long.MIN_VALUE;
                        c0385Dr22.c = c6870qd;
                        c0385Dr22.d = false;
                        return C0589Fq2.a;
                    }
                    float f3 = r2.T;
                    ?? r12 = r2.S;
                    ?? r13 = (InterfaceC0543Ff0) r2.R;
                    C0385Dr2 c0385Dr26 = r2.Q;
                    try {
                        LX2.c(obj);
                        a12 = r13;
                        f2 = f3;
                        c0385Dr2 = c0385Dr26;
                        c0281Cr2 = r2;
                        c4224g32 = r12;
                        try {
                            c4224g32.a();
                        } catch (Throwable th) {
                            th = th;
                            r2 = c0385Dr2;
                            r2.b = Long.MIN_VALUE;
                            r2.c = c6870qd;
                            r2.d = false;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r2 = c0385Dr26;
                        r2.b = Long.MIN_VALUE;
                        r2.c = c6870qd;
                        r2.d = false;
                        throw th;
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        r2 = new C0281Cr2(this, cs);
        Object obj2 = r2.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = r2.W;
        C6870qd c6870qd2 = f;
    }
}
