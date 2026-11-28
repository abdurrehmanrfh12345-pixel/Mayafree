package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class NB1 {
    public static final C2566Yr0 O;
    public static final NB1 P;
    public static final NB1 Q;
    public static final NB1 R;
    public static final /* synthetic */ NB1[] S;
    public static final /* synthetic */ C2980b50 T;
    public final String N;

    /* JADX WARN: Type inference failed for: r0v2, types: [Yr0, java.lang.Object] */
    static {
        NB1 nb1 = new NB1("ONLINE", 0, "online");
        P = nb1;
        NB1 nb12 = new NB1("PLAYING", 1, "playing");
        Q = nb12;
        NB1 nb13 = new NB1("OFFLINE", 2, "offline");
        NB1 nb14 = new NB1("UNKNOWN", 3, "");
        R = nb14;
        NB1[] nb1Arr = {nb1, nb12, nb13, nb14};
        S = nb1Arr;
        T = new C2980b50(nb1Arr);
        O = new Object();
    }

    public NB1(String str, int i, String str2) {
        this.N = str2;
    }

    public static NB1 valueOf(String str) {
        return (NB1) Enum.valueOf(NB1.class, str);
    }

    public static NB1[] values() {
        return (NB1[]) S.clone();
    }
}
