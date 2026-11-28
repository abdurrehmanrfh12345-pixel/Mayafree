package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: aw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2943aw2 {
    public static final EnumC2943aw2 N;
    public static final EnumC2943aw2 O;
    public static final EnumC2943aw2 P;
    public static final EnumC2943aw2 Q;
    public static final EnumC2943aw2 R;
    public static final /* synthetic */ EnumC2943aw2[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, aw2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, aw2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, aw2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, aw2] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, aw2] */
    static {
        ?? r0 = new Enum("READY", 0);
        N = r0;
        ?? r1 = new Enum("NO_MIC_PERMISSION", 1);
        O = r1;
        ?? r2 = new Enum("NO_OWNER_VOICE", 2);
        P = r2;
        ?? r3 = new Enum("NO_SPEAKER_MODEL", 3);
        Q = r3;
        ?? r4 = new Enum("NO_EAR", 4);
        R = r4;
        S = new EnumC2943aw2[]{r0, r1, r2, r3, r4};
    }

    public static EnumC2943aw2 valueOf(String str) {
        return (EnumC2943aw2) Enum.valueOf(EnumC2943aw2.class, str);
    }

    public static EnumC2943aw2[] values() {
        return (EnumC2943aw2[]) S.clone();
    }
}
