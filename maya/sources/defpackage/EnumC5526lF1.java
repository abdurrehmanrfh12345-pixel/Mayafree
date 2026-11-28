package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: lF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5526lF1 {
    public static final EnumC5526lF1 N;
    public static final EnumC5526lF1 O;
    public static final EnumC5526lF1 P;
    public static final EnumC5526lF1 Q;
    public static final EnumC5526lF1 R;
    public static final EnumC5526lF1 S;
    public static final /* synthetic */ EnumC5526lF1[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, lF1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, lF1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, lF1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, lF1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, lF1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, lF1] */
    static {
        ?? r0 = new Enum("ShutDown", 0);
        N = r0;
        ?? r1 = new Enum("ShuttingDown", 1);
        O = r1;
        ?? r2 = new Enum("Inactive", 2);
        P = r2;
        ?? r3 = new Enum("InactivePendingWork", 3);
        Q = r3;
        ?? r4 = new Enum("Idle", 4);
        R = r4;
        ?? r5 = new Enum("PendingWork", 5);
        S = r5;
        T = new EnumC5526lF1[]{r0, r1, r2, r3, r4, r5};
    }

    public static EnumC5526lF1 valueOf(String str) {
        return (EnumC5526lF1) Enum.valueOf(EnumC5526lF1.class, str);
    }

    public static EnumC5526lF1[] values() {
        return (EnumC5526lF1[]) T.clone();
    }
}
