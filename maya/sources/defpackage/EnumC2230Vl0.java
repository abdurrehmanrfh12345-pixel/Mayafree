package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Vl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2230Vl0 {
    public static final EnumC2230Vl0 N;
    public static final EnumC2230Vl0 O;
    public static final EnumC2230Vl0 P;
    public static final /* synthetic */ EnumC2230Vl0[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Vl0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Vl0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Vl0] */
    static {
        ?? r0 = new Enum("Cursor", 0);
        N = r0;
        ?? r1 = new Enum("SelectionStart", 1);
        O = r1;
        ?? r2 = new Enum("SelectionEnd", 2);
        P = r2;
        Q = new EnumC2230Vl0[]{r0, r1, r2};
    }

    public static EnumC2230Vl0 valueOf(String str) {
        return (EnumC2230Vl0) Enum.valueOf(EnumC2230Vl0.class, str);
    }

    public static EnumC2230Vl0[] values() {
        return (EnumC2230Vl0[]) Q.clone();
    }
}
