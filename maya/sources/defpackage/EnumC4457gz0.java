package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: gz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4457gz0 {
    public static final EnumC4457gz0 N;
    public static final EnumC4457gz0 O;
    public static final EnumC4457gz0 P;
    public static final /* synthetic */ EnumC4457gz0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, gz0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, gz0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, gz0] */
    static {
        ?? r0 = new Enum("FRIENDLY", 0);
        N = r0;
        ?? r1 = new Enum("ROMANTIC", 1);
        O = r1;
        ?? r2 = new Enum("INTENSE", 2);
        P = r2;
        Q = new EnumC4457gz0[]{r0, r1, r2};
    }

    public static EnumC4457gz0 valueOf(String str) {
        return (EnumC4457gz0) Enum.valueOf(EnumC4457gz0.class, str);
    }

    public static EnumC4457gz0[] values() {
        return (EnumC4457gz0[]) Q.clone();
    }

    public final String a() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "friendly";
        }
        if (ordinal == 1) {
            return "romantic";
        }
        if (ordinal == 2) {
            return "intense";
        }
        throw new RuntimeException();
    }
}
