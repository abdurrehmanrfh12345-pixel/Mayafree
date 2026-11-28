package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Wl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2336Wl2 {
    public static final EnumC2336Wl2 N;
    public static final EnumC2336Wl2 O;
    public static final EnumC2336Wl2 P;
    public static final /* synthetic */ EnumC2336Wl2[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Wl2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Wl2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Wl2] */
    static {
        ?? r0 = new Enum("FREE", 0);
        N = r0;
        ?? r1 = new Enum("LICENSED", 1);
        O = r1;
        ?? r2 = new Enum("PRO_MAX", 2);
        P = r2;
        Q = new EnumC2336Wl2[]{r0, r1, r2};
    }

    public static EnumC2336Wl2 valueOf(String str) {
        return (EnumC2336Wl2) Enum.valueOf(EnumC2336Wl2.class, str);
    }

    public static EnumC2336Wl2[] values() {
        return (EnumC2336Wl2[]) Q.clone();
    }

    public final boolean a(EnumC2336Wl2 enumC2336Wl2) {
        return ordinal() >= enumC2336Wl2.ordinal();
    }
}
