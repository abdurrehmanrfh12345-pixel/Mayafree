package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class M82 {
    public static final M82 N;
    public static final M82 O;
    public static final M82 P;
    public static final /* synthetic */ M82[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, M82] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, M82] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, M82] */
    static {
        ?? r0 = new Enum("TAKE", 0);
        N = r0;
        ?? r1 = new Enum("PASS", 1);
        O = r1;
        ?? r2 = new Enum("STOP", 2);
        P = r2;
        Q = new M82[]{r0, r1, r2};
    }

    public static M82 valueOf(String str) {
        return (M82) Enum.valueOf(M82.class, str);
    }

    public static M82[] values() {
        return (M82[]) Q.clone();
    }
}
