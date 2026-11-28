package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: rH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC7033rH1 {
    private static final /* synthetic */ InterfaceC2729a50 $ENTRIES;
    private static final /* synthetic */ EnumC7033rH1[] $VALUES;
    public static final EnumC7033rH1 SOLO = new EnumC7033rH1("SOLO", 0);
    public static final EnumC7033rH1 CONVERSATION = new EnumC7033rH1("CONVERSATION", 1);
    public static final EnumC7033rH1 MEDIA = new EnumC7033rH1("MEDIA", 2);
    public static final EnumC7033rH1 MAYA_SPEAKING = new EnumC7033rH1("MAYA_SPEAKING", 3);

    private static final /* synthetic */ EnumC7033rH1[] $values() {
        return new EnumC7033rH1[]{SOLO, CONVERSATION, MEDIA, MAYA_SPEAKING};
    }

    static {
        EnumC7033rH1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = new C2980b50($values);
    }

    private EnumC7033rH1(String str, int i) {
    }

    public static InterfaceC2729a50 getEntries() {
        return $ENTRIES;
    }

    public static EnumC7033rH1 valueOf(String str) {
        return (EnumC7033rH1) Enum.valueOf(EnumC7033rH1.class, str);
    }

    public static EnumC7033rH1[] values() {
        return (EnumC7033rH1[]) $VALUES.clone();
    }
}
