package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: gg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4381gg0 {
    public static final EnumC4381gg0 N;
    public static final EnumC4381gg0 O;
    public static final EnumC4381gg0 P;
    public static final EnumC4381gg0 Q;
    public static final EnumC4381gg0 R;
    public static final /* synthetic */ EnumC4381gg0[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [gg0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [gg0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [gg0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [gg0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [gg0, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NO_PERMISSION", 0);
        N = r0;
        ?? r1 = new Enum("NO_MODEL", 1);
        O = r1;
        ?? r2 = new Enum("NO_FACES_SAVED", 2);
        P = r2;
        ?? r3 = new Enum("LOW_BATTERY", 3);
        Q = r3;
        ?? r4 = new Enum("CANCELLED", 4);
        R = r4;
        S = new EnumC4381gg0[]{r0, r1, r2, r3, r4};
    }

    public static EnumC4381gg0 valueOf(String str) {
        return (EnumC4381gg0) Enum.valueOf(EnumC4381gg0.class, str);
    }

    public static EnumC4381gg0[] values() {
        return (EnumC4381gg0[]) S.clone();
    }
}
