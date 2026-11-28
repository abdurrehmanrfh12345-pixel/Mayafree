package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: lP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5564lP {
    public static final EnumC5564lP N;
    public static final EnumC5564lP O;
    public static final EnumC5564lP P;
    public static final /* synthetic */ EnumC5564lP[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, lP] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, lP] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, lP] */
    static {
        ?? r0 = new Enum("ALWAYS_OVERRIDE", 0);
        N = r0;
        ?? r1 = new Enum("REQUIRED", 1);
        O = r1;
        ?? r2 = new Enum("OPTIONAL", 2);
        P = r2;
        Q = new EnumC5564lP[]{r0, r1, r2};
    }

    public static EnumC5564lP valueOf(String str) {
        return (EnumC5564lP) Enum.valueOf(EnumC5564lP.class, str);
    }

    public static EnumC5564lP[] values() {
        return (EnumC5564lP[]) Q.clone();
    }
}
