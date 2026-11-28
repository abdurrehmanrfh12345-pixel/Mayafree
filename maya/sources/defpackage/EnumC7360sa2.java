package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: sa2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7360sa2 {
    public static final EnumC7360sa2 N;
    public static final EnumC7360sa2 O;
    public static final EnumC7360sa2 P;
    public static final EnumC7360sa2 Q;
    public static final /* synthetic */ EnumC7360sa2[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, sa2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, sa2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, sa2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, sa2] */
    static {
        ?? r0 = new Enum("NOT_INSTALLED", 0);
        N = r0;
        ?? r1 = new Enum("INSTALLED", 1);
        O = r1;
        ?? r2 = new Enum("UPDATE", 2);
        P = r2;
        ?? r3 = new Enum("BUSY", 3);
        Q = r3;
        R = new EnumC7360sa2[]{r0, r1, r2, r3};
    }

    public static EnumC7360sa2 valueOf(String str) {
        return (EnumC7360sa2) Enum.valueOf(EnumC7360sa2.class, str);
    }

    public static EnumC7360sa2[] values() {
        return (EnumC7360sa2[]) R.clone();
    }
}
