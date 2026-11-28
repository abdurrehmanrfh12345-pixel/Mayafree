package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: rw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7197rw1 {
    public static final C3180bt0 P;
    public static final EnumC7197rw1 Q;
    public static final EnumC7197rw1 R;
    public static final /* synthetic */ EnumC7197rw1[] S;
    public static final /* synthetic */ C2980b50 T;
    public final String N;
    public final String O;

    static {
        EnumC7197rw1 enumC7197rw1 = new EnumC7197rw1(0, "INSTAGRAM", "com.instagram.android", "Instagram");
        Q = enumC7197rw1;
        EnumC7197rw1 enumC7197rw12 = new EnumC7197rw1(1, "FACEBOOK", "com.facebook.katana", "Facebook");
        R = enumC7197rw12;
        EnumC7197rw1[] enumC7197rw1Arr = {enumC7197rw1, enumC7197rw12};
        S = enumC7197rw1Arr;
        T = new C2980b50(enumC7197rw1Arr);
        P = new C3180bt0(8);
    }

    public EnumC7197rw1(int i, String str, String str2, String str3) {
        this.N = str2;
        this.O = str3;
    }

    public static EnumC7197rw1 valueOf(String str) {
        return (EnumC7197rw1) Enum.valueOf(EnumC7197rw1.class, str);
    }

    public static EnumC7197rw1[] values() {
        return (EnumC7197rw1[]) S.clone();
    }
}
