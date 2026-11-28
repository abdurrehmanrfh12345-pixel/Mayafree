package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ew1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3944ew1 {
    public static final EnumC3944ew1 N;
    public static final EnumC3944ew1 O;
    public static final EnumC3944ew1 P;
    public static final /* synthetic */ EnumC3944ew1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, ew1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, ew1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ew1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, ew1] */
    static {
        ?? r0 = new Enum("PENDING", 0);
        N = r0;
        ?? r1 = new Enum("DOING", 1);
        O = r1;
        ?? r2 = new Enum("DONE", 2);
        P = r2;
        Q = new EnumC3944ew1[]{r0, r1, r2, new Enum("FAILED", 3)};
    }

    public static EnumC3944ew1 valueOf(String str) {
        return (EnumC3944ew1) Enum.valueOf(EnumC3944ew1.class, str);
    }

    public static EnumC3944ew1[] values() {
        return (EnumC3944ew1[]) Q.clone();
    }
}
