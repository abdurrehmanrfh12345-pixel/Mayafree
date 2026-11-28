package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class OG {
    public static final OG N;
    public static final /* synthetic */ OG[] O;

    /* JADX INFO: Fake field, exist only in values array */
    OG EF0;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, OG] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, OG] */
    static {
        ?? r0 = new Enum("UNKNOWN", 0);
        ?? r1 = new Enum("ANDROID_FIREBASE", 1);
        N = r1;
        O = new OG[]{r0, r1};
    }

    public static OG valueOf(String str) {
        return (OG) Enum.valueOf(OG.class, str);
    }

    public static OG[] values() {
        return (OG[]) O.clone();
    }
}
