package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PM0 {
    public static final C2366Wt0 P;
    public static final PM0 Q;
    public static final PM0 R;
    public static final PM0 S;
    public static final PM0 T;
    public static final /* synthetic */ PM0[] U;
    public static final /* synthetic */ C2980b50 V;
    public final char N;
    public final String O;

    static {
        PM0 pm0 = new PM0("RED", 0, 'R', "red");
        Q = pm0;
        PM0 pm02 = new PM0("GREEN", 1, 'G', "green");
        R = pm02;
        PM0 pm03 = new PM0("YELLOW", 2, 'Y', "yellow");
        S = pm03;
        PM0 pm04 = new PM0("BLUE", 3, 'B', "blue");
        T = pm04;
        PM0[] pm0Arr = {pm0, pm02, pm03, pm04};
        U = pm0Arr;
        V = new C2980b50(pm0Arr);
        P = new C2366Wt0(2);
    }

    public PM0(String str, int i, char c, String str2) {
        this.N = c;
        this.O = str2;
    }

    public static PM0 valueOf(String str) {
        return (PM0) Enum.valueOf(PM0.class, str);
    }

    public static PM0[] values() {
        return (PM0[]) U.clone();
    }
}
