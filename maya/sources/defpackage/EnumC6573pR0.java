package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: pR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6573pR0 {
    public static final C5435kt0 O;
    public static final EnumC6573pR0 P;
    public static final EnumC6573pR0 Q;
    public static final EnumC6573pR0 R;
    public static final /* synthetic */ EnumC6573pR0[] S;
    public static final /* synthetic */ C2980b50 T;
    public final String N;

    static {
        EnumC6573pR0 enumC6573pR0 = new EnumC6573pR0("UNKNOWN", 0, "unknown");
        P = enumC6573pR0;
        EnumC6573pR0 enumC6573pR02 = new EnumC6573pR0("LICENSED", 1, "licensed");
        Q = enumC6573pR02;
        EnumC6573pR0 enumC6573pR03 = new EnumC6573pR0("UNLICENSED", 2, "unlicensed");
        R = enumC6573pR03;
        EnumC6573pR0[] enumC6573pR0Arr = {enumC6573pR0, enumC6573pR02, enumC6573pR03};
        S = enumC6573pR0Arr;
        T = new C2980b50(enumC6573pR0Arr);
        O = new C5435kt0(3);
    }

    public EnumC6573pR0(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC6573pR0 valueOf(String str) {
        return (EnumC6573pR0) Enum.valueOf(EnumC6573pR0.class, str);
    }

    public static EnumC6573pR0[] values() {
        return (EnumC6573pR0[]) S.clone();
    }
}
