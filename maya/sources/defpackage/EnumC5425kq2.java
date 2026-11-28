package defpackage;

import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: kq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5425kq2 {
    public static final C3180bt0 O;
    public static final Set P;
    public static final EnumC5425kq2 Q;
    public static final EnumC5425kq2 R;
    public static final EnumC5425kq2 S;
    public static final EnumC5425kq2 T;
    public static final EnumC5425kq2 U;
    public static final EnumC5425kq2 V;
    public static final /* synthetic */ EnumC5425kq2[] W;
    public static final /* synthetic */ C2980b50 X;
    public final String N;

    static {
        EnumC5425kq2 enumC5425kq2 = new EnumC5425kq2("HINGLISH", 0, "hi-Latn");
        Q = enumC5425kq2;
        EnumC5425kq2 enumC5425kq22 = new EnumC5425kq2("ENGLISH", 1, "en");
        R = enumC5425kq22;
        EnumC5425kq2 enumC5425kq23 = new EnumC5425kq2("HINDI", 2, "hi");
        S = enumC5425kq23;
        EnumC5425kq2 enumC5425kq24 = new EnumC5425kq2("BANGLA", 3, "bn");
        T = enumC5425kq24;
        EnumC5425kq2 enumC5425kq25 = new EnumC5425kq2("URDU", 4, "ur");
        U = enumC5425kq25;
        EnumC5425kq2 enumC5425kq26 = new EnumC5425kq2("NEPALI", 5, "ne");
        V = enumC5425kq26;
        EnumC5425kq2[] enumC5425kq2Arr = {enumC5425kq2, enumC5425kq22, enumC5425kq23, enumC5425kq24, enumC5425kq25, enumC5425kq26};
        W = enumC5425kq2Arr;
        X = new C2980b50(enumC5425kq2Arr);
        O = new C3180bt0(17);
        P = AbstractC7835uU1.h("bho", "bgc", "raj", "mwr", "awa", "mag", "mai", "hne", "bns", "gbm", "kfy");
    }

    public EnumC5425kq2(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC5425kq2 valueOf(String str) {
        return (EnumC5425kq2) Enum.valueOf(EnumC5425kq2.class, str);
    }

    public static EnumC5425kq2[] values() {
        return (EnumC5425kq2[]) W.clone();
    }
}
