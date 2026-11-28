package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: l10, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5469l10 {
    public static final EnumC5469l10 N;
    public static final EnumC5469l10 O;
    public static final /* synthetic */ EnumC5469l10[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, l10] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, l10] */
    static {
        ?? r0 = new Enum("Closed", 0);
        N = r0;
        ?? r1 = new Enum("Open", 1);
        O = r1;
        P = new EnumC5469l10[]{r0, r1};
    }

    public static EnumC5469l10 valueOf(String str) {
        return (EnumC5469l10) Enum.valueOf(EnumC5469l10.class, str);
    }

    public static EnumC5469l10[] values() {
        return (EnumC5469l10[]) P.clone();
    }
}
