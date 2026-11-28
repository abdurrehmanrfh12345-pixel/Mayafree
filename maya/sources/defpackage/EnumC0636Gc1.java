package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Gc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0636Gc1 {
    public static final C3180bt0 N;
    public static final EnumC0636Gc1 O;
    public static final EnumC0636Gc1 P;
    public static final EnumC0636Gc1 Q;
    public static final EnumC0636Gc1 R;
    public static final EnumC0636Gc1 S;
    public static final /* synthetic */ EnumC0636Gc1[] T;
    public static final /* synthetic */ C2980b50 U;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Gc1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Gc1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Gc1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Gc1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, Gc1] */
    static {
        ?? r0 = new Enum("BEST", 0);
        O = r0;
        ?? r1 = new Enum("GOOD", 1);
        P = r1;
        ?? r2 = new Enum("INACCURACY", 2);
        Q = r2;
        ?? r3 = new Enum("MISTAKE", 3);
        R = r3;
        ?? r4 = new Enum("BLUNDER", 4);
        S = r4;
        EnumC0636Gc1[] enumC0636Gc1Arr = {r0, r1, r2, r3, r4};
        T = enumC0636Gc1Arr;
        U = new C2980b50(enumC0636Gc1Arr);
        N = new C3180bt0(5);
    }

    public static EnumC0636Gc1 valueOf(String str) {
        return (EnumC0636Gc1) Enum.valueOf(EnumC0636Gc1.class, str);
    }

    public static EnumC0636Gc1[] values() {
        return (EnumC0636Gc1[]) T.clone();
    }
}
