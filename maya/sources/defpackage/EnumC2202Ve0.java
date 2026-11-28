package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Ve0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2202Ve0 {
    public static final EnumC2202Ve0 N;
    public static final EnumC2202Ve0 O;
    public static final EnumC2202Ve0 P;
    public static final EnumC2202Ve0 Q;
    public static final EnumC2202Ve0 R;
    public static final EnumC2202Ve0 S;
    public static final EnumC2202Ve0 T;
    public static final EnumC2202Ve0 U;
    public static final /* synthetic */ EnumC2202Ve0[] V;

    /* JADX WARN: Type inference failed for: r0v0, types: [Ve0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Ve0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [Ve0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [Ve0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [Ve0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [Ve0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v2, types: [Ve0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v2, types: [Ve0, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NONE", 0);
        N = r0;
        ?? r1 = new Enum("QUOTA", 1);
        O = r1;
        ?? r2 = new Enum("TRIAL_OFF", 2);
        P = r2;
        ?? r3 = new Enum("BANNED", 3);
        Q = r3;
        ?? r4 = new Enum("BUSY", 4);
        R = r4;
        ?? r5 = new Enum("SERVER", 5);
        S = r5;
        ?? r6 = new Enum("UNTRUSTED", 6);
        T = r6;
        ?? r7 = new Enum("OFFLINE", 7);
        U = r7;
        V = new EnumC2202Ve0[]{r0, r1, r2, r3, r4, r5, r6, r7};
    }

    public static EnumC2202Ve0 valueOf(String str) {
        return (EnumC2202Ve0) Enum.valueOf(EnumC2202Ve0.class, str);
    }

    public static EnumC2202Ve0[] values() {
        return (EnumC2202Ve0[]) V.clone();
    }
}
