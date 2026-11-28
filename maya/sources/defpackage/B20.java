package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class B20 {
    public static final B20 N;
    public static final B20 O;
    public static final B20 P;
    public static final /* synthetic */ B20[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [B20, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [B20, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [B20, java.lang.Enum] */
    static {
        ?? r0 = new Enum("OWN_KEY", 0);
        N = r0;
        ?? r1 = new Enum("RELAY", 1);
        O = r1;
        ?? r2 = new Enum("APP", 2);
        P = r2;
        Q = new B20[]{r0, r1, r2};
    }

    public static B20 valueOf(String str) {
        return (B20) Enum.valueOf(B20.class, str);
    }

    public static B20[] values() {
        return (B20[]) Q.clone();
    }
}
