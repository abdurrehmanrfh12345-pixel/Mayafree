package defpackage;

/* loaded from: classes.dex */
public abstract class CX2 {
    public static C1854Rv0 a;

    public static final C0794Hq a(float f, long j) {
        return new C0794Hq(f, new L62(j));
    }

    public static final Object b(BI0 bi0, EnumC6037nI0 enumC6037nI0, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        Object c;
        if (enumC6037nI0 == EnumC6037nI0.O) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
        }
        EnumC6037nI0 enumC6037nI02 = bi0.d;
        EnumC6037nI0 enumC6037nI03 = EnumC6037nI0.N;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        return (enumC6037nI02 != enumC6037nI03 && (c = AbstractC5815mP0.c(new C5292kJ1(bi0, enumC6037nI0, interfaceC0959Jf0, null), cs)) == EnumC7579tT.N) ? c : c0589Fq2;
    }
}
