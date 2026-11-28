package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MJ0 {
    public static final C3180bt0 O;
    public static final MJ0 P;
    public static final MJ0 Q;
    public static final /* synthetic */ MJ0[] R;
    public static final /* synthetic */ C2980b50 S;
    public final String N;

    static {
        MJ0 mj0 = new MJ0("TERMUX", 0, "termux");
        P = mj0;
        MJ0 mj02 = new MJ0("UBUNTU", 1, "ubuntu");
        Q = mj02;
        MJ0[] mj0Arr = {mj0, mj02};
        R = mj0Arr;
        S = new C2980b50(mj0Arr);
        O = new C3180bt0(2);
    }

    public MJ0(String str, int i, String str2) {
        this.N = str2;
    }

    public static MJ0 valueOf(String str) {
        return (MJ0) Enum.valueOf(MJ0.class, str);
    }

    public static MJ0[] values() {
        return (MJ0[]) R.clone();
    }
}
