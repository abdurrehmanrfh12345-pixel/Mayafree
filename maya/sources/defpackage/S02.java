package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class S02 {
    public static final S02 N;
    public static final S02 O;
    public static final /* synthetic */ S02[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, S02] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, S02] */
    static {
        ?? r0 = new Enum("THUMB", 0);
        N = r0;
        ?? r1 = new Enum("TRACK", 1);
        O = r1;
        P = new S02[]{r0, r1};
    }

    public static S02 valueOf(String str) {
        return (S02) Enum.valueOf(S02.class, str);
    }

    public static S02[] values() {
        return (S02[]) P.clone();
    }
}
