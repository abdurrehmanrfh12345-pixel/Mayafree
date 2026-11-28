package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Hz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0831Hz0 {
    public static final C0779Hm0 P;
    public static final EnumC0831Hz0 Q;
    public static final EnumC0831Hz0 R;
    public static final EnumC0831Hz0 S;
    public static final EnumC0831Hz0 T;
    public static final EnumC0831Hz0 U;
    public static final EnumC0831Hz0 V;
    public static final EnumC0831Hz0 W;
    public static final /* synthetic */ EnumC0831Hz0[] X;
    public static final /* synthetic */ C2980b50 Y;
    public final String N;
    public final boolean O;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, Hm0] */
    static {
        EnumC0831Hz0 enumC0831Hz0 = new EnumC0831Hz0(0, "SENDING", "", false);
        Q = enumC0831Hz0;
        EnumC0831Hz0 enumC0831Hz02 = new EnumC0831Hz0(1, "RINGING", "ringing", false);
        R = enumC0831Hz02;
        EnumC0831Hz0 enumC0831Hz03 = new EnumC0831Hz0(2, "NOT_REACHED", "not_reached", false);
        S = enumC0831Hz03;
        EnumC0831Hz0 enumC0831Hz04 = new EnumC0831Hz0(3, "ACCEPTED", "accepted", true);
        T = enumC0831Hz04;
        EnumC0831Hz0 enumC0831Hz05 = new EnumC0831Hz0(4, "DECLINED", "declined", true);
        U = enumC0831Hz05;
        EnumC0831Hz0 enumC0831Hz06 = new EnumC0831Hz0(5, "EXPIRED", "expired", true);
        V = enumC0831Hz06;
        EnumC0831Hz0 enumC0831Hz07 = new EnumC0831Hz0(6, "CANCELLED", "cancelled", true);
        EnumC0831Hz0 enumC0831Hz08 = new EnumC0831Hz0(7, "FAILED", "", true);
        W = enumC0831Hz08;
        EnumC0831Hz0[] enumC0831Hz0Arr = {enumC0831Hz0, enumC0831Hz02, enumC0831Hz03, enumC0831Hz04, enumC0831Hz05, enumC0831Hz06, enumC0831Hz07, enumC0831Hz08};
        X = enumC0831Hz0Arr;
        Y = new C2980b50(enumC0831Hz0Arr);
        P = new Object();
    }

    public EnumC0831Hz0(int i, String str, String str2, boolean z) {
        this.N = str2;
        this.O = z;
    }

    public static EnumC0831Hz0 valueOf(String str) {
        return (EnumC0831Hz0) Enum.valueOf(EnumC0831Hz0.class, str);
    }

    public static EnumC0831Hz0[] values() {
        return (EnumC0831Hz0[]) X.clone();
    }
}
