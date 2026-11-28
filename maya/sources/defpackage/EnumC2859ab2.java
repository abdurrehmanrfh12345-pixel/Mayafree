package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ab2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2859ab2 {
    public static final EnumC2859ab2 N;
    public static final /* synthetic */ EnumC2859ab2[] O;

    /* JADX WARN: Type inference failed for: r0v0, types: [ab2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ab2, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NONE", 0);
        N = r0;
        O = new EnumC2859ab2[]{r0, new Enum("NEEDS_DEEPGRAM", 1)};
    }

    public static EnumC2859ab2 valueOf(String str) {
        return (EnumC2859ab2) Enum.valueOf(EnumC2859ab2.class, str);
    }

    public static EnumC2859ab2[] values() {
        return (EnumC2859ab2[]) O.clone();
    }
}
