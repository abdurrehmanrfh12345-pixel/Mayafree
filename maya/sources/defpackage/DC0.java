package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DC0 {
    public static final DC0 O;
    public static final DC0 P;
    public static final DC0 Q;
    public static final DC0 R;
    public static final DC0 S;
    public static final /* synthetic */ DC0[] T;
    public static final /* synthetic */ C2980b50 U;
    public final String N;

    static {
        DC0 dc0 = new DC0("BUY", 0, "Hire / buy - service page aur ads ke liye");
        O = dc0;
        DC0 dc02 = new DC0("LOCAL", 1, "Local - Google Business Profile aur city pages ke liye");
        P = dc02;
        DC0 dc03 = new DC0("LEARN", 2, "Sawaal / how-to - blog, reels aur FAQ ke liye");
        Q = dc03;
        DC0 dc04 = new DC0("COMPARE", 3, "Compare / review - comparison aur testimonial content ke liye");
        R = dc04;
        DC0 dc05 = new DC0("OTHER", 4, "Related");
        S = dc05;
        DC0[] dc0Arr = {dc0, dc02, dc03, dc04, dc05};
        T = dc0Arr;
        U = new C2980b50(dc0Arr);
    }

    public DC0(String str, int i, String str2) {
        this.N = str2;
    }

    public static DC0 valueOf(String str) {
        return (DC0) Enum.valueOf(DC0.class, str);
    }

    public static DC0[] values() {
        return (DC0[]) T.clone();
    }
}
