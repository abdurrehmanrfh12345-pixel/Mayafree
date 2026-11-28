package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: fa1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4107fa1 {
    public static final EnumC4107fa1 N;
    public static final EnumC4107fa1 O;
    public static final EnumC4107fa1 P;
    public static final EnumC4107fa1 Q;
    public static final EnumC4107fa1 R;
    public static final /* synthetic */ EnumC4107fa1[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, fa1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, fa1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, fa1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, fa1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, fa1] */
    static {
        ?? r0 = new Enum("NONE", 0);
        N = r0;
        ?? r1 = new Enum("AGE_STATED", 1);
        O = r1;
        ?? r2 = new Enum("SCHOOL_SELF", 2);
        P = r2;
        ?? r3 = new Enum("SCHOOL_HINT", 3);
        Q = r3;
        ?? r4 = new Enum("MINOR_SEXUALISED", 4);
        R = r4;
        S = new EnumC4107fa1[]{r0, r1, r2, r3, r4};
    }

    public static EnumC4107fa1 valueOf(String str) {
        return (EnumC4107fa1) Enum.valueOf(EnumC4107fa1.class, str);
    }

    public static EnumC4107fa1[] values() {
        return (EnumC4107fa1[]) S.clone();
    }
}
