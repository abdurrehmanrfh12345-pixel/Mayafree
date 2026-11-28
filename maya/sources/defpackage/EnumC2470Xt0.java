package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Xt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2470Xt0 {
    public static final C2366Wt0 O;
    public static final EnumC2470Xt0 P;
    public static final EnumC2470Xt0 Q;
    public static final /* synthetic */ EnumC2470Xt0[] R;
    public static final /* synthetic */ C2980b50 S;
    public final String N;

    static {
        EnumC2470Xt0 enumC2470Xt0 = new EnumC2470Xt0("SENT", 0, "sent");
        P = enumC2470Xt0;
        EnumC2470Xt0 enumC2470Xt02 = new EnumC2470Xt0("FELL_BACK", 1, "fell_back");
        Q = enumC2470Xt02;
        EnumC2470Xt0[] enumC2470Xt0Arr = {enumC2470Xt0, enumC2470Xt02};
        R = enumC2470Xt0Arr;
        S = new C2980b50(enumC2470Xt0Arr);
        O = new C2366Wt0(0);
    }

    public EnumC2470Xt0(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC2470Xt0 valueOf(String str) {
        return (EnumC2470Xt0) Enum.valueOf(EnumC2470Xt0.class, str);
    }

    public static EnumC2470Xt0[] values() {
        return (EnumC2470Xt0[]) R.clone();
    }
}
