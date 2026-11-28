package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class O40 {
    public static final O40 N;
    public static final O40 O;
    public static final O40 P;
    public static final /* synthetic */ O40[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, O40] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, O40] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, O40] */
    static {
        ?? r0 = new Enum("PreEnter", 0);
        N = r0;
        ?? r1 = new Enum("Visible", 1);
        O = r1;
        ?? r2 = new Enum("PostExit", 2);
        P = r2;
        Q = new O40[]{r0, r1, r2};
    }

    public static O40 valueOf(String str) {
        return (O40) Enum.valueOf(O40.class, str);
    }

    public static O40[] values() {
        return (O40[]) Q.clone();
    }
}
