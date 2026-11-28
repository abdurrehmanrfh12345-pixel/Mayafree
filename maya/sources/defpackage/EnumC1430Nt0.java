package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Nt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1430Nt0 {
    public static final EnumC1430Nt0 N;
    public static final EnumC1430Nt0 O;
    public static final EnumC1430Nt0 P;
    public static final EnumC1430Nt0 Q;
    public static final /* synthetic */ EnumC1430Nt0[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Nt0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Nt0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Nt0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Nt0] */
    static {
        ?? r0 = new Enum("REFUSED", 0);
        N = r0;
        ?? r1 = new Enum("RATE_LIMITED", 1);
        O = r1;
        ?? r2 = new Enum("NETWORK", 2);
        P = r2;
        ?? r3 = new Enum("OTHER", 3);
        Q = r3;
        R = new EnumC1430Nt0[]{r0, r1, r2, r3};
    }

    public static EnumC1430Nt0 valueOf(String str) {
        return (EnumC1430Nt0) Enum.valueOf(EnumC1430Nt0.class, str);
    }

    public static EnumC1430Nt0[] values() {
        return (EnumC1430Nt0[]) R.clone();
    }
}
