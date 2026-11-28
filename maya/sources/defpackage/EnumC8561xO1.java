package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8561xO1 {
    public static final C3160bo0 O;
    public static final EnumC8561xO1 P;
    public static final EnumC8561xO1 Q;
    public static final /* synthetic */ EnumC8561xO1[] R;
    public static final /* synthetic */ C2980b50 S;
    public final String N;

    static {
        EnumC8561xO1 enumC8561xO1 = new EnumC8561xO1("TASK", 0, "task");
        P = enumC8561xO1;
        EnumC8561xO1 enumC8561xO12 = new EnumC8561xO1("WAKEUP", 1, "wakeup");
        Q = enumC8561xO12;
        EnumC8561xO1[] enumC8561xO1Arr = {enumC8561xO1, enumC8561xO12};
        R = enumC8561xO1Arr;
        S = new C2980b50(enumC8561xO1Arr);
        O = new C3160bo0(13);
    }

    public EnumC8561xO1(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC8561xO1 valueOf(String str) {
        return (EnumC8561xO1) Enum.valueOf(EnumC8561xO1.class, str);
    }

    public static EnumC8561xO1[] values() {
        return (EnumC8561xO1[]) R.clone();
    }
}
