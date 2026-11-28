package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: eC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3758eC {
    public static final EnumC3758eC O;
    public static final EnumC3758eC P;
    public static final EnumC3758eC Q;
    public static final EnumC3758eC R;
    public static final EnumC3758eC S;
    public static final EnumC3758eC T;
    public static final /* synthetic */ EnumC3758eC[] U;
    public static final /* synthetic */ C2980b50 V;
    public final String N;

    static {
        EnumC3758eC enumC3758eC = new EnumC3758eC("RED", 0, "laal");
        O = enumC3758eC;
        EnumC3758eC enumC3758eC2 = new EnumC3758eC("BLUE", 1, "neela");
        P = enumC3758eC2;
        EnumC3758eC enumC3758eC3 = new EnumC3758eC("GREEN", 2, "hara");
        Q = enumC3758eC3;
        EnumC3758eC enumC3758eC4 = new EnumC3758eC("YELLOW", 3, "peela");
        R = enumC3758eC4;
        EnumC3758eC enumC3758eC5 = new EnumC3758eC("WHITE", 4, "safed");
        S = enumC3758eC5;
        EnumC3758eC enumC3758eC6 = new EnumC3758eC("BLACK", 5, "kaala");
        T = enumC3758eC6;
        EnumC3758eC[] enumC3758eCArr = {enumC3758eC, enumC3758eC2, enumC3758eC3, enumC3758eC4, enumC3758eC5, enumC3758eC6};
        U = enumC3758eCArr;
        V = new C2980b50(enumC3758eCArr);
    }

    public EnumC3758eC(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC3758eC valueOf(String str) {
        return (EnumC3758eC) Enum.valueOf(EnumC3758eC.class, str);
    }

    public static EnumC3758eC[] values() {
        return (EnumC3758eC[]) U.clone();
    }
}
