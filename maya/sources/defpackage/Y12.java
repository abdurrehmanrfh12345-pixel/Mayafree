package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Y12 {
    public static final Y12 N;
    public static final Y12 O;
    public static final /* synthetic */ Y12[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Y12] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Y12] */
    static {
        ?? r0 = new Enum("BLUETOOTH_OFF", 0);
        N = r0;
        ?? r1 = new Enum("NO_PERMISSION", 1);
        O = r1;
        P = new Y12[]{r0, r1};
    }

    public static Y12 valueOf(String str) {
        return (Y12) Enum.valueOf(Y12.class, str);
    }

    public static Y12[] values() {
        return (Y12[]) P.clone();
    }
}
