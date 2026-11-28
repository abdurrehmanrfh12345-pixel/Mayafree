package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Sb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1879Sb1 {
    public static final C1310Mp0 P;
    public static final EnumC1879Sb1 Q;
    public static final EnumC1879Sb1 R;
    public static final EnumC1879Sb1 S;
    public static final /* synthetic */ EnumC1879Sb1[] T;
    public static final /* synthetic */ C2980b50 U;
    public final int N;
    public final int O;

    static {
        EnumC1879Sb1 enumC1879Sb1 = new EnumC1879Sb1(0, 5, 12, "MORNING");
        Q = enumC1879Sb1;
        EnumC1879Sb1 enumC1879Sb12 = new EnumC1879Sb1(1, 4, 10, "EARLY");
        R = enumC1879Sb12;
        EnumC1879Sb1 enumC1879Sb13 = new EnumC1879Sb1(2, 0, 24, "FIRST_UNLOCK");
        S = enumC1879Sb13;
        EnumC1879Sb1[] enumC1879Sb1Arr = {enumC1879Sb1, enumC1879Sb12, enumC1879Sb13};
        T = enumC1879Sb1Arr;
        U = new C2980b50(enumC1879Sb1Arr);
        P = new C1310Mp0(5);
    }

    public EnumC1879Sb1(int i, int i2, int i3, String str) {
        this.N = i2;
        this.O = i3;
    }

    public static EnumC1879Sb1 valueOf(String str) {
        return (EnumC1879Sb1) Enum.valueOf(EnumC1879Sb1.class, str);
    }

    public static EnumC1879Sb1[] values() {
        return (EnumC1879Sb1[]) T.clone();
    }
}
