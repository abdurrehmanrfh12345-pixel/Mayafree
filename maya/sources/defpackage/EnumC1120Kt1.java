package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Kt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1120Kt1 {
    public static final EnumC1120Kt1 N;
    public static final EnumC1120Kt1 O;
    public static final EnumC1120Kt1 P;
    public static final EnumC1120Kt1 Q;
    public static final EnumC1120Kt1 R;
    public static final EnumC1120Kt1 S;
    public static final /* synthetic */ EnumC1120Kt1[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Kt1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Kt1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Kt1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Kt1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, Kt1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, Kt1] */
    static {
        ?? r0 = new Enum("COACHING", 0);
        N = r0;
        ?? r1 = new Enum("COUNTDOWN", 1);
        O = r1;
        ?? r2 = new Enum("CAPTURING", 2);
        P = r2;
        ?? r3 = new Enum("SHOT", 3);
        Q = r3;
        ?? r4 = new Enum("TIMEOUT", 4);
        R = r4;
        ?? r5 = new Enum("FAILED", 5);
        S = r5;
        T = new EnumC1120Kt1[]{r0, r1, r2, r3, r4, r5};
    }

    public static EnumC1120Kt1 valueOf(String str) {
        return (EnumC1120Kt1) Enum.valueOf(EnumC1120Kt1.class, str);
    }

    public static EnumC1120Kt1[] values() {
        return (EnumC1120Kt1[]) T.clone();
    }
}
