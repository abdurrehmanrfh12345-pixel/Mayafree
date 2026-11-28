package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class HD0 {
    public static final HD0 N;
    public static final HD0 O;
    public static final /* synthetic */ HD0[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, HD0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, HD0] */
    static {
        ?? r0 = new Enum("Ltr", 0);
        N = r0;
        ?? r1 = new Enum("Rtl", 1);
        O = r1;
        P = new HD0[]{r0, r1};
    }

    public static HD0 valueOf(String str) {
        return (HD0) Enum.valueOf(HD0.class, str);
    }

    public static HD0[] values() {
        return (HD0[]) P.clone();
    }
}
