package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3958f {
    public static final EnumC3958f N;
    public static final EnumC3958f O;
    public static final EnumC3958f P;
    public static final EnumC3958f Q;
    public static final EnumC3958f R;
    public static final EnumC3958f S;
    public static final /* synthetic */ EnumC3958f[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, f] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, f] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, f] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, f] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, f] */
    static {
        ?? r0 = new Enum("USER_STOP", 0);
        N = r0;
        ?? r1 = new Enum("USER_CLOSED", 1);
        O = r1;
        ?? r2 = new Enum("CRASH", 2);
        P = r2;
        ?? r3 = new Enum("PHONE_KILLED", 3);
        Q = r3;
        ?? r4 = new Enum("UPDATED", 4);
        R = r4;
        ?? r5 = new Enum("UNKNOWN", 5);
        S = r5;
        T = new EnumC3958f[]{r0, r1, r2, r3, r4, r5};
    }

    public static EnumC3958f valueOf(String str) {
        return (EnumC3958f) Enum.valueOf(EnumC3958f.class, str);
    }

    public static EnumC3958f[] values() {
        return (EnumC3958f[]) T.clone();
    }
}
