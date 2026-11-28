package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Hj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0769Hj2 {
    public static final EnumC0769Hj2 N;
    public static final EnumC0769Hj2 O;
    public static final EnumC0769Hj2 P;
    public static final EnumC0769Hj2 Q;
    public static final /* synthetic */ EnumC0769Hj2[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [Hj2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Hj2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [Hj2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [Hj2, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NONE", 0);
        N = r0;
        ?? r1 = new Enum("OPEN", 1);
        O = r1;
        ?? r2 = new Enum("REFUSED", 2);
        P = r2;
        ?? r3 = new Enum("UNKNOWN", 3);
        Q = r3;
        R = new EnumC0769Hj2[]{r0, r1, r2, r3};
    }

    public static EnumC0769Hj2 valueOf(String str) {
        return (EnumC0769Hj2) Enum.valueOf(EnumC0769Hj2.class, str);
    }

    public static EnumC0769Hj2[] values() {
        return (EnumC0769Hj2[]) R.clone();
    }
}
