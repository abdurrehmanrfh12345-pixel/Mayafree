package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Xn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2447Xn1 {
    public static final EnumC2447Xn1 N;
    public static final EnumC2447Xn1 O;
    public static final EnumC2447Xn1 P;
    public static final EnumC2447Xn1 Q;
    public static final EnumC2447Xn1 R;
    public static final EnumC2447Xn1 S;
    public static final EnumC2447Xn1 T;
    public static final /* synthetic */ EnumC2447Xn1[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Xn1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Xn1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Xn1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Xn1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, Xn1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, Xn1] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, Xn1] */
    static {
        ?? r0 = new Enum("ACCEPTED", 0);
        N = r0;
        ?? r1 = new Enum("CONFIRMED", 1);
        O = r1;
        ?? r2 = new Enum("CORRECTED", 2);
        P = r2;
        ?? r3 = new Enum("REJECTED", 3);
        Q = r3;
        ?? r4 = new Enum("UNDONE", 4);
        R = r4;
        ?? r5 = new Enum("IGNORED", 5);
        S = r5;
        ?? r6 = new Enum("FAILED", 6);
        T = r6;
        U = new EnumC2447Xn1[]{r0, r1, r2, r3, r4, r5, r6};
    }

    public static EnumC2447Xn1 valueOf(String str) {
        return (EnumC2447Xn1) Enum.valueOf(EnumC2447Xn1.class, str);
    }

    public static EnumC2447Xn1[] values() {
        return (EnumC2447Xn1[]) U.clone();
    }
}
