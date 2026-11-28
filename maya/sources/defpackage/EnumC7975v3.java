package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: v3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7975v3 {
    public static final EnumC7975v3 N;
    public static final EnumC7975v3 O;
    public static final /* synthetic */ EnumC7975v3[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, v3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, v3] */
    static {
        ?? r0 = new Enum("GIRLFRIEND", 0);
        N = r0;
        ?? r1 = new Enum("R_RATED", 1);
        O = r1;
        P = new EnumC7975v3[]{r0, r1};
    }

    public static EnumC7975v3 valueOf(String str) {
        return (EnumC7975v3) Enum.valueOf(EnumC7975v3.class, str);
    }

    public static EnumC7975v3[] values() {
        return (EnumC7975v3[]) P.clone();
    }
}
