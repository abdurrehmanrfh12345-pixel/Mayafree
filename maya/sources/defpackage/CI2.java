package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CI2 {
    public static final CI2 N;
    public static final /* synthetic */ CI2[] O;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, CI2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, CI2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, CI2] */
    static {
        ?? r0 = new Enum("DEFAULT", 0);
        N = r0;
        O = new CI2[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static CI2[] values() {
        return (CI2[]) O.clone();
    }
}
