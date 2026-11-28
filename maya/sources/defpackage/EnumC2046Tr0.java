package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Tr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2046Tr0 {
    public static final EnumC2046Tr0 N;
    public static final EnumC2046Tr0 O;
    public static final EnumC2046Tr0 P;
    public static final EnumC2046Tr0 Q;
    public static final /* synthetic */ EnumC2046Tr0[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [Tr0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Tr0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [Tr0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [Tr0, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NONE", 0);
        N = r0;
        ?? r1 = new Enum("ON_PLAN", 1);
        O = r1;
        ?? r2 = new Enum("OTHER_BRAIN", 2);
        P = r2;
        ?? r3 = new Enum("ENDED", 3);
        Q = r3;
        R = new EnumC2046Tr0[]{r0, r1, r2, r3};
    }

    public static EnumC2046Tr0 valueOf(String str) {
        return (EnumC2046Tr0) Enum.valueOf(EnumC2046Tr0.class, str);
    }

    public static EnumC2046Tr0[] values() {
        return (EnumC2046Tr0[]) R.clone();
    }
}
