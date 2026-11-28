package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: nC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6014nC1 {
    public static final EnumC6014nC1 N;
    public static final EnumC6014nC1 O;
    public static final /* synthetic */ EnumC6014nC1[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, nC1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, nC1] */
    static {
        ?? r0 = new Enum("IDLE", 0);
        N = r0;
        ?? r1 = new Enum("STREAMING", 1);
        O = r1;
        P = new EnumC6014nC1[]{r0, r1};
    }

    public static EnumC6014nC1 valueOf(String str) {
        return (EnumC6014nC1) Enum.valueOf(EnumC6014nC1.class, str);
    }

    public static EnumC6014nC1[] values() {
        return (EnumC6014nC1[]) P.clone();
    }
}
