package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: yD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8767yD1 {
    public static final EnumC8767yD1 N;
    public static final EnumC8767yD1 O;
    public static final EnumC8767yD1 P;
    public static final EnumC8767yD1 Q;
    public static final EnumC8767yD1 R;
    public static final /* synthetic */ EnumC8767yD1[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, yD1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, yD1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, yD1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, yD1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, yD1] */
    static {
        ?? r0 = new Enum("SHARING", 0);
        N = r0;
        ?? r1 = new Enum("DENIED", 1);
        O = r1;
        ?? r2 = new Enum("NOT_SHOWN", 2);
        P = r2;
        ?? r3 = new Enum("CAPTURE_FAILED", 3);
        Q = r3;
        ?? r4 = new Enum("STILL_OPEN", 4);
        R = r4;
        S = new EnumC8767yD1[]{r0, r1, r2, r3, r4};
    }

    public static EnumC8767yD1 valueOf(String str) {
        return (EnumC8767yD1) Enum.valueOf(EnumC8767yD1.class, str);
    }

    public static EnumC8767yD1[] values() {
        return (EnumC8767yD1[]) S.clone();
    }
}
