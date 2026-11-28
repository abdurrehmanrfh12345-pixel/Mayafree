package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Z60 {
    public static final Z60 N;
    public static final Z60 O;
    public static final Z60 P;
    public static final Z60 Q;
    public static final /* synthetic */ Z60[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Z60] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Z60] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Z60] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Z60] */
    static {
        ?? r0 = new Enum("SAVED", 0);
        N = r0;
        ?? r1 = new Enum("INCONSISTENT", 1);
        O = r1;
        ?? r2 = new Enum("SAVE_FAILED", 2);
        P = r2;
        ?? r3 = new Enum("CANCELLED", 3);
        Q = r3;
        R = new Z60[]{r0, r1, r2, r3};
    }

    public static Z60 valueOf(String str) {
        return (Z60) Enum.valueOf(Z60.class, str);
    }

    public static Z60[] values() {
        return (Z60[]) R.clone();
    }
}
