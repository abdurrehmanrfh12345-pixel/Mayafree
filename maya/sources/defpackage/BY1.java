package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class BY1 {
    public static final BY1 N;
    public static final BY1 O;
    public static final BY1 P;
    public static final /* synthetic */ BY1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, BY1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, BY1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, BY1] */
    static {
        ?? r0 = new Enum("START", 0);
        N = r0;
        ?? r1 = new Enum("STOP", 1);
        O = r1;
        ?? r2 = new Enum("STOP_AND_RESET_REPLAY_CACHE", 2);
        P = r2;
        Q = new BY1[]{r0, r1, r2};
    }

    public static BY1 valueOf(String str) {
        return (BY1) Enum.valueOf(BY1.class, str);
    }

    public static BY1[] values() {
        return (BY1[]) Q.clone();
    }
}
