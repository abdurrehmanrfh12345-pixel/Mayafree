package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Oc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1467Oc1 {
    public static final EnumC1467Oc1 N;
    public static final EnumC1467Oc1 O;
    public static final EnumC1467Oc1 P;
    public static final EnumC1467Oc1 Q;
    public static final EnumC1467Oc1 R;
    public static final /* synthetic */ EnumC1467Oc1[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Oc1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Oc1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Oc1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Oc1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, Oc1] */
    static {
        ?? r0 = new Enum("IDLE", 0);
        N = r0;
        ?? r1 = new Enum("LISTENING", 1);
        O = r1;
        ?? r2 = new Enum("THINKING", 2);
        P = r2;
        ?? r3 = new Enum("FORWARDING", 3);
        Q = r3;
        ?? r4 = new Enum("SUPPRESSED", 4);
        R = r4;
        S = new EnumC1467Oc1[]{r0, r1, r2, r3, r4};
    }

    public static EnumC1467Oc1 valueOf(String str) {
        return (EnumC1467Oc1) Enum.valueOf(EnumC1467Oc1.class, str);
    }

    public static EnumC1467Oc1[] values() {
        return (EnumC1467Oc1[]) S.clone();
    }
}
