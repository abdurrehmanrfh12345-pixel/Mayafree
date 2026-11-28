package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Vm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2234Vm0 {
    public static final EnumC2234Vm0 N;
    public static final EnumC2234Vm0 O;
    public static final EnumC2234Vm0 P;
    public static final EnumC2234Vm0 Q;
    public static final EnumC2234Vm0 R;
    public static final /* synthetic */ EnumC2234Vm0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Vm0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Vm0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Vm0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Vm0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, Vm0] */
    static {
        ?? r0 = new Enum("BEFORE", 0);
        N = r0;
        ?? r1 = new Enum("DURING", 1);
        O = r1;
        ?? r2 = new Enum("AFTER", 2);
        P = r2;
        ?? r3 = new Enum("ONLY", 3);
        Q = r3;
        ?? r4 = new Enum("OVER_HER", 4);
        R = r4;
        S = new EnumC2234Vm0[]{r0, r1, r2, r3, r4};
    }

    public static EnumC2234Vm0 valueOf(String str) {
        return (EnumC2234Vm0) Enum.valueOf(EnumC2234Vm0.class, str);
    }

    public static EnumC2234Vm0[] values() {
        return (EnumC2234Vm0[]) S.clone();
    }
}
