package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: qu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6938qu {
    public static final EnumC6938qu N;
    public static final EnumC6938qu O;
    public static final EnumC6938qu P;
    public static final /* synthetic */ EnumC6938qu[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, qu] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, qu] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, qu] */
    static {
        ?? r0 = new Enum("ACCEPT", 0);
        N = r0;
        ?? r1 = new Enum("REJECT", 1);
        O = r1;
        ?? r2 = new Enum("NONE", 2);
        P = r2;
        Q = new EnumC6938qu[]{r0, r1, r2};
    }

    public static EnumC6938qu valueOf(String str) {
        return (EnumC6938qu) Enum.valueOf(EnumC6938qu.class, str);
    }

    public static EnumC6938qu[] values() {
        return (EnumC6938qu[]) Q.clone();
    }
}
