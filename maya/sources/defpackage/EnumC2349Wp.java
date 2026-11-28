package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Wp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2349Wp {
    public static final EnumC2349Wp N;
    public static final EnumC2349Wp O;
    public static final EnumC2349Wp P;
    public static final EnumC2349Wp Q;
    public static final /* synthetic */ EnumC2349Wp[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Wp] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Wp] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Wp] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Wp] */
    static {
        ?? r0 = new Enum("VERIFIED", 0);
        N = r0;
        ?? r1 = new Enum("VERIFIED_WITH_MORE", 1);
        O = r1;
        ?? r2 = new Enum("MISMATCH", 2);
        P = r2;
        ?? r3 = new Enum("UNREADABLE", 3);
        Q = r3;
        R = new EnumC2349Wp[]{r0, r1, r2, r3};
    }

    public static EnumC2349Wp valueOf(String str) {
        return (EnumC2349Wp) Enum.valueOf(EnumC2349Wp.class, str);
    }

    public static EnumC2349Wp[] values() {
        return (EnumC2349Wp[]) R.clone();
    }
}
