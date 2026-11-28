package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class A7 {
    public static final A7 N;
    public static final A7 O;
    public static final A7 P;
    public static final A7 Q;
    public static final A7 R;
    public static final /* synthetic */ A7[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, A7] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, A7] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, A7] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, A7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, A7] */
    static {
        ?? r0 = new Enum("LLM_CONFIG", 0);
        N = r0;
        ?? r1 = new Enum("LLM_DOWN", 1);
        O = r1;
        ?? r2 = new Enum("EARS", 2);
        P = r2;
        ?? r3 = new Enum("VOICE", 3);
        Q = r3;
        ?? r4 = new Enum("PLAN", 4);
        R = r4;
        S = new A7[]{r0, r1, r2, r3, r4};
    }

    public static A7 valueOf(String str) {
        return (A7) Enum.valueOf(A7.class, str);
    }

    public static A7[] values() {
        return (A7[]) S.clone();
    }
}
