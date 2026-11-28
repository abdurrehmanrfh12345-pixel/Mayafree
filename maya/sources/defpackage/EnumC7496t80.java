package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: t80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7496t80 {
    public static final UG P;
    public static final EnumC7496t80 Q;
    public static final EnumC7496t80 R;
    public static final EnumC7496t80 S;
    public static final /* synthetic */ EnumC7496t80[] T;
    public static final /* synthetic */ C2980b50 U;
    public final String N;
    public final long O;

    static {
        EnumC7496t80 enumC7496t80 = new EnumC7496t80(0, 0L, "EVERY_TIME", "every");
        Q = enumC7496t80;
        EnumC7496t80 enumC7496t802 = new EnumC7496t80(1, 60000L, "ONE_MIN", "1m");
        R = enumC7496t802;
        EnumC7496t80 enumC7496t803 = new EnumC7496t80(2, 300000L, "FIVE_MIN", "5m");
        S = enumC7496t803;
        EnumC7496t80[] enumC7496t80Arr = {enumC7496t80, enumC7496t802, enumC7496t803};
        T = enumC7496t80Arr;
        U = new C2980b50(enumC7496t80Arr);
        P = new UG(28);
    }

    public EnumC7496t80(int i, long j, String str, String str2) {
        this.N = str2;
        this.O = j;
    }

    public static EnumC7496t80 valueOf(String str) {
        return (EnumC7496t80) Enum.valueOf(EnumC7496t80.class, str);
    }

    public static EnumC7496t80[] values() {
        return (EnumC7496t80[]) T.clone();
    }
}
