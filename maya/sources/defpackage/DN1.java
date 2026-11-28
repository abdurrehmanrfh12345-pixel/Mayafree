package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DN1 {
    public static final DN1 N;
    public static final DN1 O;
    public static final DN1 P;
    public static final DN1 Q;
    public static final DN1 R;
    public static final /* synthetic */ DN1[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, DN1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, DN1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, DN1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, DN1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, DN1] */
    static {
        ?? r0 = new Enum("TopBar", 0);
        N = r0;
        ?? r1 = new Enum("MainContent", 1);
        O = r1;
        ?? r2 = new Enum("Snackbar", 2);
        P = r2;
        ?? r3 = new Enum("Fab", 3);
        Q = r3;
        ?? r4 = new Enum("BottomBar", 4);
        R = r4;
        S = new DN1[]{r0, r1, r2, r3, r4};
    }

    public static DN1 valueOf(String str) {
        return (DN1) Enum.valueOf(DN1.class, str);
    }

    public static DN1[] values() {
        return (DN1[]) S.clone();
    }
}
