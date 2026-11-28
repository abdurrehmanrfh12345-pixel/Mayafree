package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Zo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2660Zo2 {
    public static final EnumC2660Zo2 N;
    public static final EnumC2660Zo2 O;
    public static final EnumC2660Zo2 P;
    public static final /* synthetic */ EnumC2660Zo2[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Zo2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Zo2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Zo2] */
    static {
        ?? r0 = new Enum("ContinueTraversal", 0);
        N = r0;
        ?? r1 = new Enum("SkipSubtreeAndContinueTraversal", 1);
        O = r1;
        ?? r2 = new Enum("CancelTraversal", 2);
        P = r2;
        Q = new EnumC2660Zo2[]{r0, r1, r2};
    }

    public static EnumC2660Zo2 valueOf(String str) {
        return (EnumC2660Zo2) Enum.valueOf(EnumC2660Zo2.class, str);
    }

    public static EnumC2660Zo2[] values() {
        return (EnumC2660Zo2[]) Q.clone();
    }
}
