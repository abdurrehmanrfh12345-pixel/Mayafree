package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: qM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6804qM1 {
    private static final /* synthetic */ InterfaceC2729a50 $ENTRIES;
    private static final /* synthetic */ EnumC6804qM1[] $VALUES;
    public static final EnumC6804qM1 FORWARD = new EnumC6804qM1("FORWARD", 0);
    public static final EnumC6804qM1 ABSTAIN = new EnumC6804qM1("ABSTAIN", 1);
    public static final EnumC6804qM1 SUPPRESS = new EnumC6804qM1("SUPPRESS", 2);

    private static final /* synthetic */ EnumC6804qM1[] $values() {
        return new EnumC6804qM1[]{FORWARD, ABSTAIN, SUPPRESS};
    }

    static {
        EnumC6804qM1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = new C2980b50($values);
    }

    private EnumC6804qM1(String str, int i) {
    }

    public static InterfaceC2729a50 getEntries() {
        return $ENTRIES;
    }

    public static EnumC6804qM1 valueOf(String str) {
        return (EnumC6804qM1) Enum.valueOf(EnumC6804qM1.class, str);
    }

    public static EnumC6804qM1[] values() {
        return (EnumC6804qM1[]) $VALUES.clone();
    }
}
