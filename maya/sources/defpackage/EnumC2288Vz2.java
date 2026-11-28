package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Vz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2288Vz2 {
    public static final C2566Yr0 O;
    public static final EnumC2288Vz2 P;
    public static final EnumC2288Vz2 Q;
    public static final EnumC2288Vz2 R;
    public static final EnumC2288Vz2 S;
    public static final /* synthetic */ EnumC2288Vz2[] T;
    public static final /* synthetic */ C2980b50 U;
    public final String N;

    /* JADX WARN: Type inference failed for: r0v2, types: [Yr0, java.lang.Object] */
    static {
        EnumC2288Vz2 enumC2288Vz2 = new EnumC2288Vz2("SCREEN_TEXT", 0, "screen_text");
        P = enumC2288Vz2;
        EnumC2288Vz2 enumC2288Vz22 = new EnumC2288Vz2("APP_OPENS", 1, "app_opens");
        Q = enumC2288Vz22;
        EnumC2288Vz2 enumC2288Vz23 = new EnumC2288Vz2("NOTIFICATION", 2, "notification");
        R = enumC2288Vz23;
        EnumC2288Vz2 enumC2288Vz24 = new EnumC2288Vz2("SCREEN_CHANGE", 3, "screen_change");
        S = enumC2288Vz24;
        EnumC2288Vz2[] enumC2288Vz2Arr = {enumC2288Vz2, enumC2288Vz22, enumC2288Vz23, enumC2288Vz24};
        T = enumC2288Vz2Arr;
        U = new C2980b50(enumC2288Vz2Arr);
        O = new Object();
    }

    public EnumC2288Vz2(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC2288Vz2 valueOf(String str) {
        return (EnumC2288Vz2) Enum.valueOf(EnumC2288Vz2.class, str);
    }

    public static EnumC2288Vz2[] values() {
        return (EnumC2288Vz2[]) T.clone();
    }
}
