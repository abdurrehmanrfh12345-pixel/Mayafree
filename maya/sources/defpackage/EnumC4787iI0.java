package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: iI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4787iI0 {
    public static final EnumC4787iI0 N;
    public static final EnumC4787iI0 O;
    public static final EnumC4787iI0 P;
    public static final EnumC4787iI0 Q;
    public static final EnumC4787iI0 R;
    public static final EnumC4787iI0 S;
    public static final EnumC4787iI0 T;
    public static final /* synthetic */ EnumC4787iI0[] U;

    /* JADX WARN: Type inference failed for: r0v0, types: [iI0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [iI0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [iI0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [iI0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [iI0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [iI0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v2, types: [iI0, java.lang.Enum] */
    static {
        ?? r0 = new Enum("CHECKING", 0);
        N = r0;
        ?? r1 = new Enum("NO_KEY", 1);
        O = r1;
        ?? r2 = new Enum("LICENSED", 2);
        P = r2;
        ?? r3 = new Enum("LOCKED", 3);
        Q = r3;
        ?? r4 = new Enum("OFFLINE", 4);
        R = r4;
        ?? r5 = new Enum("SUSPENDED", 5);
        S = r5;
        ?? r6 = new Enum("UPDATE_REQUIRED", 6);
        T = r6;
        U = new EnumC4787iI0[]{r0, r1, r2, r3, r4, r5, r6};
    }

    public static EnumC4787iI0 valueOf(String str) {
        return (EnumC4787iI0) Enum.valueOf(EnumC4787iI0.class, str);
    }

    public static EnumC4787iI0[] values() {
        return (EnumC4787iI0[]) U.clone();
    }
}
