package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: dM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3550dM1 {
    public static final C3180bt0 O;
    public static final EnumC3550dM1 P;
    public static final EnumC3550dM1 Q;
    public static final EnumC3550dM1 R;
    public static final EnumC3550dM1 S;
    public static final /* synthetic */ EnumC3550dM1[] T;
    public static final /* synthetic */ C2980b50 U;
    public final String N;

    static {
        EnumC3550dM1 enumC3550dM1 = new EnumC3550dM1("PLAYING", 0, "playing");
        P = enumC3550dM1;
        EnumC3550dM1 enumC3550dM12 = new EnumC3550dM1("OVER", 1, "over");
        Q = enumC3550dM12;
        EnumC3550dM1 enumC3550dM13 = new EnumC3550dM1("ABORTED", 2, "aborted");
        R = enumC3550dM13;
        EnumC3550dM1 enumC3550dM14 = new EnumC3550dM1("LOBBY", 3, "lobby");
        S = enumC3550dM14;
        EnumC3550dM1[] enumC3550dM1Arr = {enumC3550dM1, enumC3550dM12, enumC3550dM13, enumC3550dM14};
        T = enumC3550dM1Arr;
        U = new C2980b50(enumC3550dM1Arr);
        O = new C3180bt0(12);
    }

    public EnumC3550dM1(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC3550dM1 valueOf(String str) {
        return (EnumC3550dM1) Enum.valueOf(EnumC3550dM1.class, str);
    }

    public static EnumC3550dM1[] values() {
        return (EnumC3550dM1[]) T.clone();
    }
}
