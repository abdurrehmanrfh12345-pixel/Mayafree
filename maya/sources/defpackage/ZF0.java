package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ZF0 {
    public static final C3160bo0 P;
    public static final ZF0 Q;
    public static final ZF0 R;
    public static final ZF0 S;
    public static final ZF0 T;
    public static final ZF0 U;
    public static final ZF0 V;
    public static final /* synthetic */ ZF0[] W;
    public static final /* synthetic */ C2980b50 X;
    public final String N;
    public final String O;

    static {
        ZF0 zf0 = new ZF0(0, "NEW", "new", "New");
        Q = zf0;
        ZF0 zf02 = new ZF0(1, "CONTACTED", "contacted", "Contacted");
        R = zf02;
        ZF0 zf03 = new ZF0(2, "QUALIFIED", "qualified", "Qualified");
        S = zf03;
        ZF0 zf04 = new ZF0(3, "PROPOSAL", "proposal", "Proposal");
        T = zf04;
        ZF0 zf05 = new ZF0(4, "WON", "won", "Won");
        U = zf05;
        ZF0 zf06 = new ZF0(5, "LOST", "lost", "Lost");
        V = zf06;
        ZF0[] zf0Arr = {zf0, zf02, zf03, zf04, zf05, zf06};
        W = zf0Arr;
        X = new C2980b50(zf0Arr);
        P = new C3160bo0(2);
    }

    public ZF0(int i, String str, String str2, String str3) {
        this.N = str2;
        this.O = str3;
    }

    public static ZF0 valueOf(String str) {
        return (ZF0) Enum.valueOf(ZF0.class, str);
    }

    public static ZF0[] values() {
        return (ZF0[]) W.clone();
    }

    public final boolean a() {
        return this == U || this == V;
    }
}
