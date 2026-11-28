package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: tT, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC7579tT {
    public static final EnumC7579tT N;
    public static final EnumC7579tT O;
    public static final EnumC7579tT P;
    public static final /* synthetic */ EnumC7579tT[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [tT, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [tT, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [tT, java.lang.Enum] */
    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        N = r0;
        ?? r1 = new Enum("UNDECIDED", 1);
        O = r1;
        ?? r2 = new Enum("RESUMED", 2);
        P = r2;
        Q = new EnumC7579tT[]{r0, r1, r2};
    }

    public static EnumC7579tT valueOf(String str) {
        return (EnumC7579tT) Enum.valueOf(EnumC7579tT.class, str);
    }

    public static EnumC7579tT[] values() {
        return (EnumC7579tT[]) Q.clone();
    }
}
