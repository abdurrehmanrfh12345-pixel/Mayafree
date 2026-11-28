package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class W61 {
    public static final W61 N;
    public static final W61 O;
    public static final W61 P;
    public static final /* synthetic */ W61[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [W61, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [W61, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [W61, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NONE", 0);
        N = r0;
        ?? r1 = new Enum("SKIPPED", 1);
        O = r1;
        ?? r2 = new Enum("UNSKIPPABLE", 2);
        P = r2;
        Q = new W61[]{r0, r1, r2};
    }

    public static W61 valueOf(String str) {
        return (W61) Enum.valueOf(W61.class, str);
    }

    public static W61[] values() {
        return (W61[]) Q.clone();
    }
}
