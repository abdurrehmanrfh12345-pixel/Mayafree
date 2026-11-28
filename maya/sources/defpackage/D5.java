package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class D5 {
    public static final D5 N;
    public static final D5 O;
    public static final /* synthetic */ D5[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [D5, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [D5, java.lang.Enum] */
    static {
        ?? r0 = new Enum("DONE", 0);
        N = r0;
        ?? r1 = new Enum("RETRY", 1);
        O = r1;
        P = new D5[]{r0, r1};
    }

    public static D5 valueOf(String str) {
        return (D5) Enum.valueOf(D5.class, str);
    }

    public static D5[] values() {
        return (D5[]) P.clone();
    }
}
