package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: my0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5955my0 {
    public static final EnumC5955my0 N;
    public static final EnumC5955my0 O;
    public static final EnumC5955my0 P;
    public static final EnumC5955my0 Q;
    public static final EnumC5955my0 R;
    public static final EnumC5955my0 S;
    public static final /* synthetic */ EnumC5955my0[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, my0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, my0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, my0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, my0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, my0] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, my0] */
    static {
        ?? r0 = new Enum("ACCESSIBILITY_OFF", 0);
        N = r0;
        ?? r1 = new Enum("ACCESSIBILITY_STOPPED", 1);
        O = r1;
        ?? r2 = new Enum("ACCESSIBILITY_REBINDING", 2);
        P = r2;
        ?? r3 = new Enum("STORE_NOT_IN_FRONT", 3);
        Q = r3;
        ?? r4 = new Enum("NO_INSTALL_BUTTON", 4);
        R = r4;
        ?? r5 = new Enum("PRESS_FAILED", 5);
        S = r5;
        T = new EnumC5955my0[]{r0, r1, r2, r3, r4, r5};
    }

    public static EnumC5955my0 valueOf(String str) {
        return (EnumC5955my0) Enum.valueOf(EnumC5955my0.class, str);
    }

    public static EnumC5955my0[] values() {
        return (EnumC5955my0[]) T.clone();
    }
}
