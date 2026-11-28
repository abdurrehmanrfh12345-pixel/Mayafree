package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: dk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3646dk1 {
    public static final EnumC3646dk1 N;
    public static final EnumC3646dk1 O;
    public static final EnumC3646dk1 P;
    public static final EnumC3646dk1 Q;
    public static final /* synthetic */ EnumC3646dk1[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, dk1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, dk1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, dk1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, dk1] */
    static {
        ?? r0 = new Enum("NO", 0);
        N = r0;
        ?? r1 = new Enum("NEVER_CHECKED", 1);
        O = r1;
        ?? r2 = new Enum("OTHER_BUILD", 2);
        P = r2;
        ?? r3 = new Enum("EXPIRED", 3);
        Q = r3;
        R = new EnumC3646dk1[]{r0, r1, r2, r3};
    }

    public static EnumC3646dk1 valueOf(String str) {
        return (EnumC3646dk1) Enum.valueOf(EnumC3646dk1.class, str);
    }

    public static EnumC3646dk1[] values() {
        return (EnumC3646dk1[]) R.clone();
    }
}
