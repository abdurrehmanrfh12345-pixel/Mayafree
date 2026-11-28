package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Nk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1396Nk2 {
    public static final EnumC1396Nk2 N;
    public static final EnumC1396Nk2 O;
    public static final EnumC1396Nk2 P;
    public static final EnumC1396Nk2 Q;
    public static final /* synthetic */ EnumC1396Nk2[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Nk2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Nk2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Nk2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, Nk2] */
    static {
        ?? r0 = new Enum("StartInput", 0);
        N = r0;
        ?? r1 = new Enum("StopInput", 1);
        O = r1;
        ?? r2 = new Enum("ShowKeyboard", 2);
        P = r2;
        ?? r3 = new Enum("HideKeyboard", 3);
        Q = r3;
        R = new EnumC1396Nk2[]{r0, r1, r2, r3};
    }

    public static EnumC1396Nk2 valueOf(String str) {
        return (EnumC1396Nk2) Enum.valueOf(EnumC1396Nk2.class, str);
    }

    public static EnumC1396Nk2[] values() {
        return (EnumC1396Nk2[]) R.clone();
    }
}
