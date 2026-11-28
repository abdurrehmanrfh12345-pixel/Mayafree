package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: f71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3991f71 {
    public static final EnumC3991f71 N;
    public static final EnumC3991f71 O;
    public static final EnumC3991f71 P;
    public static final EnumC3991f71 Q;
    public static final EnumC3991f71 R;
    public static final EnumC3991f71 S;
    public static final /* synthetic */ EnumC3991f71[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [f71, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [f71, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [f71, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [f71, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [f71, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [f71, java.lang.Enum] */
    static {
        ?? r0 = new Enum("IMAGE", 0);
        N = r0;
        ?? r1 = new Enum("VIDEO", 1);
        O = r1;
        ?? r2 = new Enum("AUDIO", 2);
        P = r2;
        ?? r3 = new Enum("DOCUMENT", 3);
        Q = r3;
        ?? r4 = new Enum("ARCHIVE", 4);
        R = r4;
        ?? r5 = new Enum("ANY", 5);
        S = r5;
        T = new EnumC3991f71[]{r0, r1, r2, r3, r4, r5};
    }

    public static EnumC3991f71 valueOf(String str) {
        return (EnumC3991f71) Enum.valueOf(EnumC3991f71.class, str);
    }

    public static EnumC3991f71[] values() {
        return (EnumC3991f71[]) T.clone();
    }
}
