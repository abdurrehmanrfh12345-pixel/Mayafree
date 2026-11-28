package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4460h {
    public static final EnumC4460h N;
    public static final EnumC4460h O;
    public static final EnumC4460h P;
    public static final EnumC4460h Q;
    public static final /* synthetic */ EnumC4460h[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, h] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, h] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, h] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, h] */
    static {
        ?? r0 = new Enum("GRANTED", 0);
        N = r0;
        ?? r1 = new Enum("NO_ROOT", 1);
        O = r1;
        ?? r2 = new Enum("REFUSED", 2);
        P = r2;
        ?? r3 = new Enum("TIMED_OUT", 3);
        Q = r3;
        R = new EnumC4460h[]{r0, r1, r2, r3};
    }

    public static EnumC4460h valueOf(String str) {
        return (EnumC4460h) Enum.valueOf(EnumC4460h.class, str);
    }

    public static EnumC4460h[] values() {
        return (EnumC4460h[]) R.clone();
    }
}
