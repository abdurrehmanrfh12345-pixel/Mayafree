package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class M80 {
    public static final M80 N;
    public static final M80 O;
    public static final M80 P;
    public static final M80 Q;
    public static final /* synthetic */ M80[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, M80] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, M80] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, M80] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, M80] */
    static {
        ?? r0 = new Enum("IDENTIFIED", 0);
        N = r0;
        ?? r1 = new Enum("UNSURE", 1);
        O = r1;
        ?? r2 = new Enum("UNKNOWN", 2);
        P = r2;
        ?? r3 = new Enum("TOO_SMALL", 3);
        Q = r3;
        R = new M80[]{r0, r1, r2, r3};
    }

    public static M80 valueOf(String str) {
        return (M80) Enum.valueOf(M80.class, str);
    }

    public static M80[] values() {
        return (M80[]) R.clone();
    }
}
