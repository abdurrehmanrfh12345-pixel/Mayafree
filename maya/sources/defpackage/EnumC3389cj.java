package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: cj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3389cj {
    public static final EnumC3389cj N;
    public static final EnumC3389cj O;
    public static final EnumC3389cj P;
    public static final EnumC3389cj Q;
    public static final /* synthetic */ EnumC3389cj[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, cj] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, cj] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, cj] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, cj] */
    static {
        ?? r0 = new Enum("BLUETOOTH", 0);
        N = r0;
        ?? r1 = new Enum("WIRED", 1);
        O = r1;
        ?? r2 = new Enum("SPEAKER", 2);
        P = r2;
        ?? r3 = new Enum("EARPIECE", 3);
        Q = r3;
        R = new EnumC3389cj[]{r0, r1, r2, r3};
    }

    public static EnumC3389cj valueOf(String str) {
        return (EnumC3389cj) Enum.valueOf(EnumC3389cj.class, str);
    }

    public static EnumC3389cj[] values() {
        return (EnumC3389cj[]) R.clone();
    }
}
