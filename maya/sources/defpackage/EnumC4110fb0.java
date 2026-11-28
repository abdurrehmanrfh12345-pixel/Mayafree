package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: fb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4110fb0 {
    public static final EnumC4110fb0 N;
    public static final EnumC4110fb0 O;
    public static final EnumC4110fb0 P;
    public static final /* synthetic */ EnumC4110fb0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, fb0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, fb0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, fb0] */
    static {
        ?? r0 = new Enum("READY", 0);
        N = r0;
        ?? r1 = new Enum("NONE_ENROLLED", 1);
        O = r1;
        ?? r2 = new Enum("NO_HARDWARE", 2);
        P = r2;
        Q = new EnumC4110fb0[]{r0, r1, r2};
    }

    public static EnumC4110fb0 valueOf(String str) {
        return (EnumC4110fb0) Enum.valueOf(EnumC4110fb0.class, str);
    }

    public static EnumC4110fb0[] values() {
        return (EnumC4110fb0[]) Q.clone();
    }
}
