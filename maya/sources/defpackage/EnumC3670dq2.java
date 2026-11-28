package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: dq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3670dq2 {
    public static final EnumC3670dq2 N;
    public static final EnumC3670dq2 O;
    public static final /* synthetic */ EnumC3670dq2[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, dq2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, dq2] */
    static {
        ?? r0 = new Enum("INSTANT", 0);
        N = r0;
        ?? r1 = new Enum("REALISTIC", 1);
        O = r1;
        P = new EnumC3670dq2[]{r0, r1};
    }

    public static EnumC3670dq2 valueOf(String str) {
        return (EnumC3670dq2) Enum.valueOf(EnumC3670dq2.class, str);
    }

    public static EnumC3670dq2[] values() {
        return (EnumC3670dq2[]) P.clone();
    }
}
