package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class IA1 {
    public static final IA1 N;
    public static final IA1 O;
    public static final IA1 P;
    public static final /* synthetic */ IA1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, IA1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, IA1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, IA1] */
    static {
        ?? r0 = new Enum("Initial", 0);
        N = r0;
        ?? r1 = new Enum("Main", 1);
        O = r1;
        ?? r2 = new Enum("Final", 2);
        P = r2;
        Q = new IA1[]{r0, r1, r2};
    }

    public static IA1 valueOf(String str) {
        return (IA1) Enum.valueOf(IA1.class, str);
    }

    public static IA1[] values() {
        return (IA1[]) Q.clone();
    }
}
