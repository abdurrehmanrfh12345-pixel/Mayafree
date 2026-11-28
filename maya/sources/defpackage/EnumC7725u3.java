package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: u3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7725u3 {
    public static final EnumC7725u3 N;
    public static final EnumC7725u3 O;
    public static final EnumC7725u3 P;
    public static final EnumC7725u3 Q;
    public static final EnumC7725u3 R;
    public static final /* synthetic */ EnumC7725u3[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u3] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, u3] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, u3] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, u3] */
    static {
        ?? r0 = new Enum("TERMS", 0);
        N = r0;
        ?? r1 = new Enum("AGE", 1);
        O = r1;
        ?? r2 = new Enum("RATED_INFO", 2);
        P = r2;
        ?? r3 = new Enum("RATED_CONFIRM", 3);
        Q = r3;
        ?? r4 = new Enum("BLOCKED", 4);
        R = r4;
        S = new EnumC7725u3[]{r0, r1, r2, r3, r4};
    }

    public static EnumC7725u3 valueOf(String str) {
        return (EnumC7725u3) Enum.valueOf(EnumC7725u3.class, str);
    }

    public static EnumC7725u3[] values() {
        return (EnumC7725u3[]) S.clone();
    }
}
