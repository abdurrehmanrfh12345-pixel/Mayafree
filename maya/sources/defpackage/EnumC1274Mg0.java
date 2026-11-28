package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Mg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1274Mg0 {
    public static final EnumC1274Mg0 N;
    public static final EnumC1274Mg0 O;
    public static final EnumC1274Mg0 P;
    public static final EnumC1274Mg0 Q;
    public static final EnumC1274Mg0 R;
    public static final /* synthetic */ EnumC1274Mg0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Mg0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Mg0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Mg0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Mg0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, Mg0] */
    static {
        ?? r0 = new Enum("NO_NETWORK", 0);
        N = r0;
        ?? r1 = new Enum("NOT_VALIDATED", 1);
        O = r1;
        ?? r2 = new Enum("ONLINE", 2);
        P = r2;
        ?? r3 = new Enum("ONLINE_VPN", 3);
        Q = r3;
        ?? r4 = new Enum("APP_BLOCKED", 4);
        R = r4;
        S = new EnumC1274Mg0[]{r0, r1, r2, r3, r4};
    }

    public static EnumC1274Mg0 valueOf(String str) {
        return (EnumC1274Mg0) Enum.valueOf(EnumC1274Mg0.class, str);
    }

    public static EnumC1274Mg0[] values() {
        return (EnumC1274Mg0[]) S.clone();
    }
}
