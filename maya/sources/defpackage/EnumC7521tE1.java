package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: tE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7521tE1 {
    public static final C2566Yr0 O;
    public static final EnumC7521tE1 P;
    public static final EnumC7521tE1 Q;
    public static final EnumC7521tE1 R;
    public static final /* synthetic */ EnumC7521tE1[] S;
    public static final /* synthetic */ C2980b50 T;
    public final String N;

    /* JADX WARN: Type inference failed for: r0v2, types: [Yr0, java.lang.Object] */
    static {
        EnumC7521tE1 enumC7521tE1 = new EnumC7521tE1("DARK", 0, "dark");
        P = enumC7521tE1;
        EnumC7521tE1 enumC7521tE12 = new EnumC7521tE1("LIGHT", 1, "light");
        Q = enumC7521tE12;
        EnumC7521tE1 enumC7521tE13 = new EnumC7521tE1("GRADIENT", 2, "gradient");
        R = enumC7521tE13;
        EnumC7521tE1[] enumC7521tE1Arr = {enumC7521tE1, enumC7521tE12, enumC7521tE13};
        S = enumC7521tE1Arr;
        T = new C2980b50(enumC7521tE1Arr);
        O = new Object();
    }

    public EnumC7521tE1(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC7521tE1 valueOf(String str) {
        return (EnumC7521tE1) Enum.valueOf(EnumC7521tE1.class, str);
    }

    public static EnumC7521tE1[] values() {
        return (EnumC7521tE1[]) S.clone();
    }
}
