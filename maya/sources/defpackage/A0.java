package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class A0 {
    public static final A0 N;
    public static final A0 O;
    public static final A0 P;
    public static final A0 Q;
    public static final /* synthetic */ A0[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, A0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, A0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, A0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, A0] */
    static {
        ?? r0 = new Enum("ENTER_KEY", 0);
        N = r0;
        ?? r1 = new Enum("BUY", 1);
        O = r1;
        ?? r2 = new Enum("RETRY", 2);
        P = r2;
        ?? r3 = new Enum("SUPPORT", 3);
        Q = r3;
        R = new A0[]{r0, r1, r2, r3};
    }

    public static A0 valueOf(String str) {
        return (A0) Enum.valueOf(A0.class, str);
    }

    public static A0[] values() {
        return (A0[]) R.clone();
    }
}
