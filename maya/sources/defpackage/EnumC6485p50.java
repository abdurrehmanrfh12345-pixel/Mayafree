package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: p50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6485p50 {
    public static final EnumC6485p50 N;
    public static final EnumC6485p50 O;
    public static final EnumC6485p50 P;
    public static final EnumC6485p50 Q;
    public static final /* synthetic */ EnumC6485p50[] R;
    public static final /* synthetic */ C2980b50 S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, p50] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, p50] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, p50] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, p50] */
    static {
        ?? r0 = new Enum("POWER", 0);
        N = r0;
        ?? r1 = new Enum("AUDIO", 1);
        O = r1;
        ?? r2 = new Enum("NETWORK", 2);
        P = r2;
        ?? r3 = new Enum("SYSTEM", 3);
        Q = r3;
        EnumC6485p50[] enumC6485p50Arr = {r0, r1, r2, r3};
        R = enumC6485p50Arr;
        S = new C2980b50(enumC6485p50Arr);
    }

    public static EnumC6485p50 valueOf(String str) {
        return (EnumC6485p50) Enum.valueOf(EnumC6485p50.class, str);
    }

    public static EnumC6485p50[] values() {
        return (EnumC6485p50[]) R.clone();
    }
}
