package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: oD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6267oD0 {
    public static final EnumC6267oD0 N;
    public static final EnumC6267oD0 O;
    public static final /* synthetic */ EnumC6267oD0[] P;
    public static final /* synthetic */ C2980b50 Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, oD0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, oD0] */
    static {
        ?? r0 = new Enum("HINDI", 0);
        N = r0;
        ?? r1 = new Enum("BANGLA", 1);
        O = r1;
        EnumC6267oD0[] enumC6267oD0Arr = {r0, r1};
        P = enumC6267oD0Arr;
        Q = new C2980b50(enumC6267oD0Arr);
    }

    public static EnumC6267oD0 valueOf(String str) {
        return (EnumC6267oD0) Enum.valueOf(EnumC6267oD0.class, str);
    }

    public static EnumC6267oD0[] values() {
        return (EnumC6267oD0[]) P.clone();
    }
}
