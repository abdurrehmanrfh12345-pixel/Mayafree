package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Ni, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1385Ni {
    public static final EnumC1385Ni N;
    public static final EnumC1385Ni O;
    public static final EnumC1385Ni P;
    public static final EnumC1385Ni Q;
    public static final EnumC1385Ni R;
    public static final /* synthetic */ EnumC1385Ni[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Ni] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Ni] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Ni] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Ni] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, Ni] */
    static {
        ?? r0 = new Enum("OWNER", 0);
        N = r0;
        ?? r1 = new Enum("KNOWN", 1);
        O = r1;
        ?? r2 = new Enum("STRANGER", 2);
        P = r2;
        ?? r3 = new Enum("UNKNOWN", 3);
        Q = r3;
        ?? r4 = new Enum("NO_VOICE", 4);
        R = r4;
        S = new EnumC1385Ni[]{r0, r1, r2, r3, r4};
    }

    public static EnumC1385Ni valueOf(String str) {
        return (EnumC1385Ni) Enum.valueOf(EnumC1385Ni.class, str);
    }

    public static EnumC1385Ni[] values() {
        return (EnumC1385Ni[]) S.clone();
    }
}
