package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class VL0 {
    public static final VL0 N;
    public static final VL0 O;
    public static final VL0 P;
    public static final /* synthetic */ VL0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, VL0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, VL0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, VL0] */
    static {
        ?? r0 = new Enum("OPEN", 0);
        N = r0;
        ?? r1 = new Enum("PRIVATE", 1);
        O = r1;
        ?? r2 = new Enum("PRIVATE_UI", 2);
        P = r2;
        Q = new VL0[]{r0, r1, r2};
    }

    public static VL0 valueOf(String str) {
        return (VL0) Enum.valueOf(VL0.class, str);
    }

    public static VL0[] values() {
        return (VL0[]) Q.clone();
    }
}
