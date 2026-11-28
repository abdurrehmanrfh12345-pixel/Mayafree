package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: qG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6780qG1 {
    public static final EnumC6780qG1 N;
    public static final EnumC6780qG1 O;
    public static final EnumC6780qG1 P;
    public static final /* synthetic */ EnumC6780qG1[] Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, qG1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, qG1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, qG1] */
    static {
        ?? r0 = new Enum("COMPONENT", 0);
        N = r0;
        ?? r1 = new Enum("RESOLVED", 1);
        O = r1;
        ?? r2 = new Enum("CHOOSER", 2);
        P = r2;
        Q = new EnumC6780qG1[]{r0, r1, r2};
    }

    public static EnumC6780qG1 valueOf(String str) {
        return (EnumC6780qG1) Enum.valueOf(EnumC6780qG1.class, str);
    }

    public static EnumC6780qG1[] values() {
        return (EnumC6780qG1[]) Q.clone();
    }
}
