package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: sC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7262sC0 {
    public static final EnumC7262sC0 N;
    public static final EnumC7262sC0 O;
    public static final EnumC7262sC0 P;
    public static final EnumC7262sC0 Q;
    public static final EnumC7262sC0 R;
    public static final EnumC7262sC0 S;
    public static final EnumC7262sC0 T;
    public static final /* synthetic */ EnumC7262sC0[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [sC0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [sC0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [sC0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [sC0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [sC0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [sC0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v2, types: [sC0, java.lang.Enum] */
    static {
        ?? r0 = new Enum("UNLOCKED", 0);
        N = r0;
        ?? r1 = new Enum("NOT_ARMED", 1);
        O = r1;
        ?? r2 = new Enum("COOLING_DOWN", 2);
        P = r2;
        ?? r3 = new Enum("NO_SERVICE", 3);
        Q = r3;
        ?? r4 = new Enum("NO_GRID", 4);
        R = r4;
        ?? r5 = new Enum("DISPATCH_FAILED", 5);
        S = r5;
        ?? r6 = new Enum("WRONG", 6);
        T = r6;
        U = new EnumC7262sC0[]{r0, r1, r2, r3, r4, r5, r6};
    }

    public static EnumC7262sC0 valueOf(String str) {
        return (EnumC7262sC0) Enum.valueOf(EnumC7262sC0.class, str);
    }

    public static EnumC7262sC0[] values() {
        return (EnumC7262sC0[]) U.clone();
    }
}
