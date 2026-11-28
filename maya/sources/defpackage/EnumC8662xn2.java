package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8662xn2 {
    public static final C2366Wt0 P;
    public static final EnumC8662xn2 Q;
    public static final /* synthetic */ EnumC8662xn2[] R;
    public static final /* synthetic */ C2980b50 S;
    public final String N;
    public final float O;

    static {
        EnumC8662xn2 enumC8662xn2 = new EnumC8662xn2("LOW", 0, 3.0f, "low");
        EnumC8662xn2 enumC8662xn22 = new EnumC8662xn2("MEDIUM", 1, 1.4f, "medium");
        Q = enumC8662xn22;
        EnumC8662xn2[] enumC8662xn2Arr = {enumC8662xn2, enumC8662xn22, new EnumC8662xn2("HIGH", 2, 0.6f, "high")};
        R = enumC8662xn2Arr;
        S = new C2980b50(enumC8662xn2Arr);
        P = new C2366Wt0(16);
    }

    public EnumC8662xn2(String str, int i, float f, String str2) {
        this.N = str2;
        this.O = f;
    }

    public static EnumC8662xn2 valueOf(String str) {
        return (EnumC8662xn2) Enum.valueOf(EnumC8662xn2.class, str);
    }

    public static EnumC8662xn2[] values() {
        return (EnumC8662xn2[]) R.clone();
    }
}
