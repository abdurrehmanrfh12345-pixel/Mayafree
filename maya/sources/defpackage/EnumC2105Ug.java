package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Ug, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2105Ug {
    public static final EnumC2105Ug N;
    public static final EnumC2105Ug O;
    public static final EnumC2105Ug P;
    public static final /* synthetic */ EnumC2105Ug[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [Ug, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Ug, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [Ug, java.lang.Enum] */
    static {
        ?? r0 = new Enum("AS_IS", 0);
        N = r0;
        ?? r1 = new Enum("PRIVATE", 1);
        O = r1;
        ?? r2 = new Enum("GENERIC", 2);
        P = r2;
        Q = new EnumC2105Ug[]{r0, r1, r2};
    }

    public static EnumC2105Ug valueOf(String str) {
        return (EnumC2105Ug) Enum.valueOf(EnumC2105Ug.class, str);
    }

    public static EnumC2105Ug[] values() {
        return (EnumC2105Ug[]) Q.clone();
    }
}
