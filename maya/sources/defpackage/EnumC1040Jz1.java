package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Jz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1040Jz1 {
    public static final EnumC1040Jz1 N;
    public static final EnumC1040Jz1 O;
    public static final EnumC1040Jz1 P;
    public static final EnumC1040Jz1 Q;
    public static final EnumC1040Jz1 R;
    public static final EnumC1040Jz1 S;
    public static final /* synthetic */ EnumC1040Jz1[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [Jz1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Jz1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [Jz1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [Jz1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [Jz1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [Jz1, java.lang.Enum] */
    static {
        ?? r0 = new Enum("INSTALL", 0);
        N = r0;
        ?? r1 = new Enum("UPDATE", 1);
        O = r1;
        ?? r2 = new Enum("OPEN", 2);
        P = r2;
        ?? r3 = new Enum("UNINSTALL", 3);
        Q = r3;
        ?? r4 = new Enum("CANCEL", 4);
        R = r4;
        ?? r5 = new Enum("PRICE", 5);
        S = r5;
        T = new EnumC1040Jz1[]{r0, r1, r2, r3, r4, r5};
    }

    public static EnumC1040Jz1 valueOf(String str) {
        return (EnumC1040Jz1) Enum.valueOf(EnumC1040Jz1.class, str);
    }

    public static EnumC1040Jz1[] values() {
        return (EnumC1040Jz1[]) T.clone();
    }
}
