package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GA2 {
    public static final GA2 N;
    public static final GA2 O;
    public static final GA2 P;
    public static final GA2 Q;
    public static final GA2 R;
    public static final /* synthetic */ GA2[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, GA2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, GA2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, GA2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, GA2] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, GA2] */
    static {
        ?? r0 = new Enum("MENU", 0);
        N = r0;
        ?? r1 = new Enum("LICENCE", 1);
        O = r1;
        ?? r2 = new Enum("ACCOUNT", 2);
        P = r2;
        ?? r3 = new Enum("CODE", 3);
        Q = r3;
        ?? r4 = new Enum("NEW_PIN", 4);
        R = r4;
        S = new GA2[]{r0, r1, r2, r3, r4};
    }

    public static GA2 valueOf(String str) {
        return (GA2) Enum.valueOf(GA2.class, str);
    }

    public static GA2[] values() {
        return (GA2[]) S.clone();
    }
}
