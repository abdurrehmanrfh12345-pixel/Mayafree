package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RB2 {
    public static final RB2 N;
    public static final RB2 O;
    public static final RB2 P;
    public static final /* synthetic */ RB2[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [RB2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [RB2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [RB2, java.lang.Enum] */
    static {
        ?? r0 = new Enum("PICKER", 0);
        N = r0;
        ?? r1 = new Enum("PREVIEW", 1);
        O = r1;
        ?? r2 = new Enum("CHAT", 2);
        P = r2;
        Q = new RB2[]{r0, r1, r2};
    }

    public static RB2 valueOf(String str) {
        return (RB2) Enum.valueOf(RB2.class, str);
    }

    public static RB2[] values() {
        return (RB2[]) Q.clone();
    }
}
