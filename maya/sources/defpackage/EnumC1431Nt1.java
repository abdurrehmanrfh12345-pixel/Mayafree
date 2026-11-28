package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Nt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1431Nt1 {
    public static final EnumC1431Nt1 N;
    public static final EnumC1431Nt1 O;
    public static final EnumC1431Nt1 P;
    public static final /* synthetic */ EnumC1431Nt1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Nt1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Nt1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Nt1] */
    static {
        ?? r0 = new Enum("SHOWN", 0);
        N = r0;
        ?? r1 = new Enum("UNCONFIRMED", 1);
        O = r1;
        ?? r2 = new Enum("FAILED", 2);
        P = r2;
        Q = new EnumC1431Nt1[]{r0, r1, r2};
    }

    public static EnumC1431Nt1 valueOf(String str) {
        return (EnumC1431Nt1) Enum.valueOf(EnumC1431Nt1.class, str);
    }

    public static EnumC1431Nt1[] values() {
        return (EnumC1431Nt1[]) Q.clone();
    }
}
