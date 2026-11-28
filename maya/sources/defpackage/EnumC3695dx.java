package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: dx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3695dx {
    public static final EnumC3695dx N;
    public static final EnumC3695dx O;
    public static final EnumC3695dx P;
    public static final EnumC3695dx Q;
    public static final EnumC3695dx R;
    public static final EnumC3695dx S;
    public static final EnumC3695dx T;
    public static final /* synthetic */ EnumC3695dx[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, dx] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, dx] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, dx] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, dx] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, dx] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, dx] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, dx] */
    static {
        ?? r0 = new Enum("UNKNOWN", 0);
        N = r0;
        ?? r1 = new Enum("INACTIVE", 1);
        O = r1;
        ?? r2 = new Enum("SCANNING", 2);
        P = r2;
        ?? r3 = new Enum("PASSIVE_FOCUSED", 3);
        Q = r3;
        ?? r4 = new Enum("PASSIVE_NOT_FOCUSED", 4);
        R = r4;
        ?? r5 = new Enum("LOCKED_FOCUSED", 5);
        S = r5;
        ?? r6 = new Enum("LOCKED_NOT_FOCUSED", 6);
        T = r6;
        U = new EnumC3695dx[]{r0, r1, r2, r3, r4, r5, r6};
    }

    public static EnumC3695dx valueOf(String str) {
        return (EnumC3695dx) Enum.valueOf(EnumC3695dx.class, str);
    }

    public static EnumC3695dx[] values() {
        return (EnumC3695dx[]) U.clone();
    }
}
