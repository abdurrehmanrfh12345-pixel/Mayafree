package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: wD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8267wD1 {
    public static final EnumC8267wD1 N;
    public static final EnumC8267wD1 O;
    public static final EnumC8267wD1 P;
    public static final EnumC8267wD1 Q;
    public static final EnumC8267wD1 R;
    public static final EnumC8267wD1 S;
    public static final /* synthetic */ EnumC8267wD1[] T;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, wD1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, wD1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, wD1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, wD1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, wD1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, wD1] */
    static {
        ?? r0 = new Enum("IDLE", 0);
        N = r0;
        ?? r1 = new Enum("ASKED", 1);
        O = r1;
        ?? r2 = new Enum("SHOWN", 2);
        P = r2;
        ?? r3 = new Enum("GRANTED", 3);
        Q = r3;
        ?? r4 = new Enum("DENIED", 4);
        R = r4;
        ?? r5 = new Enum("NOT_SHOWN", 5);
        S = r5;
        T = new EnumC8267wD1[]{r0, r1, r2, r3, r4, r5};
    }

    public static EnumC8267wD1 valueOf(String str) {
        return (EnumC8267wD1) Enum.valueOf(EnumC8267wD1.class, str);
    }

    public static EnumC8267wD1[] values() {
        return (EnumC8267wD1[]) T.clone();
    }
}
