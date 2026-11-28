package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AT {
    private static final /* synthetic */ InterfaceC2729a50 $ENTRIES;
    private static final /* synthetic */ AT[] $VALUES;
    public static final AT SHOULD_HAVE_RESPONDED = new AT("SHOULD_HAVE_RESPONDED", 0);
    public static final AT SHOULD_NOT_HAVE_RESPONDED = new AT("SHOULD_NOT_HAVE_RESPONDED", 1);

    private static final /* synthetic */ AT[] $values() {
        return new AT[]{SHOULD_HAVE_RESPONDED, SHOULD_NOT_HAVE_RESPONDED};
    }

    static {
        AT[] $values = $values();
        $VALUES = $values;
        $ENTRIES = new C2980b50($values);
    }

    private AT(String str, int i) {
    }

    public static InterfaceC2729a50 getEntries() {
        return $ENTRIES;
    }

    public static AT valueOf(String str) {
        return (AT) Enum.valueOf(AT.class, str);
    }

    public static AT[] values() {
        return (AT[]) $VALUES.clone();
    }
}
