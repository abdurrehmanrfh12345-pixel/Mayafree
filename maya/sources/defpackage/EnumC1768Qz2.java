package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Qz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1768Qz2 {
    public static final EnumC1768Qz2 N;
    public static final EnumC1768Qz2 O;
    public static final EnumC1768Qz2 P;
    public static final /* synthetic */ EnumC1768Qz2[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Qz2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Qz2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Qz2] */
    static {
        ?? r0 = new Enum("HOME", 0);
        N = r0;
        ?? r1 = new Enum("LOCK", 1);
        O = r1;
        ?? r2 = new Enum("BOTH", 2);
        P = r2;
        Q = new EnumC1768Qz2[]{r0, r1, r2};
    }

    public static EnumC1768Qz2 valueOf(String str) {
        return (EnumC1768Qz2) Enum.valueOf(EnumC1768Qz2.class, str);
    }

    public static EnumC1768Qz2[] values() {
        return (EnumC1768Qz2[]) Q.clone();
    }
}
