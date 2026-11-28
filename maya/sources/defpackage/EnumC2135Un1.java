package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Un1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2135Un1 {
    public static final EnumC2135Un1 N;
    public static final EnumC2135Un1 O;
    public static final /* synthetic */ EnumC2135Un1[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Un1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Un1] */
    static {
        ?? r0 = new Enum("Vertical", 0);
        N = r0;
        ?? r1 = new Enum("Horizontal", 1);
        O = r1;
        P = new EnumC2135Un1[]{r0, r1};
    }

    public static EnumC2135Un1 valueOf(String str) {
        return (EnumC2135Un1) Enum.valueOf(EnumC2135Un1.class, str);
    }

    public static EnumC2135Un1[] values() {
        return (EnumC2135Un1[]) P.clone();
    }
}
