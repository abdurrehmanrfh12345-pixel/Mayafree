package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ey0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3951ey0 {
    public static final EnumC3951ey0 N;
    public static final EnumC3951ey0 O;
    public static final EnumC3951ey0 P;
    public static final EnumC3951ey0 Q;
    public static final /* synthetic */ EnumC3951ey0[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, ey0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, ey0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ey0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, ey0] */
    static {
        ?? r0 = new Enum("NOT_FOLLOWING", 0);
        N = r0;
        ?? r1 = new Enum("FOLLOWING", 1);
        O = r1;
        ?? r2 = new Enum("REQUESTED", 2);
        P = r2;
        ?? r3 = new Enum("UNKNOWN", 3);
        Q = r3;
        R = new EnumC3951ey0[]{r0, r1, r2, r3};
    }

    public static EnumC3951ey0 valueOf(String str) {
        return (EnumC3951ey0) Enum.valueOf(EnumC3951ey0.class, str);
    }

    public static EnumC3951ey0[] values() {
        return (EnumC3951ey0[]) R.clone();
    }
}
