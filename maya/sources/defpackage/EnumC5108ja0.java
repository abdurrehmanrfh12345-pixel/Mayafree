package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: ja0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5108ja0 {
    public static final EnumC5108ja0 O;
    public static final EnumC5108ja0 P;
    public static final EnumC5108ja0[] Q;
    public static final /* synthetic */ EnumC5108ja0[] R;
    public final int N;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC5108ja0 EF0;

    static {
        EnumC1558Oz0 enumC1558Oz0 = EnumC1558Oz0.DOUBLE;
        EnumC5108ja0 enumC5108ja0 = new EnumC5108ja0("DOUBLE", 0, 0, 1, enumC1558Oz0);
        EnumC1558Oz0 enumC1558Oz02 = EnumC1558Oz0.FLOAT;
        EnumC5108ja0 enumC5108ja02 = new EnumC5108ja0("FLOAT", 1, 1, 1, enumC1558Oz02);
        EnumC1558Oz0 enumC1558Oz03 = EnumC1558Oz0.LONG;
        EnumC5108ja0 enumC5108ja03 = new EnumC5108ja0("INT64", 2, 2, 1, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja04 = new EnumC5108ja0("UINT64", 3, 3, 1, enumC1558Oz03);
        EnumC1558Oz0 enumC1558Oz04 = EnumC1558Oz0.INT;
        EnumC5108ja0 enumC5108ja05 = new EnumC5108ja0("INT32", 4, 4, 1, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja06 = new EnumC5108ja0("FIXED64", 5, 5, 1, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja07 = new EnumC5108ja0("FIXED32", 6, 6, 1, enumC1558Oz04);
        EnumC1558Oz0 enumC1558Oz05 = EnumC1558Oz0.BOOLEAN;
        EnumC5108ja0 enumC5108ja08 = new EnumC5108ja0("BOOL", 7, 7, 1, enumC1558Oz05);
        EnumC1558Oz0 enumC1558Oz06 = EnumC1558Oz0.STRING;
        EnumC5108ja0 enumC5108ja09 = new EnumC5108ja0("STRING", 8, 8, 1, enumC1558Oz06);
        EnumC1558Oz0 enumC1558Oz07 = EnumC1558Oz0.MESSAGE;
        EnumC5108ja0 enumC5108ja010 = new EnumC5108ja0("MESSAGE", 9, 9, 1, enumC1558Oz07);
        EnumC1558Oz0 enumC1558Oz08 = EnumC1558Oz0.BYTE_STRING;
        EnumC5108ja0 enumC5108ja011 = new EnumC5108ja0("BYTES", 10, 10, 1, enumC1558Oz08);
        EnumC5108ja0 enumC5108ja012 = new EnumC5108ja0("UINT32", 11, 11, 1, enumC1558Oz04);
        EnumC1558Oz0 enumC1558Oz09 = EnumC1558Oz0.ENUM;
        EnumC5108ja0 enumC5108ja013 = new EnumC5108ja0("ENUM", 12, 12, 1, enumC1558Oz09);
        EnumC5108ja0 enumC5108ja014 = new EnumC5108ja0("SFIXED32", 13, 13, 1, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja015 = new EnumC5108ja0("SFIXED64", 14, 14, 1, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja016 = new EnumC5108ja0("SINT32", 15, 15, 1, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja017 = new EnumC5108ja0("SINT64", 16, 16, 1, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja018 = new EnumC5108ja0("GROUP", 17, 17, 1, enumC1558Oz07);
        EnumC5108ja0 enumC5108ja019 = new EnumC5108ja0("DOUBLE_LIST", 18, 18, 2, enumC1558Oz0);
        EnumC5108ja0 enumC5108ja020 = new EnumC5108ja0("FLOAT_LIST", 19, 19, 2, enumC1558Oz02);
        EnumC5108ja0 enumC5108ja021 = new EnumC5108ja0("INT64_LIST", 20, 20, 2, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja022 = new EnumC5108ja0("UINT64_LIST", 21, 21, 2, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja023 = new EnumC5108ja0("INT32_LIST", 22, 22, 2, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja024 = new EnumC5108ja0("FIXED64_LIST", 23, 23, 2, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja025 = new EnumC5108ja0("FIXED32_LIST", 24, 24, 2, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja026 = new EnumC5108ja0("BOOL_LIST", 25, 25, 2, enumC1558Oz05);
        EnumC5108ja0 enumC5108ja027 = new EnumC5108ja0("STRING_LIST", 26, 26, 2, enumC1558Oz06);
        EnumC5108ja0 enumC5108ja028 = new EnumC5108ja0("MESSAGE_LIST", 27, 27, 2, enumC1558Oz07);
        EnumC5108ja0 enumC5108ja029 = new EnumC5108ja0("BYTES_LIST", 28, 28, 2, enumC1558Oz08);
        EnumC5108ja0 enumC5108ja030 = new EnumC5108ja0("UINT32_LIST", 29, 29, 2, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja031 = new EnumC5108ja0("ENUM_LIST", 30, 30, 2, enumC1558Oz09);
        EnumC5108ja0 enumC5108ja032 = new EnumC5108ja0("SFIXED32_LIST", 31, 31, 2, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja033 = new EnumC5108ja0("SFIXED64_LIST", 32, 32, 2, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja034 = new EnumC5108ja0("SINT32_LIST", 33, 33, 2, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja035 = new EnumC5108ja0("SINT64_LIST", 34, 34, 2, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja036 = new EnumC5108ja0("DOUBLE_LIST_PACKED", 35, 35, 3, enumC1558Oz0);
        O = enumC5108ja036;
        EnumC5108ja0 enumC5108ja037 = new EnumC5108ja0("FLOAT_LIST_PACKED", 36, 36, 3, enumC1558Oz02);
        EnumC5108ja0 enumC5108ja038 = new EnumC5108ja0("INT64_LIST_PACKED", 37, 37, 3, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja039 = new EnumC5108ja0("UINT64_LIST_PACKED", 38, 38, 3, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja040 = new EnumC5108ja0("INT32_LIST_PACKED", 39, 39, 3, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja041 = new EnumC5108ja0("FIXED64_LIST_PACKED", 40, 40, 3, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja042 = new EnumC5108ja0("FIXED32_LIST_PACKED", 41, 41, 3, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja043 = new EnumC5108ja0("BOOL_LIST_PACKED", 42, 42, 3, enumC1558Oz05);
        EnumC5108ja0 enumC5108ja044 = new EnumC5108ja0("UINT32_LIST_PACKED", 43, 43, 3, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja045 = new EnumC5108ja0("ENUM_LIST_PACKED", 44, 44, 3, enumC1558Oz09);
        EnumC5108ja0 enumC5108ja046 = new EnumC5108ja0("SFIXED32_LIST_PACKED", 45, 45, 3, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja047 = new EnumC5108ja0("SFIXED64_LIST_PACKED", 46, 46, 3, enumC1558Oz03);
        EnumC5108ja0 enumC5108ja048 = new EnumC5108ja0("SINT32_LIST_PACKED", 47, 47, 3, enumC1558Oz04);
        EnumC5108ja0 enumC5108ja049 = new EnumC5108ja0("SINT64_LIST_PACKED", 48, 48, 3, enumC1558Oz03);
        P = enumC5108ja049;
        R = new EnumC5108ja0[]{enumC5108ja0, enumC5108ja02, enumC5108ja03, enumC5108ja04, enumC5108ja05, enumC5108ja06, enumC5108ja07, enumC5108ja08, enumC5108ja09, enumC5108ja010, enumC5108ja011, enumC5108ja012, enumC5108ja013, enumC5108ja014, enumC5108ja015, enumC5108ja016, enumC5108ja017, enumC5108ja018, enumC5108ja019, enumC5108ja020, enumC5108ja021, enumC5108ja022, enumC5108ja023, enumC5108ja024, enumC5108ja025, enumC5108ja026, enumC5108ja027, enumC5108ja028, enumC5108ja029, enumC5108ja030, enumC5108ja031, enumC5108ja032, enumC5108ja033, enumC5108ja034, enumC5108ja035, enumC5108ja036, enumC5108ja037, enumC5108ja038, enumC5108ja039, enumC5108ja040, enumC5108ja041, enumC5108ja042, enumC5108ja043, enumC5108ja044, enumC5108ja045, enumC5108ja046, enumC5108ja047, enumC5108ja048, enumC5108ja049, new EnumC5108ja0("GROUP_LIST", 49, 49, 2, enumC1558Oz07), new EnumC5108ja0("MAP", 50, 50, 4, EnumC1558Oz0.VOID)};
        EnumC5108ja0[] values = values();
        Q = new EnumC5108ja0[values.length];
        for (EnumC5108ja0 enumC5108ja050 : values) {
            Q[enumC5108ja050.N] = enumC5108ja050;
        }
    }

    public EnumC5108ja0(String str, int i, int i2, int i3, EnumC1558Oz0 enumC1558Oz0) {
        this.N = i2;
        int C = AbstractC8195vw.C(i3);
        if (C == 1) {
            enumC1558Oz0.getClass();
        } else if (C == 3) {
            enumC1558Oz0.getClass();
        }
        if (i3 == 1) {
            enumC1558Oz0.ordinal();
        }
    }

    public static EnumC5108ja0 valueOf(String str) {
        return (EnumC5108ja0) Enum.valueOf(EnumC5108ja0.class, str);
    }

    public static EnumC5108ja0[] values() {
        return (EnumC5108ja0[]) R.clone();
    }

    public final int a() {
        return this.N;
    }
}
