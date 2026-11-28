package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: pi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6640pi {
    public static final EnumC6640pi N;
    public static final EnumC6640pi O;
    public static final EnumC6640pi P;
    public static final /* synthetic */ EnumC6640pi[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, pi] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, pi] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, pi] */
    static {
        ?? r0 = new Enum("LADDER", 0);
        N = r0;
        ?? r1 = new Enum("HUNTER", 1);
        O = r1;
        ?? r2 = new Enum("SYSTEM", 2);
        P = r2;
        Q = new EnumC6640pi[]{r0, r1, r2};
    }

    public static EnumC6640pi valueOf(String str) {
        return (EnumC6640pi) Enum.valueOf(EnumC6640pi.class, str);
    }

    public static EnumC6640pi[] values() {
        return (EnumC6640pi[]) Q.clone();
    }
}
