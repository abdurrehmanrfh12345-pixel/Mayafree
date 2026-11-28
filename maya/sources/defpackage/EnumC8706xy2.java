package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8706xy2 {
    public static final EnumC8706xy2 N;
    public static final EnumC8706xy2 O;
    public static final EnumC8706xy2 P;
    public static final EnumC8706xy2 Q;
    public static final /* synthetic */ EnumC8706xy2[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [xy2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [xy2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [xy2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [xy2, java.lang.Enum] */
    static {
        ?? r0 = new Enum("SENT", 0);
        N = r0;
        ?? r1 = new Enum("PENDING", 1);
        O = r1;
        ?? r2 = new Enum("UNKNOWN", 2);
        P = r2;
        ?? r3 = new Enum("AWAY", 3);
        Q = r3;
        R = new EnumC8706xy2[]{r0, r1, r2, r3};
    }

    public static EnumC8706xy2 valueOf(String str) {
        return (EnumC8706xy2) Enum.valueOf(EnumC8706xy2.class, str);
    }

    public static EnumC8706xy2[] values() {
        return (EnumC8706xy2[]) R.clone();
    }
}
