package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: z32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8978z32 {
    public static final EnumC8978z32 N;
    public static final EnumC8978z32 O;
    public static final /* synthetic */ EnumC8978z32[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, z32] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, z32] */
    static {
        ?? r0 = new Enum("BOARD", 0);
        N = r0;
        ?? r1 = new Enum("VOICE", 1);
        O = r1;
        P = new EnumC8978z32[]{r0, r1};
    }

    public static EnumC8978z32 valueOf(String str) {
        return (EnumC8978z32) Enum.valueOf(EnumC8978z32.class, str);
    }

    public static EnumC8978z32[] values() {
        return (EnumC8978z32[]) P.clone();
    }
}
