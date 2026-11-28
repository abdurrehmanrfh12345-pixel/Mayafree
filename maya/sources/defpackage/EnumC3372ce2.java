package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ce2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3372ce2 {
    public static final EnumC3372ce2 N;
    public static final EnumC3372ce2 O;
    public static final EnumC3372ce2 P;
    public static final /* synthetic */ EnumC3372ce2[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [ce2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ce2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ce2, java.lang.Enum] */
    static {
        ?? r0 = new Enum("ON", 0);
        N = r0;
        ?? r1 = new Enum("OFF", 1);
        O = r1;
        ?? r2 = new Enum("UNKNOWN", 2);
        P = r2;
        Q = new EnumC3372ce2[]{r0, r1, r2};
    }

    public static EnumC3372ce2 valueOf(String str) {
        return (EnumC3372ce2) Enum.valueOf(EnumC3372ce2.class, str);
    }

    public static EnumC3372ce2[] values() {
        return (EnumC3372ce2[]) Q.clone();
    }

    public final boolean a(boolean z) {
        return this == (z ? N : O);
    }
}
