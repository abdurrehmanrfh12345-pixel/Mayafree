package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class M90 {
    public static final M90 N;
    public static final M90 O;
    public static final M90 P;
    public static final M90 Q;
    public static final /* synthetic */ M90[] R;

    /* JADX INFO: Fake field, exist only in values array */
    M90 EF0;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, M90] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, M90] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, M90] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, M90] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, M90] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, M90] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, M90] */
    static {
        ?? r0 = new Enum("WRONG_TOOL", 0);
        ?? r1 = new Enum("WRONG_ARGS", 1);
        N = r1;
        ?? r2 = new Enum("WRONG_TIMING", 2);
        O = r2;
        ?? r3 = new Enum("WRONG_TARGET", 3);
        ?? r4 = new Enum("UNWANTED_ENTIRELY", 4);
        P = r4;
        ?? r5 = new Enum("EXECUTION_ERROR", 5);
        Q = r5;
        R = new M90[]{r0, r1, r2, r3, r4, r5, new Enum("UNKNOWN", 6)};
    }

    public static M90 valueOf(String str) {
        return (M90) Enum.valueOf(M90.class, str);
    }

    public static M90[] values() {
        return (M90[]) R.clone();
    }
}
