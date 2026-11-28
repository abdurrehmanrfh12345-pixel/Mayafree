package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: An2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0057An2 {
    public static final C0555Fi0 O;
    public static final EnumC0057An2 P;
    public static final EnumC0057An2 Q;
    public static final EnumC0057An2 R;
    public static final EnumC0057An2 S;
    public static final EnumC0057An2 T;
    public static final /* synthetic */ EnumC0057An2[] U;
    public static final /* synthetic */ C2980b50 V;
    public final String N;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, Fi0] */
    static {
        EnumC0057An2 enumC0057An2 = new EnumC0057An2("SCREEN_ON", 0, "screen_on");
        P = enumC0057An2;
        EnumC0057An2 enumC0057An22 = new EnumC0057An2("MOTION", 1, "motion");
        Q = enumC0057An22;
        EnumC0057An2 enumC0057An23 = new EnumC0057An2("UNPLUGGED", 2, "unplugged");
        R = enumC0057An23;
        EnumC0057An2 enumC0057An24 = new EnumC0057An2("WRONG_VOICE", 3, "wrong_voice");
        S = enumC0057An24;
        EnumC0057An2 enumC0057An25 = new EnumC0057An2("UNLOCKED", 4, "unlocked");
        T = enumC0057An25;
        EnumC0057An2[] enumC0057An2Arr = {enumC0057An2, enumC0057An22, enumC0057An23, enumC0057An24, enumC0057An25};
        U = enumC0057An2Arr;
        V = new C2980b50(enumC0057An2Arr);
        O = new Object();
    }

    public EnumC0057An2(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC0057An2 valueOf(String str) {
        return (EnumC0057An2) Enum.valueOf(EnumC0057An2.class, str);
    }

    public static EnumC0057An2[] values() {
        return (EnumC0057An2[]) U.clone();
    }
}
