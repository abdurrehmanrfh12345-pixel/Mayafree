package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: rs2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7182rs2 {
    public static final EnumC7182rs2 N;
    public static final EnumC7182rs2 O;
    public static final EnumC7182rs2 P;
    public static final EnumC7182rs2 Q;
    public static final EnumC7182rs2 R;
    public static final EnumC7182rs2 S;
    public static final /* synthetic */ EnumC7182rs2[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [rs2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [rs2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [rs2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [rs2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [rs2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [rs2, java.lang.Enum] */
    static {
        ?? r0 = new Enum("IMAGE_CAPTURE", 0);
        N = r0;
        ?? r1 = new Enum("PREVIEW", 1);
        O = r1;
        ?? r2 = new Enum("IMAGE_ANALYSIS", 2);
        P = r2;
        ?? r3 = new Enum("VIDEO_CAPTURE", 3);
        Q = r3;
        ?? r4 = new Enum("STREAM_SHARING", 4);
        R = r4;
        ?? r5 = new Enum("METERING_REPEATING", 5);
        S = r5;
        T = new EnumC7182rs2[]{r0, r1, r2, r3, r4, r5};
    }

    public static EnumC7182rs2 valueOf(String str) {
        return (EnumC7182rs2) Enum.valueOf(EnumC7182rs2.class, str);
    }

    public static EnumC7182rs2[] values() {
        return (EnumC7182rs2[]) T.clone();
    }
}
