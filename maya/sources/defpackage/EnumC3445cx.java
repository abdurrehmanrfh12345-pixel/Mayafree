package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: cx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3445cx {
    public static final EnumC3445cx N;
    public static final EnumC3445cx O;
    public static final EnumC3445cx P;
    public static final EnumC3445cx Q;
    public static final EnumC3445cx R;
    public static final EnumC3445cx S;
    public static final /* synthetic */ EnumC3445cx[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, cx] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, cx] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, cx] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, cx] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, cx] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, cx] */
    static {
        ?? r0 = new Enum("UNKNOWN", 0);
        N = r0;
        ?? r1 = new Enum("INACTIVE", 1);
        O = r1;
        ?? r2 = new Enum("SEARCHING", 2);
        P = r2;
        ?? r3 = new Enum("FLASH_REQUIRED", 3);
        Q = r3;
        ?? r4 = new Enum("CONVERGED", 4);
        R = r4;
        ?? r5 = new Enum("LOCKED", 5);
        S = r5;
        T = new EnumC3445cx[]{r0, r1, r2, r3, r4, r5};
    }

    public static EnumC3445cx valueOf(String str) {
        return (EnumC3445cx) Enum.valueOf(EnumC3445cx.class, str);
    }

    public static EnumC3445cx[] values() {
        return (EnumC3445cx[]) T.clone();
    }
}
