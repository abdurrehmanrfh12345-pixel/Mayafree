package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class R2 {
    public static final R2 N;
    public static final R2 O;
    public static final R2 P;
    public static final /* synthetic */ R2[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [R2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [R2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [R2, java.lang.Enum] */
    static {
        ?? r0 = new Enum("USER", 0);
        N = r0;
        ?? r1 = new Enum("MAYA", 1);
        O = r1;
        ?? r2 = new Enum("SYSTEM", 2);
        P = r2;
        Q = new R2[]{r0, r1, r2};
    }

    public static R2 valueOf(String str) {
        return (R2) Enum.valueOf(R2.class, str);
    }

    public static R2[] values() {
        return (R2[]) Q.clone();
    }
}
