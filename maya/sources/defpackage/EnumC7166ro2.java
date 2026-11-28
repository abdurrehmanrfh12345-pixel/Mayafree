package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ro2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7166ro2 {
    public static final EnumC7166ro2 N;
    public static final EnumC7166ro2 O;
    public static final EnumC7166ro2 P;
    public static final EnumC7166ro2 Q;
    public static final /* synthetic */ EnumC7166ro2[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, ro2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, ro2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ro2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, ro2] */
    static {
        ?? r0 = new Enum("SPENT", 0);
        N = r0;
        ?? r1 = new Enum("REFUSED", 1);
        O = r1;
        ?? r2 = new Enum("DROPPED", 2);
        P = r2;
        ?? r3 = new Enum("UNREACHABLE", 3);
        Q = r3;
        R = new EnumC7166ro2[]{r0, r1, r2, r3};
    }

    public static EnumC7166ro2 valueOf(String str) {
        return (EnumC7166ro2) Enum.valueOf(EnumC7166ro2.class, str);
    }

    public static EnumC7166ro2[] values() {
        return (EnumC7166ro2[]) R.clone();
    }
}
