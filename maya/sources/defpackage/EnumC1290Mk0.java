package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Q' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: Mk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1290Mk0 {
    public static final EnumC1290Mk0 Q;
    public static final EnumC1290Mk0 R;
    public static final EnumC1290Mk0 S;
    public static final EnumC1290Mk0 T;
    public static final EnumC1290Mk0 U;
    public static final /* synthetic */ EnumC1290Mk0[] V;
    public final float N;
    public final float O;
    public final C6655pl2 P;

    static {
        float f = AbstractC0443Eg0.a;
        float f2 = AbstractC0443Eg0.g;
        float f3 = AbstractC0443Eg0.h;
        C6655pl2 c6655pl2 = AbstractC0547Fg0.a;
        EnumC1290Mk0 enumC1290Mk0 = new EnumC1290Mk0("TOP", 0, f2, f3, AbstractC0547Fg0.m);
        Q = enumC1290Mk0;
        EnumC1290Mk0 enumC1290Mk02 = new EnumC1290Mk0("CHAT", 1, AbstractC0443Eg0.G0, AbstractC0443Eg0.H0, AbstractC0547Fg0.q);
        R = enumC1290Mk02;
        EnumC1290Mk0 enumC1290Mk03 = new EnumC1290Mk0("FRIEND", 2, AbstractC0443Eg0.T, AbstractC0443Eg0.U, AbstractC0547Fg0.j);
        S = enumC1290Mk03;
        EnumC1290Mk0 enumC1290Mk04 = new EnumC1290Mk0("RADAR", 3, AbstractC0443Eg0.g0, AbstractC0443Eg0.h0, AbstractC0547Fg0.d);
        T = enumC1290Mk04;
        EnumC1290Mk0 enumC1290Mk05 = new EnumC1290Mk0("VERSUS", 4, AbstractC0443Eg0.s0, AbstractC0443Eg0.t0, AbstractC0547Fg0.c);
        U = enumC1290Mk05;
        V = new EnumC1290Mk0[]{enumC1290Mk0, enumC1290Mk02, enumC1290Mk03, enumC1290Mk04, enumC1290Mk05};
    }

    public EnumC1290Mk0(String str, int i, float f, float f2, C6655pl2 c6655pl2) {
        this.N = f;
        this.O = f2;
        this.P = c6655pl2;
    }

    public static EnumC1290Mk0 valueOf(String str) {
        return (EnumC1290Mk0) Enum.valueOf(EnumC1290Mk0.class, str);
    }

    public static EnumC1290Mk0[] values() {
        return (EnumC1290Mk0[]) V.clone();
    }
}
