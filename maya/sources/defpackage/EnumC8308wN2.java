package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: wN2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8308wN2 {
    public static final EnumC8308wN2 N;
    public static final /* synthetic */ EnumC8308wN2[] O;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, wN2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, wN2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, wN2] */
    static {
        ?? r0 = new Enum("DEFAULT", 0);
        N = r0;
        O = new EnumC8308wN2[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static EnumC8308wN2[] values() {
        return (EnumC8308wN2[]) O.clone();
    }
}
