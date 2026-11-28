package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ov, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6442ov {
    public static final EnumC6442ov N;
    public static final EnumC6442ov O;
    public static final EnumC6442ov P;
    public static final /* synthetic */ EnumC6442ov[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, ov] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, ov] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ov] */
    static {
        ?? r0 = new Enum("YES", 0);
        N = r0;
        ?? r1 = new Enum("NO", 1);
        O = r1;
        ?? r2 = new Enum("UNKNOWN", 2);
        P = r2;
        Q = new EnumC6442ov[]{r0, r1, r2};
    }

    public static EnumC6442ov valueOf(String str) {
        return (EnumC6442ov) Enum.valueOf(EnumC6442ov.class, str);
    }

    public static EnumC6442ov[] values() {
        return (EnumC6442ov[]) Q.clone();
    }
}
