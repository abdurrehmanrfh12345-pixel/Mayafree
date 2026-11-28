package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: yx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC8950yx0 {
    public static final EnumC8950yx0 N;
    public static final EnumC8950yx0 O;
    public static final EnumC8950yx0 P;
    public static final /* synthetic */ EnumC8950yx0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [yx0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [yx0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [yx0, java.lang.Enum] */
    static {
        ?? r0 = new Enum("Focused", 0);
        N = r0;
        ?? r1 = new Enum("UnfocusedEmpty", 1);
        O = r1;
        ?? r2 = new Enum("UnfocusedNotEmpty", 2);
        P = r2;
        Q = new EnumC8950yx0[]{r0, r1, r2};
    }

    public static EnumC8950yx0 valueOf(String str) {
        return (EnumC8950yx0) Enum.valueOf(EnumC8950yx0.class, str);
    }

    public static EnumC8950yx0[] values() {
        return (EnumC8950yx0[]) Q.clone();
    }
}
