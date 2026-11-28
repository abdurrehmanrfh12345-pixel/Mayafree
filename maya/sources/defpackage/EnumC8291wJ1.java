package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: wJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8291wJ1 {
    public static final EnumC8291wJ1 N;
    public static final EnumC8291wJ1 O;
    public static final EnumC8291wJ1 P;
    public static final EnumC8291wJ1 Q;
    public static final /* synthetic */ EnumC8291wJ1[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, wJ1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, wJ1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, wJ1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, wJ1] */
    static {
        ?? r0 = new Enum("DATE", 0);
        N = r0;
        ?? r1 = new Enum("TIME", 1);
        O = r1;
        ?? r2 = new Enum("DAY", 2);
        P = r2;
        ?? r3 = new Enum("MONTH", 3);
        Q = r3;
        R = new EnumC8291wJ1[]{r0, r1, r2, r3};
    }

    public static EnumC8291wJ1 valueOf(String str) {
        return (EnumC8291wJ1) Enum.valueOf(EnumC8291wJ1.class, str);
    }

    public static EnumC8291wJ1[] values() {
        return (EnumC8291wJ1[]) R.clone();
    }
}
