package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class KM1 {
    public static final KM1 N;
    public static final KM1 O;
    public static final KM1 P;
    public static final KM1 Q;
    public static final KM1 R;
    public static final /* synthetic */ KM1[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, KM1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, KM1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, KM1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, KM1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, KM1] */
    static {
        ?? r0 = new Enum("LOSS", 0);
        N = r0;
        ?? r1 = new Enum("ILLNESS", 1);
        O = r1;
        ?? r2 = new Enum("HURT", 2);
        P = r2;
        ?? r3 = new Enum("LOW", 3);
        Q = r3;
        ?? r4 = new Enum("WORRY", 4);
        R = r4;
        S = new KM1[]{r0, r1, r2, r3, r4};
    }

    public static KM1 valueOf(String str) {
        return (KM1) Enum.valueOf(KM1.class, str);
    }

    public static KM1[] values() {
        return (KM1[]) S.clone();
    }
}
