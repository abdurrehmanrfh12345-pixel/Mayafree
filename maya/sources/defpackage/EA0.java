package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class EA0 {
    public static final EA0 N;
    public static final EA0 O;
    public static final EA0 P;
    public static final EA0 Q;
    public static final EA0 R;
    public static final EA0 S;
    public static final EA0 T;
    public static final EA0 U;
    public static final EA0 V;
    public static final EA0 W;
    public static final /* synthetic */ EA0[] X;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, EA0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, EA0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, EA0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, EA0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, EA0] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, EA0] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, EA0] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, EA0] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, EA0] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, EA0] */
    static {
        ?? r0 = new Enum("BEGIN_ARRAY", 0);
        N = r0;
        ?? r1 = new Enum("END_ARRAY", 1);
        O = r1;
        ?? r2 = new Enum("BEGIN_OBJECT", 2);
        P = r2;
        ?? r3 = new Enum("END_OBJECT", 3);
        Q = r3;
        ?? r4 = new Enum("NAME", 4);
        R = r4;
        ?? r5 = new Enum("STRING", 5);
        S = r5;
        ?? r6 = new Enum("NUMBER", 6);
        T = r6;
        ?? r7 = new Enum("BOOLEAN", 7);
        U = r7;
        ?? r8 = new Enum("NULL", 8);
        V = r8;
        ?? r9 = new Enum("END_DOCUMENT", 9);
        W = r9;
        X = new EA0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9};
    }

    public static EA0 valueOf(String str) {
        return (EA0) Enum.valueOf(EA0.class, str);
    }

    public static EA0[] values() {
        return (EA0[]) X.clone();
    }
}
