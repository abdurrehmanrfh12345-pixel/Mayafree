package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Ob1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1463Ob1 {
    public static final EnumC1463Ob1 N;
    public static final EnumC1463Ob1 O;
    public static final EnumC1463Ob1 P;
    public static final EnumC1463Ob1 Q;
    public static final /* synthetic */ EnumC1463Ob1[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Ob1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Ob1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Ob1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Ob1] */
    static {
        ?? r0 = new Enum("LOVING", 0);
        N = r0;
        ?? r1 = new Enum("HAPPY", 1);
        O = r1;
        ?? r2 = new Enum("ANGRY", 2);
        P = r2;
        ?? r3 = new Enum("SULKY", 3);
        Q = r3;
        R = new EnumC1463Ob1[]{r0, r1, r2, r3};
    }

    public static EnumC1463Ob1 valueOf(String str) {
        return (EnumC1463Ob1) Enum.valueOf(EnumC1463Ob1.class, str);
    }

    public static EnumC1463Ob1[] values() {
        return (EnumC1463Ob1[]) R.clone();
    }
}
