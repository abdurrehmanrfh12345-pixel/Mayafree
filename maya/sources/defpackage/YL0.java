package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class YL0 {
    public static final YL0 N;
    public static final YL0 O;
    public static final /* synthetic */ YL0[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, YL0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, YL0] */
    static {
        ?? r0 = new Enum("NORMAL", 0);
        N = r0;
        ?? r1 = new Enum("SOS_ONLY", 1);
        O = r1;
        P = new YL0[]{r0, r1};
    }

    public static YL0 valueOf(String str) {
        return (YL0) Enum.valueOf(YL0.class, str);
    }

    public static YL0[] values() {
        return (YL0[]) P.clone();
    }
}
