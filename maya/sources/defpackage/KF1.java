package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class KF1 {
    public static final KF1 N;
    public static final KF1 O;
    public static final KF1 P;
    public static final KF1 Q;
    public static final KF1 R;
    public static final KF1 S;
    public static final KF1 T;
    public static final /* synthetic */ KF1[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, KF1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, KF1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, KF1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, KF1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, KF1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, KF1] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, KF1] */
    static {
        ?? r0 = new Enum("SAME", 0);
        N = r0;
        ?? r1 = new Enum("OTHER_ACCOUNT", 1);
        O = r1;
        ?? r2 = new Enum("WRONG", 2);
        P = r2;
        ?? r3 = new Enum("OFFLINE", 3);
        Q = r3;
        ?? r4 = new Enum("SERVER", 4);
        R = r4;
        ?? r5 = new Enum("BUSY", 5);
        S = r5;
        ?? r6 = new Enum("NOT_LINKED", 6);
        T = r6;
        U = new KF1[]{r0, r1, r2, r3, r4, r5, r6};
    }

    public static KF1 valueOf(String str) {
        return (KF1) Enum.valueOf(KF1.class, str);
    }

    public static KF1[] values() {
        return (KF1[]) U.clone();
    }
}
