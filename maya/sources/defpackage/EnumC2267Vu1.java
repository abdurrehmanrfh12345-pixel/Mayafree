package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Vu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2267Vu1 {
    public static final EnumC2267Vu1 N;
    public static final EnumC2267Vu1 O;
    public static final EnumC2267Vu1 P;
    public static final EnumC2267Vu1 Q;
    public static final EnumC2267Vu1 R;
    public static final /* synthetic */ EnumC2267Vu1[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [Vu1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Vu1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [Vu1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [Vu1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [Vu1, java.lang.Enum] */
    static {
        ?? r0 = new Enum("TOO_SHORT", 0);
        N = r0;
        ?? r1 = new Enum("TOO_LONG", 1);
        O = r1;
        ?? r2 = new Enum("NOT_DIGITS", 2);
        P = r2;
        ?? r3 = new Enum("TOO_SIMPLE", 3);
        Q = r3;
        ?? r4 = new Enum("MISMATCH", 4);
        R = r4;
        S = new EnumC2267Vu1[]{r0, r1, r2, r3, r4};
    }

    public static EnumC2267Vu1 valueOf(String str) {
        return (EnumC2267Vu1) Enum.valueOf(EnumC2267Vu1.class, str);
    }

    public static EnumC2267Vu1[] values() {
        return (EnumC2267Vu1[]) S.clone();
    }
}
