package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: rb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7113rb1 {
    public static final EnumC7113rb1 N;
    public static final EnumC7113rb1 O;
    public static final EnumC7113rb1 P;
    public static final EnumC7113rb1 Q;
    public static final /* synthetic */ EnumC7113rb1[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [rb1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [rb1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [rb1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [rb1, java.lang.Enum] */
    static {
        ?? r0 = new Enum("PIN", 0);
        N = r0;
        ?? r1 = new Enum("VOICE", 1);
        O = r1;
        ?? r2 = new Enum("FACE", 2);
        P = r2;
        ?? r3 = new Enum("RECOVER", 3);
        Q = r3;
        R = new EnumC7113rb1[]{r0, r1, r2, r3};
    }

    public static EnumC7113rb1 valueOf(String str) {
        return (EnumC7113rb1) Enum.valueOf(EnumC7113rb1.class, str);
    }

    public static EnumC7113rb1[] values() {
        return (EnumC7113rb1[]) R.clone();
    }
}
