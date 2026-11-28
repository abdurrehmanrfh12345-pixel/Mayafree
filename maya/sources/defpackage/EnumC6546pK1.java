package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: pK1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6546pK1 {
    public static final EnumC6546pK1 N;
    public static final EnumC6546pK1 O;
    public static final /* synthetic */ EnumC6546pK1[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, pK1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, pK1] */
    static {
        ?? r0 = new Enum("Ltr", 0);
        N = r0;
        ?? r1 = new Enum("Rtl", 1);
        O = r1;
        P = new EnumC6546pK1[]{r0, r1};
    }

    public static EnumC6546pK1 valueOf(String str) {
        return (EnumC6546pK1) Enum.valueOf(EnumC6546pK1.class, str);
    }

    public static EnumC6546pK1[] values() {
        return (EnumC6546pK1[]) P.clone();
    }
}
