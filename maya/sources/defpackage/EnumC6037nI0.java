package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: nI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6037nI0 {
    public static final EnumC6037nI0 N;
    public static final EnumC6037nI0 O;
    public static final EnumC6037nI0 P;
    public static final EnumC6037nI0 Q;
    public static final EnumC6037nI0 R;
    public static final /* synthetic */ EnumC6037nI0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, nI0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, nI0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, nI0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, nI0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, nI0] */
    static {
        ?? r0 = new Enum("DESTROYED", 0);
        N = r0;
        ?? r1 = new Enum("INITIALIZED", 1);
        O = r1;
        ?? r2 = new Enum("CREATED", 2);
        P = r2;
        ?? r3 = new Enum("STARTED", 3);
        Q = r3;
        ?? r4 = new Enum("RESUMED", 4);
        R = r4;
        S = new EnumC6037nI0[]{r0, r1, r2, r3, r4};
    }

    public static EnumC6037nI0 valueOf(String str) {
        return (EnumC6037nI0) Enum.valueOf(EnumC6037nI0.class, str);
    }

    public static EnumC6037nI0[] values() {
        return (EnumC6037nI0[]) S.clone();
    }

    public final boolean a(EnumC6037nI0 enumC6037nI0) {
        return compareTo(enumC6037nI0) >= 0;
    }
}
