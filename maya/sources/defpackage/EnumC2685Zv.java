package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Zv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2685Zv {
    public static final EnumC2685Zv N;
    public static final EnumC2685Zv O;
    public static final EnumC2685Zv P;
    public static final /* synthetic */ EnumC2685Zv[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Zv] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Zv] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Zv] */
    static {
        ?? r0 = new Enum("Info", 0);
        N = r0;
        ?? r1 = new Enum("Warn", 1);
        O = r1;
        ?? r2 = new Enum("Danger", 2);
        P = r2;
        Q = new EnumC2685Zv[]{r0, r1, r2};
    }

    public static EnumC2685Zv valueOf(String str) {
        return (EnumC2685Zv) Enum.valueOf(EnumC2685Zv.class, str);
    }

    public static EnumC2685Zv[] values() {
        return (EnumC2685Zv[]) Q.clone();
    }
}
