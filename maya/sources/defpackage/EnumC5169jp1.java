package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5169jp1 {
    public static final EnumC5169jp1 N;
    public static final EnumC5169jp1 O;
    public static final EnumC5169jp1 P;
    public static final EnumC5169jp1 Q;
    public static final EnumC5169jp1 R;
    public static final /* synthetic */ EnumC5169jp1[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, jp1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, jp1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, jp1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, jp1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, jp1] */
    static {
        ?? r0 = new Enum("READY", 0);
        N = r0;
        ?? r1 = new Enum("NOT_INCLUDED", 1);
        O = r1;
        ?? r2 = new Enum("REFUSED", 2);
        P = r2;
        ?? r3 = new Enum("UNREACHABLE", 3);
        Q = r3;
        ?? r4 = new Enum("NOT_ASKED", 4);
        R = r4;
        S = new EnumC5169jp1[]{r0, r1, r2, r3, r4};
    }

    public static EnumC5169jp1 valueOf(String str) {
        return (EnumC5169jp1) Enum.valueOf(EnumC5169jp1.class, str);
    }

    public static EnumC5169jp1[] values() {
        return (EnumC5169jp1[]) S.clone();
    }
}
