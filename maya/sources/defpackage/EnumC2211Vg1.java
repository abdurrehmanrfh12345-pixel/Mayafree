package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Vg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2211Vg1 {
    public static final EnumC2211Vg1 N;
    public static final EnumC2211Vg1 O;
    public static final EnumC2211Vg1 P;
    public static final EnumC2211Vg1 Q;
    public static final /* synthetic */ EnumC2211Vg1[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [Vg1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Vg1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [Vg1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [Vg1, java.lang.Enum] */
    static {
        ?? r0 = new Enum("OWNER", 0);
        N = r0;
        ?? r1 = new Enum("MODEL", 1);
        O = r1;
        ?? r2 = new Enum("ENGINE", 2);
        P = r2;
        ?? r3 = new Enum("SCREEN_LOCK", 3);
        Q = r3;
        R = new EnumC2211Vg1[]{r0, r1, r2, r3};
    }

    public static EnumC2211Vg1 valueOf(String str) {
        return (EnumC2211Vg1) Enum.valueOf(EnumC2211Vg1.class, str);
    }

    public static EnumC2211Vg1[] values() {
        return (EnumC2211Vg1[]) R.clone();
    }
}
