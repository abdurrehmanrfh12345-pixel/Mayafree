package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: uC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7763uC1 {
    public static final EnumC7763uC1 N;
    public static final EnumC7763uC1 O;
    public static final EnumC7763uC1 P;
    public static final /* synthetic */ EnumC7763uC1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [uC1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [uC1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [uC1, java.lang.Enum] */
    static {
        ?? r0 = new Enum("DEFAULT", 0);
        N = r0;
        ?? r1 = new Enum("VERY_LOW", 1);
        O = r1;
        ?? r2 = new Enum("HIGHEST", 2);
        P = r2;
        Q = new EnumC7763uC1[]{r0, r1, r2};
    }

    public static EnumC7763uC1 valueOf(String str) {
        return (EnumC7763uC1) Enum.valueOf(EnumC7763uC1.class, str);
    }

    public static EnumC7763uC1[] values() {
        return (EnumC7763uC1[]) Q.clone();
    }
}
