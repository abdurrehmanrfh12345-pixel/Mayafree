package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: qg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6882qg {
    public static final C3841eW2 O;
    public static final EnumC6882qg P;
    public static final EnumC6882qg Q;
    public static final EnumC6882qg R;
    public static final /* synthetic */ EnumC6882qg[] S;
    public static final /* synthetic */ C2980b50 T;
    public final String N;

    static {
        EnumC6882qg enumC6882qg = new EnumC6882qg("HELP_NOT_PRIVATE", 0, "help");
        P = enumC6882qg;
        EnumC6882qg enumC6882qg2 = new EnumC6882qg("OWNER_ONLY", 1, "owner");
        Q = enumC6882qg2;
        EnumC6882qg enumC6882qg3 = new EnumC6882qg("WAKE_OFF", 2, "off");
        R = enumC6882qg3;
        EnumC6882qg[] enumC6882qgArr = {enumC6882qg, enumC6882qg2, enumC6882qg3};
        S = enumC6882qgArr;
        T = new C2980b50(enumC6882qgArr);
        O = new C3841eW2(18);
    }

    public EnumC6882qg(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC6882qg valueOf(String str) {
        return (EnumC6882qg) Enum.valueOf(EnumC6882qg.class, str);
    }

    public static EnumC6882qg[] values() {
        return (EnumC6882qg[]) S.clone();
    }
}
