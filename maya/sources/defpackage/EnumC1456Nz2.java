package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Nz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1456Nz2 {
    public static final EnumC1456Nz2 N;
    public static final EnumC1456Nz2 O;
    public static final EnumC1456Nz2 P;
    public static final /* synthetic */ EnumC1456Nz2[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Nz2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Nz2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Nz2] */
    static {
        ?? r0 = new Enum("REMOVED", 0);
        N = r0;
        ?? r1 = new Enum("REFUSED", 1);
        O = r1;
        ?? r2 = new Enum("NOTHING_TO_REMOVE", 2);
        P = r2;
        Q = new EnumC1456Nz2[]{r0, r1, r2};
    }

    public static EnumC1456Nz2 valueOf(String str) {
        return (EnumC1456Nz2) Enum.valueOf(EnumC1456Nz2.class, str);
    }

    public static EnumC1456Nz2[] values() {
        return (EnumC1456Nz2[]) Q.clone();
    }
}
