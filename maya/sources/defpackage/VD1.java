package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class VD1 {
    public static final VD1 N;
    public static final VD1 O;
    public static final VD1 P;
    public static final VD1 Q;
    public static final /* synthetic */ VD1[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [VD1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [VD1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [VD1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [VD1, java.lang.Enum] */
    static {
        ?? r0 = new Enum("HELD", 0);
        N = r0;
        ?? r1 = new Enum("ALREADY_HELD", 1);
        O = r1;
        ?? r2 = new Enum("UNSUPPORTED", 2);
        P = r2;
        ?? r3 = new Enum("FAILED", 3);
        Q = r3;
        R = new VD1[]{r0, r1, r2, r3};
    }

    public static VD1 valueOf(String str) {
        return (VD1) Enum.valueOf(VD1.class, str);
    }

    public static VD1[] values() {
        return (VD1[]) R.clone();
    }
}
