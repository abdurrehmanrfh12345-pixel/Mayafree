package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class NR {
    public static final NR N;
    public static final NR O;
    public static final /* synthetic */ NR[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, NR] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, NR] */
    static {
        ?? r0 = new Enum("FULL", 0);
        N = r0;
        ?? r1 = new Enum("STUB", 1);
        O = r1;
        P = new NR[]{r0, r1};
    }

    public static NR valueOf(String str) {
        return (NR) Enum.valueOf(NR.class, str);
    }

    public static NR[] values() {
        return (NR[]) P.clone();
    }
}
