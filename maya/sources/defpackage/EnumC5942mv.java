package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5942mv {
    public static final EnumC5942mv N;
    public static final EnumC5942mv O;
    public static final EnumC5942mv P;
    public static final EnumC5942mv Q;
    public static final /* synthetic */ EnumC5942mv[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, mv] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, mv] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, mv] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, mv] */
    static {
        ?? r0 = new Enum("ALL", 0);
        N = r0;
        ?? r1 = new Enum("MISSED", 1);
        O = r1;
        ?? r2 = new Enum("INCOMING", 2);
        P = r2;
        ?? r3 = new Enum("OUTGOING", 3);
        Q = r3;
        R = new EnumC5942mv[]{r0, r1, r2, r3};
    }

    public static EnumC5942mv valueOf(String str) {
        return (EnumC5942mv) Enum.valueOf(EnumC5942mv.class, str);
    }

    public static EnumC5942mv[] values() {
        return (EnumC5942mv[]) R.clone();
    }
}
