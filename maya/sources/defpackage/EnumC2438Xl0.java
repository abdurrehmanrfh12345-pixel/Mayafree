package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Xl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2438Xl0 {
    public static final EnumC2438Xl0 N;
    public static final EnumC2438Xl0 O;
    public static final EnumC2438Xl0 P;
    public static final /* synthetic */ EnumC2438Xl0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Xl0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Xl0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Xl0] */
    static {
        ?? r0 = new Enum("None", 0);
        N = r0;
        ?? r1 = new Enum("Selection", 1);
        O = r1;
        ?? r2 = new Enum("Cursor", 2);
        P = r2;
        Q = new EnumC2438Xl0[]{r0, r1, r2};
    }

    public static EnumC2438Xl0 valueOf(String str) {
        return (EnumC2438Xl0) Enum.valueOf(EnumC2438Xl0.class, str);
    }

    public static EnumC2438Xl0[] values() {
        return (EnumC2438Xl0[]) Q.clone();
    }
}
