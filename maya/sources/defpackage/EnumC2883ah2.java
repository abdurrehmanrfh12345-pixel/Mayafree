package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ah2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2883ah2 {
    public static final EnumC2883ah2 N;
    public static final EnumC2883ah2 O;
    public static final EnumC2883ah2 P;
    public static final EnumC2883ah2 Q;
    public static final EnumC2883ah2 R;
    public static final EnumC2883ah2 S;
    public static final EnumC2883ah2 T;
    public static final EnumC2883ah2 U;
    public static final /* synthetic */ EnumC2883ah2[] V;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, ah2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, ah2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ah2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, ah2] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, ah2] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, ah2] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, ah2] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, ah2] */
    static {
        ?? r0 = new Enum("NONE", 0);
        N = r0;
        ?? r1 = new Enum("SENDING", 1);
        O = r1;
        ?? r2 = new Enum("SENT", 2);
        P = r2;
        ?? r3 = new Enum("FORCE_OFFERED", 3);
        Q = r3;
        ?? r4 = new Enum("FORCING", 4);
        R = r4;
        ?? r5 = new Enum("FORCED", 5);
        S = r5;
        ?? r6 = new Enum("NOT_FOUND", 6);
        T = r6;
        ?? r7 = new Enum("FAILED", 7);
        U = r7;
        V = new EnumC2883ah2[]{r0, r1, r2, r3, r4, r5, r6, r7};
    }

    public static EnumC2883ah2 valueOf(String str) {
        return (EnumC2883ah2) Enum.valueOf(EnumC2883ah2.class, str);
    }

    public static EnumC2883ah2[] values() {
        return (EnumC2883ah2[]) V.clone();
    }
}
