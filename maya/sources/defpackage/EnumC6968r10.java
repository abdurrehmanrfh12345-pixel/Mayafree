package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: r10, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6968r10 {
    public static final EnumC6968r10 N;
    public static final EnumC6968r10 O;
    public static final EnumC6968r10 P;
    public static final EnumC6968r10 Q;
    public static final EnumC6968r10 R;
    public static final /* synthetic */ EnumC6968r10[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [r10, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [r10, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [r10, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [r10, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [r10, java.lang.Enum] */
    static {
        ?? r0 = new Enum("SENT", 0);
        N = r0;
        ?? r1 = new Enum("NO_NUMBER", 1);
        O = r1;
        ?? r2 = new Enum("NO_PERMISSION", 2);
        P = r2;
        ?? r3 = new Enum("COOLDOWN", 3);
        Q = r3;
        ?? r4 = new Enum("FAILED", 4);
        R = r4;
        S = new EnumC6968r10[]{r0, r1, r2, r3, r4};
    }

    public static EnumC6968r10 valueOf(String str) {
        return (EnumC6968r10) Enum.valueOf(EnumC6968r10.class, str);
    }

    public static EnumC6968r10[] values() {
        return (EnumC6968r10[]) S.clone();
    }
}
