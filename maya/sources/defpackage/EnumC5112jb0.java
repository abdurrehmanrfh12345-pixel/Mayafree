package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5112jb0 {
    public static final EnumC5112jb0 N;
    public static final EnumC5112jb0 O;
    public static final EnumC5112jb0 P;
    public static final EnumC5112jb0 Q;
    public static final EnumC5112jb0 R;
    public static final /* synthetic */ EnumC5112jb0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, jb0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, jb0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, jb0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, jb0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, jb0] */
    static {
        ?? r0 = new Enum("SUCCESS", 0);
        N = r0;
        ?? r1 = new Enum("CANCELLED", 1);
        O = r1;
        ?? r2 = new Enum("LOCKOUT", 2);
        P = r2;
        ?? r3 = new Enum("INVALIDATED", 3);
        Q = r3;
        ?? r4 = new Enum("UNAVAILABLE", 4);
        R = r4;
        S = new EnumC5112jb0[]{r0, r1, r2, r3, r4};
    }

    public static EnumC5112jb0 valueOf(String str) {
        return (EnumC5112jb0) Enum.valueOf(EnumC5112jb0.class, str);
    }

    public static EnumC5112jb0[] values() {
        return (EnumC5112jb0[]) S.clone();
    }
}
