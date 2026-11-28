package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Xd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2407Xd1 {
    public static final EnumC2407Xd1 N;
    public static final EnumC2407Xd1 O;
    public static final /* synthetic */ EnumC2407Xd1[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Xd1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Xd1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Xd1] */
    static {
        ?? r0 = new Enum("Default", 0);
        N = r0;
        ?? r1 = new Enum("UserInput", 1);
        O = r1;
        P = new EnumC2407Xd1[]{r0, r1, new Enum("PreventUserInput", 2)};
    }

    public static EnumC2407Xd1 valueOf(String str) {
        return (EnumC2407Xd1) Enum.valueOf(EnumC2407Xd1.class, str);
    }

    public static EnumC2407Xd1[] values() {
        return (EnumC2407Xd1[]) P.clone();
    }
}
