package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5787mI0 {
    private static final /* synthetic */ EnumC5787mI0[] $VALUES;
    public static final C5287kI0 Companion;
    public static final EnumC5787mI0 ON_ANY;
    public static final EnumC5787mI0 ON_CREATE;
    public static final EnumC5787mI0 ON_DESTROY;
    public static final EnumC5787mI0 ON_PAUSE;
    public static final EnumC5787mI0 ON_RESUME;
    public static final EnumC5787mI0 ON_START;
    public static final EnumC5787mI0 ON_STOP;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, mI0] */
    /* JADX WARN: Type inference failed for: r0v2, types: [kI0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, mI0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, mI0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, mI0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, mI0] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, mI0] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, mI0] */
    static {
        ?? r0 = new Enum("ON_CREATE", 0);
        ON_CREATE = r0;
        ?? r1 = new Enum("ON_START", 1);
        ON_START = r1;
        ?? r2 = new Enum("ON_RESUME", 2);
        ON_RESUME = r2;
        ?? r3 = new Enum("ON_PAUSE", 3);
        ON_PAUSE = r3;
        ?? r4 = new Enum("ON_STOP", 4);
        ON_STOP = r4;
        ?? r5 = new Enum("ON_DESTROY", 5);
        ON_DESTROY = r5;
        ?? r6 = new Enum("ON_ANY", 6);
        ON_ANY = r6;
        $VALUES = new EnumC5787mI0[]{r0, r1, r2, r3, r4, r5, r6};
        Companion = new Object();
    }

    public static EnumC5787mI0 valueOf(String str) {
        return (EnumC5787mI0) Enum.valueOf(EnumC5787mI0.class, str);
    }

    public static EnumC5787mI0[] values() {
        return (EnumC5787mI0[]) $VALUES.clone();
    }

    public final EnumC6037nI0 a() {
        switch (AbstractC5537lI0.a[ordinal()]) {
            case 1:
            case 2:
                return EnumC6037nI0.P;
            case 3:
            case 4:
                return EnumC6037nI0.Q;
            case 5:
                return EnumC6037nI0.R;
            case 6:
                return EnumC6037nI0.N;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
