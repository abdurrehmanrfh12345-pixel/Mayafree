package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Xg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2418Xg0 {
    public static final EnumC2418Xg0 N;
    public static final EnumC2418Xg0 O;
    public static final EnumC2418Xg0 P;
    public static final EnumC2418Xg0 Q;
    public static final /* synthetic */ EnumC2418Xg0[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [Xg0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Xg0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [Xg0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [Xg0, java.lang.Enum] */
    static {
        ?? r0 = new Enum("DAY", 0);
        N = r0;
        ?? r1 = new Enum("TOKEN", 1);
        O = r1;
        ?? r2 = new Enum("MINUTE", 2);
        P = r2;
        ?? r3 = new Enum("UNKNOWN", 3);
        Q = r3;
        R = new EnumC2418Xg0[]{r0, r1, r2, r3};
    }

    public static EnumC2418Xg0 valueOf(String str) {
        return (EnumC2418Xg0) Enum.valueOf(EnumC2418Xg0.class, str);
    }

    public static EnumC2418Xg0[] values() {
        return (EnumC2418Xg0[]) R.clone();
    }
}
