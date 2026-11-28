package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Kp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1104Kp1 {
    public static final EnumC1104Kp1 N;
    public static final EnumC1104Kp1 O;
    public static final EnumC1104Kp1 P;
    public static final /* synthetic */ EnumC1104Kp1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Kp1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Kp1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Kp1] */
    static {
        ?? r0 = new Enum("LIVE", 0);
        N = r0;
        ?? r1 = new Enum("HISTORY", 1);
        O = r1;
        ?? r2 = new Enum("REPLAY", 2);
        P = r2;
        Q = new EnumC1104Kp1[]{r0, r1, r2};
    }

    public static EnumC1104Kp1 valueOf(String str) {
        return (EnumC1104Kp1) Enum.valueOf(EnumC1104Kp1.class, str);
    }

    public static EnumC1104Kp1[] values() {
        return (EnumC1104Kp1[]) Q.clone();
    }
}
