package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: se, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7373se {
    public static final EnumC7373se N;
    public static final EnumC7373se O;
    public static final EnumC7373se P;
    public static final /* synthetic */ EnumC7373se[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [se, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [se, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [se, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NONE", 0);
        N = r0;
        ?? r1 = new Enum("MISSING", 1);
        O = r1;
        ?? r2 = new Enum("EXPIRED", 2);
        P = r2;
        Q = new EnumC7373se[]{r0, r1, r2};
    }

    public static EnumC7373se valueOf(String str) {
        return (EnumC7373se) Enum.valueOf(EnumC7373se.class, str);
    }

    public static EnumC7373se[] values() {
        return (EnumC7373se[]) Q.clone();
    }
}
