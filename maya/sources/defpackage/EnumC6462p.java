package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6462p {
    public static final EnumC6462p N;
    public static final EnumC6462p O;
    public static final EnumC6462p P;
    public static final EnumC6462p Q;
    public static final /* synthetic */ EnumC6462p[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [p, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [p, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [p, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [p, java.lang.Enum] */
    static {
        ?? r0 = new Enum("READY", 0);
        N = r0;
        ?? r1 = new Enum("REBINDING", 1);
        O = r1;
        ?? r2 = new Enum("STOPPED", 2);
        P = r2;
        ?? r3 = new Enum("OFF", 3);
        Q = r3;
        R = new EnumC6462p[]{r0, r1, r2, r3};
    }

    public static EnumC6462p valueOf(String str) {
        return (EnumC6462p) Enum.valueOf(EnumC6462p.class, str);
    }

    public static EnumC6462p[] values() {
        return (EnumC6462p[]) R.clone();
    }
}
