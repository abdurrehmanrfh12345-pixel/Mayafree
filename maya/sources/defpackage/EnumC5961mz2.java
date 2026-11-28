package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5961mz2 {
    public static final EnumC5961mz2 N;
    public static final /* synthetic */ EnumC5961mz2[] O;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, mz2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, mz2] */
    static {
        ?? r0 = new Enum("FULL", 0);
        N = r0;
        O = new EnumC5961mz2[]{r0, new Enum("ONESHOT", 1)};
    }

    public static EnumC5961mz2 valueOf(String str) {
        return (EnumC5961mz2) Enum.valueOf(EnumC5961mz2.class, str);
    }

    public static EnumC5961mz2[] values() {
        return (EnumC5961mz2[]) O.clone();
    }
}
