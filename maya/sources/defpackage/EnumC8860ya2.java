package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ya2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8860ya2 {
    public static final EnumC8860ya2 N;
    public static final EnumC8860ya2 O;
    public static final EnumC8860ya2 P;
    public static final /* synthetic */ EnumC8860ya2[] Q;
    public static final /* synthetic */ C2980b50 R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, ya2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, ya2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ya2] */
    static {
        ?? r0 = new Enum("FACEBOOK", 0);
        N = r0;
        ?? r1 = new Enum("INSTAGRAM", 1);
        O = r1;
        ?? r2 = new Enum("WHATSAPP", 2);
        P = r2;
        EnumC8860ya2[] enumC8860ya2Arr = {r0, r1, r2};
        Q = enumC8860ya2Arr;
        R = new C2980b50(enumC8860ya2Arr);
    }

    public static EnumC8860ya2 valueOf(String str) {
        return (EnumC8860ya2) Enum.valueOf(EnumC8860ya2.class, str);
    }

    public static EnumC8860ya2[] values() {
        return (EnumC8860ya2[]) Q.clone();
    }
}
