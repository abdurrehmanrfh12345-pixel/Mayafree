package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a22, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2719a22 {
    public static final EnumC2719a22 N;
    public static final EnumC2719a22 O;
    public static final EnumC2719a22 P;
    public static final EnumC2719a22 Q;
    public static final EnumC2719a22 R;
    public static final /* synthetic */ EnumC2719a22[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [a22, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [a22, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [a22, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [a22, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [a22, java.lang.Enum] */
    static {
        ?? r0 = new Enum("LAN", 0);
        N = r0;
        ?? r1 = new Enum("BLUETOOTH", 1);
        O = r1;
        ?? r2 = new Enum("CLOUD", 2);
        P = r2;
        ?? r3 = new Enum("OFFLINE", 3);
        Q = r3;
        ?? r4 = new Enum("UNKNOWN", 4);
        R = r4;
        S = new EnumC2719a22[]{r0, r1, r2, r3, r4};
    }

    public static EnumC2719a22 valueOf(String str) {
        return (EnumC2719a22) Enum.valueOf(EnumC2719a22.class, str);
    }

    public static EnumC2719a22[] values() {
        return (EnumC2719a22[]) S.clone();
    }
}
