package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class B92 {
    public static final B92 N;
    public static final B92 O;
    public static final B92 P;
    public static final B92 Q;
    public static final /* synthetic */ B92[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, B92] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, B92] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, B92] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, B92] */
    static {
        ?? r0 = new Enum("STARTED", 0);
        N = r0;
        ?? r1 = new Enum("ALREADY", 1);
        O = r1;
        ?? r2 = new Enum("UPGRADING", 2);
        P = r2;
        ?? r3 = new Enum("BUSY", 3);
        Q = r3;
        R = new B92[]{r0, r1, r2, r3};
    }

    public static B92 valueOf(String str) {
        return (B92) Enum.valueOf(B92.class, str);
    }

    public static B92[] values() {
        return (B92[]) R.clone();
    }
}
