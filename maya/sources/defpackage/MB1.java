package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MB1 {
    public static final MB1 N;
    public static final MB1 O;
    public static final MB1 P;
    public static final MB1 Q;
    public static final MB1 R;
    public static final MB1 S;
    public static final /* synthetic */ MB1[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, MB1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, MB1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, MB1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, MB1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, MB1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, MB1] */
    static {
        ?? r0 = new Enum("CHECKING", 0);
        N = r0;
        ?? r1 = new Enum("OK", 1);
        O = r1;
        ?? r2 = new Enum("NO_PERMISSION", 2);
        P = r2;
        ?? r3 = new Enum("NO_OWNER", 3);
        Q = r3;
        ?? r4 = new Enum("NO_MODEL", 4);
        R = r4;
        ?? r5 = new Enum("ENGINE_FAILED", 5);
        S = r5;
        T = new MB1[]{r0, r1, r2, r3, r4, r5};
    }

    public static MB1 valueOf(String str) {
        return (MB1) Enum.valueOf(MB1.class, str);
    }

    public static MB1[] values() {
        return (MB1[]) T.clone();
    }
}
