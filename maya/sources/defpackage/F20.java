package defpackage;

/* loaded from: classes.dex */
public abstract class F20 {
    public static final C0793Hp2 a;
    public static final C0793Hp2 b;
    public static final C0793Hp2 c;

    static {
        XT xt = new XT(0.4f, 0.0f, 0.6f, 1.0f);
        a = new C0793Hp2(120, AbstractC5473l20.a, 2);
        b = new C0793Hp2(150, xt, 2);
        c = new C0793Hp2(120, xt, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0017, code lost:
    
        if ((r10 instanceof defpackage.C0115Bc0) != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0033, code lost:
    
        if ((r9 instanceof defpackage.C0115Bc0) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C1569Pc c1569Pc, float f, InterfaceC1139Ky0 interfaceC1139Ky0, InterfaceC1139Ky0 interfaceC1139Ky02, CS cs) {
        C0793Hp2 c0793Hp2;
        C0793Hp2 c0793Hp22 = null;
        if (interfaceC1139Ky02 != null) {
            boolean z = interfaceC1139Ky02 instanceof SB1;
            c0793Hp2 = a;
            if (!z) {
                if (!(interfaceC1139Ky02 instanceof I00)) {
                    if (!(interfaceC1139Ky02 instanceof C2138Uo0)) {
                    }
                }
            }
            c0793Hp22 = c0793Hp2;
        } else if (interfaceC1139Ky0 != null) {
            boolean z2 = interfaceC1139Ky0 instanceof SB1;
            c0793Hp2 = b;
            if (!z2 && !(interfaceC1139Ky0 instanceof I00)) {
                if (interfaceC1139Ky0 instanceof C2138Uo0) {
                    c0793Hp22 = c;
                }
            }
            c0793Hp22 = c0793Hp2;
        }
        C0793Hp2 c0793Hp23 = c0793Hp22;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        if (c0793Hp23 != null) {
            Object c2 = C1569Pc.c(c1569Pc, new LZ(f), c0793Hp23, null, cs, 12);
            return c2 == enumC7579tT ? c2 : c0589Fq2;
        }
        Object e = c1569Pc.e(cs, new LZ(f));
        return e == enumC7579tT ? e : c0589Fq2;
    }
}
