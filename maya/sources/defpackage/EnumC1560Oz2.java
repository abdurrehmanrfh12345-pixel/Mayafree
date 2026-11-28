package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Oz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1560Oz2 {
    public static final EnumC1560Oz2 N;
    public static final EnumC1560Oz2 O;
    public static final EnumC1560Oz2 P;
    public static final EnumC1560Oz2 Q;
    public static final /* synthetic */ EnumC1560Oz2[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Oz2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Oz2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Oz2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Oz2] */
    static {
        ?? r0 = new Enum("OURS", 0);
        N = r0;
        ?? r1 = new Enum("OTHER", 1);
        O = r1;
        ?? r2 = new Enum("NONE", 2);
        P = r2;
        ?? r3 = new Enum("HIDDEN", 3);
        Q = r3;
        R = new EnumC1560Oz2[]{r0, r1, r2, r3};
    }

    public static EnumC1560Oz2 valueOf(String str) {
        return (EnumC1560Oz2) Enum.valueOf(EnumC1560Oz2.class, str);
    }

    public static EnumC1560Oz2[] values() {
        return (EnumC1560Oz2[]) R.clone();
    }
}
