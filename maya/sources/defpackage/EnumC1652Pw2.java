package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Pw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1652Pw2 {
    public static final EnumC1652Pw2 N;
    public static final EnumC1652Pw2 O;
    public static final EnumC1652Pw2 P;
    public static final EnumC1652Pw2 Q;
    public static final /* synthetic */ EnumC1652Pw2[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Pw2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Pw2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Pw2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Pw2] */
    static {
        ?? r0 = new Enum("CREATED", 0);
        N = r0;
        ?? r1 = new Enum("ADDED", 1);
        O = r1;
        ?? r2 = new Enum("MISMATCH", 2);
        P = r2;
        ?? r3 = new Enum("EMPTY", 3);
        Q = r3;
        R = new EnumC1652Pw2[]{r0, r1, r2, r3};
    }

    public static EnumC1652Pw2 valueOf(String str) {
        return (EnumC1652Pw2) Enum.valueOf(EnumC1652Pw2.class, str);
    }

    public static EnumC1652Pw2[] values() {
        return (EnumC1652Pw2[]) R.clone();
    }
}
