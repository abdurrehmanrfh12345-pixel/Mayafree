package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class L72 {
    public static final L72 N;
    public static final L72 O;
    public static final L72 P;
    public static final /* synthetic */ L72[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, L72] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, L72] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, L72] */
    static {
        ?? r0 = new Enum("TURNS_ON", 0);
        N = r0;
        ?? r1 = new Enum("TURNS_OFF", 1);
        O = r1;
        ?? r2 = new Enum("NOT_SPEAKER", 2);
        P = r2;
        Q = new L72[]{r0, r1, r2};
    }

    public static L72 valueOf(String str) {
        return (L72) Enum.valueOf(L72.class, str);
    }

    public static L72[] values() {
        return (L72[]) Q.clone();
    }
}
