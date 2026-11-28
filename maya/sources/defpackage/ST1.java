package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ST1 {
    private static final /* synthetic */ InterfaceC2729a50 $ENTRIES;
    private static final /* synthetic */ ST1[] $VALUES;
    public static final RT1 Companion;
    private final String label;
    private final float offset;
    public static final ST1 ALERT = new ST1("ALERT", 0, -0.15f, "Alert");
    public static final ST1 BALANCED = new ST1("BALANCED", 1, 0.0f, "Balanced");
    public static final ST1 RESERVED = new ST1("RESERVED", 2, 0.15f, "Reserved");

    private static final /* synthetic */ ST1[] $values() {
        return new ST1[]{ALERT, BALANCED, RESERVED};
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, RT1] */
    static {
        ST1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = new C2980b50($values);
        Companion = new Object();
    }

    private ST1(String str, int i, float f, String str2) {
        this.offset = f;
        this.label = str2;
    }

    public static InterfaceC2729a50 getEntries() {
        return $ENTRIES;
    }

    public static ST1 valueOf(String str) {
        return (ST1) Enum.valueOf(ST1.class, str);
    }

    public static ST1[] values() {
        return (ST1[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }

    public final float getOffset() {
        return this.offset;
    }
}
