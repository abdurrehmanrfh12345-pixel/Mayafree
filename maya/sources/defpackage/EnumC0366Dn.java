package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Dn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0366Dn {
    public static final EnumC0366Dn N;
    public static final EnumC0366Dn O;
    public static final EnumC0366Dn P;
    public static final EnumC0366Dn Q;
    public static final /* synthetic */ EnumC0366Dn[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Dn] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Dn] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Dn] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Dn] */
    static {
        ?? r0 = new Enum("NOT_APPLICABLE", 0);
        N = r0;
        ?? r1 = new Enum("ALLOWED", 1);
        O = r1;
        ?? r2 = new Enum("DENIED", 2);
        P = r2;
        ?? r3 = new Enum("UNKNOWN", 3);
        Q = r3;
        R = new EnumC0366Dn[]{r0, r1, r2, r3};
    }

    public static EnumC0366Dn valueOf(String str) {
        return (EnumC0366Dn) Enum.valueOf(EnumC0366Dn.class, str);
    }

    public static EnumC0366Dn[] values() {
        return (EnumC0366Dn[]) R.clone();
    }
}
