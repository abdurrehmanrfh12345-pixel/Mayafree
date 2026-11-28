package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5114jb2 {
    public static final C0779Hm0 O;
    public static final EnumC5114jb2 P;
    public static final EnumC5114jb2 Q;
    public static final /* synthetic */ EnumC5114jb2[] R;
    public static final /* synthetic */ C2980b50 S;
    public final String N;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, Hm0] */
    static {
        EnumC5114jb2 enumC5114jb2 = new EnumC5114jb2("BEST_FIRST", 0, "failover");
        Q = enumC5114jb2;
        EnumC5114jb2 enumC5114jb22 = new EnumC5114jb2("RANKED", 1, "ranked");
        EnumC5114jb2[] enumC5114jb2Arr = {enumC5114jb2, enumC5114jb22, new EnumC5114jb2("PARALLEL", 2, "parallel")};
        R = enumC5114jb2Arr;
        S = new C2980b50(enumC5114jb2Arr);
        O = new Object();
        P = enumC5114jb22;
    }

    public EnumC5114jb2(String str, int i, String str2) {
        this.N = str2;
    }

    public static EnumC5114jb2 valueOf(String str) {
        return (EnumC5114jb2) Enum.valueOf(EnumC5114jb2.class, str);
    }

    public static EnumC5114jb2[] values() {
        return (EnumC5114jb2[]) R.clone();
    }
}
