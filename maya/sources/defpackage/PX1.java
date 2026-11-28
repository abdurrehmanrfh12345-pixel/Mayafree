package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PX1 {
    public static final PX1 N;
    public static final PX1 O;
    public static final PX1 P;
    public static final /* synthetic */ PX1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, PX1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, PX1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, PX1] */
    static {
        ?? r0 = new Enum("KEY", 0);
        N = r0;
        ?? r1 = new Enum("PERMISSIONS", 1);
        O = r1;
        ?? r2 = new Enum("ACCESS", 2);
        P = r2;
        Q = new PX1[]{r0, r1, r2};
    }

    public static PX1 valueOf(String str) {
        return (PX1) Enum.valueOf(PX1.class, str);
    }

    public static PX1[] values() {
        return (PX1[]) Q.clone();
    }
}
