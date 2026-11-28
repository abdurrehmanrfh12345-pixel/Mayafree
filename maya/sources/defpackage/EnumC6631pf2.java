package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: pf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6631pf2 {
    public static final EnumC6631pf2 N;
    public static final EnumC6631pf2 O;
    public static final EnumC6631pf2 P;
    public static final /* synthetic */ EnumC6631pf2[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, pf2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, pf2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, pf2] */
    static {
        ?? r0 = new Enum("Tabs", 0);
        N = r0;
        ?? r1 = new Enum("Divider", 1);
        O = r1;
        ?? r2 = new Enum("Indicator", 2);
        P = r2;
        Q = new EnumC6631pf2[]{r0, r1, r2};
    }

    public static EnumC6631pf2 valueOf(String str) {
        return (EnumC6631pf2) Enum.valueOf(EnumC6631pf2.class, str);
    }

    public static EnumC6631pf2[] values() {
        return (EnumC6631pf2[]) Q.clone();
    }
}
