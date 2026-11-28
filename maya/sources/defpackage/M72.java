package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class M72 {
    public static final M72 N;
    public static final M72 O;
    public static final M72 P;
    public static final M72 Q;
    public static final /* synthetic */ M72[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, M72] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, M72] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, M72] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, M72] */
    static {
        ?? r0 = new Enum("ON", 0);
        N = r0;
        ?? r1 = new Enum("OFF", 1);
        O = r1;
        ?? r2 = new Enum("UNKNOWN", 2);
        P = r2;
        ?? r3 = new Enum("NOT_SPEAKER", 3);
        Q = r3;
        R = new M72[]{r0, r1, r2, r3};
    }

    public static M72 valueOf(String str) {
        return (M72) Enum.valueOf(M72.class, str);
    }

    public static M72[] values() {
        return (M72[]) R.clone();
    }
}
