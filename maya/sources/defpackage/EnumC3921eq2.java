package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: eq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3921eq2 {
    public static final EnumC3921eq2 N;
    public static final EnumC3921eq2 O;
    public static final EnumC3921eq2 P;
    public static final /* synthetic */ EnumC3921eq2[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, eq2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, eq2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, eq2] */
    static {
        ?? r0 = new Enum("SLOW", 0);
        N = r0;
        ?? r1 = new Enum("NORMAL", 1);
        O = r1;
        ?? r2 = new Enum("FAST", 2);
        P = r2;
        Q = new EnumC3921eq2[]{r0, r1, r2};
    }

    public static EnumC3921eq2 valueOf(String str) {
        return (EnumC3921eq2) Enum.valueOf(EnumC3921eq2.class, str);
    }

    public static EnumC3921eq2[] values() {
        return (EnumC3921eq2[]) Q.clone();
    }
}
