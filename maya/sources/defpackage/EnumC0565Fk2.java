package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Fk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0565Fk2 {
    public static final EnumC0565Fk2 N;
    public static final /* synthetic */ EnumC0565Fk2[] O;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0565Fk2 EF0;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Fk2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Fk2] */
    static {
        ?? r0 = new Enum("Filled", 0);
        ?? r1 = new Enum("Outlined", 1);
        N = r1;
        O = new EnumC0565Fk2[]{r0, r1};
    }

    public static EnumC0565Fk2 valueOf(String str) {
        return (EnumC0565Fk2) Enum.valueOf(EnumC0565Fk2.class, str);
    }

    public static EnumC0565Fk2[] values() {
        return (EnumC0565Fk2[]) O.clone();
    }
}
