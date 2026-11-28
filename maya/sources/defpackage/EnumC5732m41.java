package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: m41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5732m41 {
    public static final EnumC5732m41 N;
    public static final EnumC5732m41 O;
    public static final EnumC5732m41 P;
    public static final EnumC5732m41 Q;
    public static final EnumC5732m41 R;
    public static final /* synthetic */ EnumC5732m41[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, m41] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, m41] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, m41] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, m41] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, m41] */
    static {
        ?? r0 = new Enum("IDLE", 0);
        N = r0;
        ?? r1 = new Enum("CONNECTING", 1);
        O = r1;
        ?? r2 = new Enum("LISTENING", 2);
        P = r2;
        ?? r3 = new Enum("SPEAKING", 3);
        Q = r3;
        ?? r4 = new Enum("ERROR", 4);
        R = r4;
        S = new EnumC5732m41[]{r0, r1, r2, r3, r4};
    }

    public static EnumC5732m41 valueOf(String str) {
        return (EnumC5732m41) Enum.valueOf(EnumC5732m41.class, str);
    }

    public static EnumC5732m41[] values() {
        return (EnumC5732m41[]) S.clone();
    }
}
