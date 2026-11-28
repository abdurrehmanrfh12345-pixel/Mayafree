package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Wn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2343Wn1 {
    public static final EnumC2343Wn1 N;
    public static final EnumC2343Wn1 O;
    public static final EnumC2343Wn1 P;
    public static final /* synthetic */ EnumC2343Wn1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Wn1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Wn1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Wn1] */
    static {
        ?? r0 = new Enum("SAVED", 0);
        N = r0;
        ?? r1 = new Enum("INCONSISTENT", 1);
        O = r1;
        ?? r2 = new Enum("SAVE_FAILED", 2);
        P = r2;
        Q = new EnumC2343Wn1[]{r0, r1, r2};
    }

    public static EnumC2343Wn1 valueOf(String str) {
        return (EnumC2343Wn1) Enum.valueOf(EnumC2343Wn1.class, str);
    }

    public static EnumC2343Wn1[] values() {
        return (EnumC2343Wn1[]) Q.clone();
    }
}
