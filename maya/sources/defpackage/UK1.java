package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class UK1 {
    public static final C2566Yr0 O;
    public static final UK1 P;
    public static final UK1 Q;
    public static final UK1 R;
    public static final UK1 S;
    public static final UK1 T;
    public static final UK1 U;
    public static final /* synthetic */ UK1[] V;
    public static final /* synthetic */ C2980b50 W;
    public final String N;

    /* JADX WARN: Type inference failed for: r0v2, types: [Yr0, java.lang.Object] */
    static {
        UK1 uk1 = new UK1("CENTRE", 0, "centre");
        P = uk1;
        UK1 uk12 = new UK1("ACTION", 1, "action");
        Q = uk12;
        UK1 uk13 = new UK1("SIDE_FLICK", 2, "side_flick");
        R = uk13;
        UK1 uk14 = new UK1("MID_START", 3, "mid_start");
        S = uk14;
        UK1 uk15 = new UK1("RIGHT_DRAG", 4, "right_drag");
        T = uk15;
        UK1 uk16 = new UK1("FULL_SLOW", 5, "full_slow");
        U = uk16;
        UK1[] uk1Arr = {uk1, uk12, uk13, uk14, uk15, uk16};
        V = uk1Arr;
        W = new C2980b50(uk1Arr);
        O = new Object();
    }

    public UK1(String str, int i, String str2) {
        this.N = str2;
    }

    public static UK1 valueOf(String str) {
        return (UK1) Enum.valueOf(UK1.class, str);
    }

    public static UK1[] values() {
        return (UK1[]) V.clone();
    }
}
