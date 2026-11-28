package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: bA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2999bA {
    public static final C7363sb1 S;
    public static final EnumC2999bA T;
    public static final EnumC2999bA U;
    public static final EnumC2999bA V;
    public static final /* synthetic */ EnumC2999bA[] W;
    public static final /* synthetic */ C2980b50 X;
    public final String N;
    public final int O;
    public final long P;
    public final int Q;
    public final int R;

    static {
        EnumC2999bA enumC2999bA = new EnumC2999bA("EASY", 0, "easy", 24, 500L, 320, 110);
        T = enumC2999bA;
        EnumC2999bA enumC2999bA2 = new EnumC2999bA("MEDIUM", 1, "medium", 70, 1200L, 110, 50);
        U = enumC2999bA2;
        EnumC2999bA enumC2999bA3 = new EnumC2999bA("HARD", 2, "hard", 220, 2500L, 25, 15);
        V = enumC2999bA3;
        EnumC2999bA[] enumC2999bAArr = {enumC2999bA, enumC2999bA2, enumC2999bA3};
        W = enumC2999bAArr;
        X = new C2980b50(enumC2999bAArr);
        S = new C7363sb1(22, (byte) 0);
    }

    public EnumC2999bA(String str, int i, String str2, int i2, long j, int i3, int i4) {
        this.N = str2;
        this.O = i2;
        this.P = j;
        this.Q = i3;
        this.R = i4;
    }

    public static EnumC2999bA valueOf(String str) {
        return (EnumC2999bA) Enum.valueOf(EnumC2999bA.class, str);
    }

    public static EnumC2999bA[] values() {
        return (EnumC2999bA[]) W.clone();
    }
}
