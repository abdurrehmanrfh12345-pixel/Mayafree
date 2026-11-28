package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class JY1 {
    public static final JY1 N;
    public static final JY1 O;
    public static final JY1 P;
    public static final /* synthetic */ JY1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [JY1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [JY1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [JY1, java.lang.Enum] */
    static {
        ?? r0 = new Enum("Hidden", 0);
        N = r0;
        ?? r1 = new Enum("Expanded", 1);
        O = r1;
        ?? r2 = new Enum("PartiallyExpanded", 2);
        P = r2;
        Q = new JY1[]{r0, r1, r2};
    }

    public static JY1 valueOf(String str) {
        return (JY1) Enum.valueOf(JY1.class, str);
    }

    public static JY1[] values() {
        return (JY1[]) Q.clone();
    }
}
