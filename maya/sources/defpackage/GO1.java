package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GO1 {
    public static final GO1 N;
    public static final GO1 O;
    public static final GO1 P;
    public static final /* synthetic */ GO1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, GO1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, GO1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, GO1] */
    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        N = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        O = r1;
        ?? r2 = new Enum("DEVICE_CHARGING", 2);
        P = r2;
        Q = new GO1[]{r0, r1, r2};
    }

    public static GO1 valueOf(String str) {
        return (GO1) Enum.valueOf(GO1.class, str);
    }

    public static GO1[] values() {
        return (GO1[]) Q.clone();
    }
}
