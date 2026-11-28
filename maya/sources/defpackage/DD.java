package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DD {
    public static final DD N;
    public static final DD O;
    public static final /* synthetic */ DD[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [DD, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [DD, java.lang.Enum] */
    static {
        ?? r0 = new Enum("BOARD", 0);
        N = r0;
        ?? r1 = new Enum("VOICE", 1);
        O = r1;
        P = new DD[]{r0, r1};
    }

    public static DD valueOf(String str) {
        return (DD) Enum.valueOf(DD.class, str);
    }

    public static DD[] values() {
        return (DD[]) P.clone();
    }
}
