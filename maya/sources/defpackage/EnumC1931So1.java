package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: So1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1931So1 {
    public static final EnumC1931So1 N;
    public static final EnumC1931So1 O;
    public static final EnumC1931So1 P;
    public static final EnumC1931So1 Q;
    public static final EnumC1931So1 R;
    public static final EnumC1931So1 S;
    public static final /* synthetic */ EnumC1931So1[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, So1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, So1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, So1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, So1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, So1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, So1] */
    static {
        ?? r0 = new Enum("LOOKING", 0);
        N = r0;
        ?? r1 = new Enum("CONFIRMING", 1);
        O = r1;
        ?? r2 = new Enum("TURN", 2);
        P = r2;
        ?? r3 = new Enum("PASSED", 3);
        Q = r3;
        ?? r4 = new Enum("STRANGER", 4);
        R = r4;
        ?? r5 = new Enum("TIMED_OUT", 5);
        S = r5;
        T = new EnumC1931So1[]{r0, r1, r2, r3, r4, r5};
    }

    public static EnumC1931So1 valueOf(String str) {
        return (EnumC1931So1) Enum.valueOf(EnumC1931So1.class, str);
    }

    public static EnumC1931So1[] values() {
        return (EnumC1931So1[]) T.clone();
    }

    public final boolean a() {
        return this == Q || this == R || this == S;
    }
}
