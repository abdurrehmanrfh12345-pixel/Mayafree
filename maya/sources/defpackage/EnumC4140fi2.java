package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: fi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4140fi2 {
    public static final EnumC4140fi2 N;
    public static final EnumC4140fi2 O;
    public static final /* synthetic */ EnumC4140fi2[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, fi2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, fi2] */
    static {
        ?? r0 = new Enum("API", 0);
        N = r0;
        ?? r1 = new Enum("DIRECT", 1);
        O = r1;
        P = new EnumC4140fi2[]{r0, r1};
    }

    public static EnumC4140fi2 valueOf(String str) {
        return (EnumC4140fi2) Enum.valueOf(EnumC4140fi2.class, str);
    }

    public static EnumC4140fi2[] values() {
        return (EnumC4140fi2[]) P.clone();
    }
}
