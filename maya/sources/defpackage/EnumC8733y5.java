package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: y5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8733y5 {
    public static final EnumC8733y5 N;
    public static final EnumC8733y5 O;
    public static final EnumC8733y5 P;
    public static final /* synthetic */ EnumC8733y5[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, y5] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, y5] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, y5] */
    static {
        ?? r0 = new Enum("VISION", 0);
        N = r0;
        ?? r1 = new Enum("RESET", 1);
        O = r1;
        ?? r2 = new Enum("REPLAN", 2);
        P = r2;
        Q = new EnumC8733y5[]{r0, r1, r2};
    }

    public static EnumC8733y5 valueOf(String str) {
        return (EnumC8733y5) Enum.valueOf(EnumC8733y5.class, str);
    }

    public static EnumC8733y5[] values() {
        return (EnumC8733y5[]) Q.clone();
    }
}
