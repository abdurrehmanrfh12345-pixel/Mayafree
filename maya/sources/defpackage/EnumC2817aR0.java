package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: aR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2817aR0 {
    public static final EnumC2817aR0 N;
    public static final EnumC2817aR0 O;
    public static final EnumC2817aR0 P;
    public static final /* synthetic */ EnumC2817aR0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, aR0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, aR0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, aR0] */
    static {
        ?? r0 = new Enum("WAITING", 0);
        N = r0;
        ?? r1 = new Enum("CLAIMED_INLINE", 1);
        O = r1;
        ?? r2 = new Enum("DETACHED", 2);
        P = r2;
        Q = new EnumC2817aR0[]{r0, r1, r2};
    }

    public static EnumC2817aR0 valueOf(String str) {
        return (EnumC2817aR0) Enum.valueOf(EnumC2817aR0.class, str);
    }

    public static EnumC2817aR0[] values() {
        return (EnumC2817aR0[]) Q.clone();
    }
}
