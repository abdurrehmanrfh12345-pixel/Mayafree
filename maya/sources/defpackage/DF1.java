package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DF1 {
    public static final DF1 N;
    public static final DF1 O;
    public static final DF1 P;
    public static final DF1 Q;
    public static final DF1 R;
    public static final DF1 S;
    public static final DF1 T;
    public static final DF1 U;
    public static final DF1 V;
    public static final /* synthetic */ DF1[] W;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, DF1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, DF1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, DF1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, DF1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, DF1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, DF1] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, DF1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, DF1] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, DF1] */
    static {
        ?? r0 = new Enum("CONFIGURING", 0);
        N = r0;
        ?? r1 = new Enum("PENDING_RECORDING", 1);
        O = r1;
        ?? r2 = new Enum("PENDING_PAUSED", 2);
        P = r2;
        ?? r3 = new Enum("IDLING", 3);
        Q = r3;
        ?? r4 = new Enum("RECORDING", 4);
        R = r4;
        ?? r5 = new Enum("PAUSED", 5);
        S = r5;
        ?? r6 = new Enum("STOPPING", 6);
        T = r6;
        ?? r7 = new Enum("RESETTING", 7);
        U = r7;
        ?? r8 = new Enum("ERROR", 8);
        V = r8;
        W = new DF1[]{r0, r1, r2, r3, r4, r5, r6, r7, r8};
    }

    public static DF1 valueOf(String str) {
        return (DF1) Enum.valueOf(DF1.class, str);
    }

    public static DF1[] values() {
        return (DF1[]) W.clone();
    }
}
