package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: g50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4233g50 {
    public static final EnumC4233g50 N;
    public static final EnumC4233g50 O;
    public static final EnumC4233g50 P;
    public static final EnumC4233g50 Q;
    public static final /* synthetic */ EnumC4233g50[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [g50, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [g50, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [g50, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [g50, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [g50, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [g50, java.lang.Enum] */
    static {
        ?? r0 = new Enum("REQUEST", 0);
        N = r0;
        ?? r1 = new Enum("ACTION", 1);
        O = r1;
        ?? r2 = new Enum("MISSION", 2);
        ?? r3 = new Enum("OBSERVATION", 3);
        P = r3;
        ?? r4 = new Enum("CORRECTION", 4);
        Q = r4;
        R = new EnumC4233g50[]{r0, r1, r2, r3, r4, new Enum("CONVERSATION", 5)};
    }

    public static EnumC4233g50 valueOf(String str) {
        return (EnumC4233g50) Enum.valueOf(EnumC4233g50.class, str);
    }

    public static EnumC4233g50[] values() {
        return (EnumC4233g50[]) R.clone();
    }
}
