package defpackage;

import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Dt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0392Dt1 {
    public static final C0555Fi0 O;
    public static final Map P;
    public static final EnumC0392Dt1 Q;
    public static final EnumC0392Dt1 R;
    public static final EnumC0392Dt1 S;
    public static final EnumC0392Dt1 T;
    public static final /* synthetic */ EnumC0392Dt1[] U;
    public static final /* synthetic */ C2980b50 V;
    public final String N;

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, Fi0] */
    static {
        EnumC0392Dt1 enumC0392Dt1 = new EnumC0392Dt1("MAYA", 0, "maya");
        Q = enumC0392Dt1;
        EnumC0392Dt1 enumC0392Dt12 = new EnumC0392Dt1("FRIDAY", 1, "friday");
        R = enumC0392Dt12;
        EnumC0392Dt1 enumC0392Dt13 = new EnumC0392Dt1("VENOM", 2, "venom");
        S = enumC0392Dt13;
        EnumC0392Dt1 enumC0392Dt14 = new EnumC0392Dt1("JARVIS", 3, "jarvis");
        T = enumC0392Dt14;
        EnumC0392Dt1[] enumC0392Dt1Arr = {enumC0392Dt1, enumC0392Dt12, enumC0392Dt13, enumC0392Dt14};
        U = enumC0392Dt1Arr;
        V = new C2980b50(enumC0392Dt1Arr);
        O = new Object();
        P = CP0.f(new C1727Qp1("gf_maya", enumC0392Dt1), new C1727Qp1("pro_maya", enumC0392Dt12));
    }

    public EnumC0392Dt1(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC0392Dt1 valueOf(String str) {
        return (EnumC0392Dt1) Enum.valueOf(EnumC0392Dt1.class, str);
    }

    public static EnumC0392Dt1[] values() {
        return (EnumC0392Dt1[]) U.clone();
    }
}
