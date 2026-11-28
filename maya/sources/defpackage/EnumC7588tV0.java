package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: tV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7588tV0 {
    public static final EnumC7588tV0 N;
    public static final EnumC7588tV0 O;
    public static final EnumC7588tV0 P;
    public static final EnumC7588tV0 Q;
    public static final /* synthetic */ EnumC7588tV0[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, tV0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, tV0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, tV0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, tV0] */
    static {
        ?? r0 = new Enum("ARRIVED", 0);
        N = r0;
        ?? r1 = new Enum("UNVERIFIED", 1);
        O = r1;
        ?? r2 = new Enum("NOT_ARRIVED", 2);
        P = r2;
        ?? r3 = new Enum("NO_BROWSER", 3);
        Q = r3;
        R = new EnumC7588tV0[]{r0, r1, r2, r3};
    }

    public static EnumC7588tV0 valueOf(String str) {
        return (EnumC7588tV0) Enum.valueOf(EnumC7588tV0.class, str);
    }

    public static EnumC7588tV0[] values() {
        return (EnumC7588tV0[]) R.clone();
    }
}
