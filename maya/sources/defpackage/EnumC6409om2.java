package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: om2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6409om2 {
    public static final EnumC6409om2 N;
    public static final EnumC6409om2 O;
    public static final /* synthetic */ EnumC6409om2[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, om2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, om2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, om2] */
    static {
        ?? r0 = new Enum("On", 0);
        N = r0;
        ?? r1 = new Enum("Off", 1);
        O = r1;
        P = new EnumC6409om2[]{r0, r1, new Enum("Indeterminate", 2)};
    }

    public static EnumC6409om2 valueOf(String str) {
        return (EnumC6409om2) Enum.valueOf(EnumC6409om2.class, str);
    }

    public static EnumC6409om2[] values() {
        return (EnumC6409om2[]) P.clone();
    }
}
