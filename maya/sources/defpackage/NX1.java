package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class NX1 {
    public static final NX1 N;
    public static final NX1 O;
    public static final NX1 P;
    public static final NX1 Q;
    public static final NX1 R;
    public static final NX1 S;
    public static final NX1 T;
    public static final NX1 U;
    public static final NX1 V;
    public static final NX1 W;
    public static final /* synthetic */ NX1[] X;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, NX1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, NX1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, NX1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, NX1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, NX1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, NX1] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, NX1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, NX1] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, NX1] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, NX1] */
    static {
        ?? r0 = new Enum("MIC", 0);
        N = r0;
        ?? r1 = new Enum("NOTIFICATIONS", 1);
        O = r1;
        ?? r2 = new Enum("CAMERA", 2);
        P = r2;
        ?? r3 = new Enum("PHONE", 3);
        Q = r3;
        ?? r4 = new Enum("CONTACTS", 4);
        R = r4;
        ?? r5 = new Enum("SMS", 5);
        S = r5;
        ?? r6 = new Enum("LOCATION", 6);
        T = r6;
        ?? r7 = new Enum("MEDIA", 7);
        U = r7;
        ?? r8 = new Enum("CALLS", 8);
        V = r8;
        ?? r9 = new Enum("BLUETOOTH", 9);
        W = r9;
        X = new NX1[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9};
    }

    public static NX1 valueOf(String str) {
        return (NX1) Enum.valueOf(NX1.class, str);
    }

    public static NX1[] values() {
        return (NX1[]) X.clone();
    }
}
