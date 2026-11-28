package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Rc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1778Rc0 {
    public static final EnumC1778Rc0 N;
    public static final EnumC1778Rc0 O;
    public static final EnumC1778Rc0 P;
    public static final /* synthetic */ EnumC1778Rc0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Rc0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Rc0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Rc0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Rc0] */
    static {
        ?? r0 = new Enum("Active", 0);
        N = r0;
        ?? r1 = new Enum("ActiveParent", 1);
        O = r1;
        ?? r2 = new Enum("Captured", 2);
        ?? r3 = new Enum("Inactive", 3);
        P = r3;
        Q = new EnumC1778Rc0[]{r0, r1, r2, r3};
    }

    public static EnumC1778Rc0 valueOf(String str) {
        return (EnumC1778Rc0) Enum.valueOf(EnumC1778Rc0.class, str);
    }

    public static EnumC1778Rc0[] values() {
        return (EnumC1778Rc0[]) Q.clone();
    }

    public final boolean a() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return true;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                return true;
            }
            if (ordinal != 3) {
                throw new RuntimeException();
            }
        }
        return false;
    }
}
