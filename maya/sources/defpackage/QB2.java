package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class QB2 {
    public static final QB2 N;
    public static final QB2 O;
    public static final QB2 P;
    public static final /* synthetic */ QB2[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [QB2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [QB2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [QB2, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NOTHING", 0);
        N = r0;
        ?? r1 = new Enum("SELECTED", 1);
        O = r1;
        ?? r2 = new Enum("MOVED_ON", 2);
        P = r2;
        Q = new QB2[]{r0, r1, r2};
    }

    public static QB2 valueOf(String str) {
        return (QB2) Enum.valueOf(QB2.class, str);
    }

    public static QB2[] values() {
        return (QB2[]) Q.clone();
    }
}
