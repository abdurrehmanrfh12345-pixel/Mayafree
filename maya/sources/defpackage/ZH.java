package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ZH {
    public static final ZH N;
    public static final ZH O;
    public static final ZH P;
    public static final ZH Q;
    public static final ZH R;
    public static final ZH S;
    public static final ZH T;
    public static final ZH U;
    public static final /* synthetic */ ZH[] V;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, ZH] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, ZH] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ZH] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, ZH] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, ZH] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, ZH] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, ZH] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, ZH] */
    static {
        ?? r0 = new Enum("THOUGHT", 0);
        N = r0;
        ?? r1 = new Enum("TEXT", 1);
        O = r1;
        ?? r2 = new Enum("CODE", 2);
        P = r2;
        ?? r3 = new Enum("TOOL", 3);
        Q = r3;
        ?? r4 = new Enum("OK", 4);
        R = r4;
        ?? r5 = new Enum("ERR", 5);
        S = r5;
        ?? r6 = new Enum("STATUS", 6);
        T = r6;
        ?? r7 = new Enum("WAIT", 7);
        U = r7;
        V = new ZH[]{r0, r1, r2, r3, r4, r5, r6, r7};
    }

    public static ZH valueOf(String str) {
        return (ZH) Enum.valueOf(ZH.class, str);
    }

    public static ZH[] values() {
        return (ZH[]) V.clone();
    }
}
