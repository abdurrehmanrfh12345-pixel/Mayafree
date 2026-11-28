package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Gv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0710Gv {
    public static final EnumC0710Gv N;
    public static final EnumC0710Gv O;
    public static final EnumC0710Gv P;
    public static final /* synthetic */ EnumC0710Gv[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Gv] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Gv] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Gv] */
    static {
        ?? r0 = new Enum("SPEAKER", 0);
        N = r0;
        ?? r1 = new Enum("EARPIECE", 1);
        O = r1;
        ?? r2 = new Enum("UNSAID", 2);
        P = r2;
        Q = new EnumC0710Gv[]{r0, r1, r2};
    }

    public static EnumC0710Gv valueOf(String str) {
        return (EnumC0710Gv) Enum.valueOf(EnumC0710Gv.class, str);
    }

    public static EnumC0710Gv[] values() {
        return (EnumC0710Gv[]) Q.clone();
    }
}
