package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ex, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3946ex {
    public static final EnumC3946ex N;
    public static final EnumC3946ex O;
    public static final EnumC3946ex P;
    public static final EnumC3946ex Q;
    public static final EnumC3946ex R;
    public static final /* synthetic */ EnumC3946ex[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [ex, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ex, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ex, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [ex, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [ex, java.lang.Enum] */
    static {
        ?? r0 = new Enum("UNKNOWN", 0);
        N = r0;
        ?? r1 = new Enum("INACTIVE", 1);
        O = r1;
        ?? r2 = new Enum("METERING", 2);
        P = r2;
        ?? r3 = new Enum("CONVERGED", 3);
        Q = r3;
        ?? r4 = new Enum("LOCKED", 4);
        R = r4;
        S = new EnumC3946ex[]{r0, r1, r2, r3, r4};
    }

    public static EnumC3946ex valueOf(String str) {
        return (EnumC3946ex) Enum.valueOf(EnumC3946ex.class, str);
    }

    public static EnumC3946ex[] values() {
        return (EnumC3946ex[]) S.clone();
    }
}
