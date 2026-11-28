package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Uu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2163Uu1 {
    public static final C3160bo0 O;
    public static final EnumC2163Uu1 P;
    public static final EnumC2163Uu1 Q;
    public static final /* synthetic */ EnumC2163Uu1[] R;
    public static final /* synthetic */ C2980b50 S;
    public final String N;

    static {
        EnumC2163Uu1 enumC2163Uu1 = new EnumC2163Uu1("DIGITS", 0, "digits");
        P = enumC2163Uu1;
        EnumC2163Uu1 enumC2163Uu12 = new EnumC2163Uu1("TEXT", 1, "text");
        Q = enumC2163Uu12;
        EnumC2163Uu1[] enumC2163Uu1Arr = {enumC2163Uu1, enumC2163Uu12};
        R = enumC2163Uu1Arr;
        S = new C2980b50(enumC2163Uu1Arr);
        O = new C3160bo0(8);
    }

    public EnumC2163Uu1(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC2163Uu1 valueOf(String str) {
        return (EnumC2163Uu1) Enum.valueOf(EnumC2163Uu1.class, str);
    }

    public static EnumC2163Uu1[] values() {
        return (EnumC2163Uu1[]) R.clone();
    }
}
