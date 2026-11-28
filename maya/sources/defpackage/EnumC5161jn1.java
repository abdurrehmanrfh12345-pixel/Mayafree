package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5161jn1 {
    public static final EnumC5161jn1 N;
    public static final EnumC5161jn1 O;
    public static final EnumC5161jn1 P;
    public static final /* synthetic */ EnumC5161jn1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, jn1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, jn1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, jn1] */
    static {
        ?? r0 = new Enum("SENT", 0);
        N = r0;
        ?? r1 = new Enum("RETRY", 1);
        O = r1;
        ?? r2 = new Enum("REJECTED", 2);
        P = r2;
        Q = new EnumC5161jn1[]{r0, r1, r2};
    }

    public static EnumC5161jn1 valueOf(String str) {
        return (EnumC5161jn1) Enum.valueOf(EnumC5161jn1.class, str);
    }

    public static EnumC5161jn1[] values() {
        return (EnumC5161jn1[]) Q.clone();
    }
}
