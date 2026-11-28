package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: dz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3704dz0 {
    public static final EnumC3704dz0 N;
    public static final EnumC3704dz0 O;
    public static final EnumC3704dz0 P;
    public static final EnumC3704dz0 Q;
    public static final EnumC3704dz0 R;
    public static final EnumC3704dz0 S;
    public static final EnumC3704dz0 T;
    public static final /* synthetic */ EnumC3704dz0[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, dz0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, dz0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, dz0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, dz0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, dz0] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, dz0] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, dz0] */
    static {
        ?? r0 = new Enum("NEEDS_PAYMENT", 0);
        N = r0;
        ?? r1 = new Enum("NEEDS_AGE", 1);
        O = r1;
        ?? r2 = new Enum("NEEDS_ACK", 2);
        P = r2;
        ?? r3 = new Enum("SAFETY_HOLD", 3);
        Q = r3;
        ?? r4 = new Enum("NEEDS_CONSENT_RECORD", 4);
        R = r4;
        ?? r5 = new Enum("TERMS_CHANGED", 5);
        S = r5;
        ?? r6 = new Enum("MINOR_LOCK", 6);
        T = r6;
        U = new EnumC3704dz0[]{r0, r1, r2, r3, r4, r5, r6};
    }

    public static EnumC3704dz0 valueOf(String str) {
        return (EnumC3704dz0) Enum.valueOf(EnumC3704dz0.class, str);
    }

    public static EnumC3704dz0[] values() {
        return (EnumC3704dz0[]) U.clone();
    }
}
