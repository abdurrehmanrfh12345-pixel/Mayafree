package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: bJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3036bJ0 {
    public static final EnumC3036bJ0 N;
    public static final EnumC3036bJ0 O;
    public static final EnumC3036bJ0 P;
    public static final EnumC3036bJ0 Q;
    public static final /* synthetic */ EnumC3036bJ0[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, bJ0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, bJ0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, bJ0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, bJ0] */
    static {
        ?? r0 = new Enum("OK", 0);
        N = r0;
        ?? r1 = new Enum("BROKEN", 1);
        O = r1;
        ?? r2 = new Enum("REFUSED", 2);
        P = r2;
        ?? r3 = new Enum("SKIPPED", 3);
        Q = r3;
        R = new EnumC3036bJ0[]{r0, r1, r2, r3};
    }

    public static EnumC3036bJ0 valueOf(String str) {
        return (EnumC3036bJ0) Enum.valueOf(EnumC3036bJ0.class, str);
    }

    public static EnumC3036bJ0[] values() {
        return (EnumC3036bJ0[]) R.clone();
    }
}
