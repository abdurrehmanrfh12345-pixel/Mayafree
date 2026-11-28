package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class L61 {
    public static final L61 N;
    public static final L61 O;
    public static final L61 P;
    public static final L61 Q;
    public static final L61 R;
    public static final L61 S;
    public static final /* synthetic */ L61[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, L61] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, L61] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, L61] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, L61] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, L61] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, L61] */
    static {
        ?? r0 = new Enum("PLAY", 0);
        N = r0;
        ?? r1 = new Enum("PAUSE", 1);
        O = r1;
        ?? r2 = new Enum("TOGGLE", 2);
        P = r2;
        ?? r3 = new Enum("NEXT", 3);
        Q = r3;
        ?? r4 = new Enum("PREVIOUS", 4);
        R = r4;
        ?? r5 = new Enum("STOP", 5);
        S = r5;
        T = new L61[]{r0, r1, r2, r3, r4, r5};
    }

    public static L61 valueOf(String str) {
        return (L61) Enum.valueOf(L61.class, str);
    }

    public static L61[] values() {
        return (L61[]) T.clone();
    }
}
