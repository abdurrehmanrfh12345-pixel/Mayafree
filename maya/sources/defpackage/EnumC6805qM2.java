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
/* renamed from: qM2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6805qM2 {
    public static final EnumC6805qM2 O;
    public static final EnumC6805qM2 P;
    public static final EnumC6805qM2[] Q;
    public static final /* synthetic */ EnumC6805qM2[] R;
    public final int N;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC6805qM2 EF0;

    static {
        EnumC3555dN2 enumC3555dN2 = EnumC3555dN2.R;
        EnumC6805qM2 enumC6805qM2 = new EnumC6805qM2("DOUBLE", 0, 0, 1, enumC3555dN2);
        EnumC3555dN2 enumC3555dN22 = EnumC3555dN2.Q;
        EnumC6805qM2 enumC6805qM22 = new EnumC6805qM2("FLOAT", 1, 1, 1, enumC3555dN22);
        EnumC3555dN2 enumC3555dN23 = EnumC3555dN2.P;
        EnumC6805qM2 enumC6805qM23 = new EnumC6805qM2("INT64", 2, 2, 1, enumC3555dN23);
        EnumC6805qM2 enumC6805qM24 = new EnumC6805qM2("UINT64", 3, 3, 1, enumC3555dN23);
        EnumC3555dN2 enumC3555dN24 = EnumC3555dN2.O;
        EnumC6805qM2 enumC6805qM25 = new EnumC6805qM2("INT32", 4, 4, 1, enumC3555dN24);
        EnumC6805qM2 enumC6805qM26 = new EnumC6805qM2("FIXED64", 5, 5, 1, enumC3555dN23);
        EnumC6805qM2 enumC6805qM27 = new EnumC6805qM2("FIXED32", 6, 6, 1, enumC3555dN24);
        EnumC3555dN2 enumC3555dN25 = EnumC3555dN2.S;
        EnumC6805qM2 enumC6805qM28 = new EnumC6805qM2("BOOL", 7, 7, 1, enumC3555dN25);
        EnumC3555dN2 enumC3555dN26 = EnumC3555dN2.T;
        EnumC6805qM2 enumC6805qM29 = new EnumC6805qM2("STRING", 8, 8, 1, enumC3555dN26);
        EnumC3555dN2 enumC3555dN27 = EnumC3555dN2.W;
        EnumC6805qM2 enumC6805qM210 = new EnumC6805qM2("MESSAGE", 9, 9, 1, enumC3555dN27);
        EnumC3555dN2 enumC3555dN28 = EnumC3555dN2.U;
        EnumC6805qM2 enumC6805qM211 = new EnumC6805qM2("BYTES", 10, 10, 1, enumC3555dN28);
        EnumC6805qM2 enumC6805qM212 = new EnumC6805qM2("UINT32", 11, 11, 1, enumC3555dN24);
        EnumC3555dN2 enumC3555dN29 = EnumC3555dN2.V;
        EnumC6805qM2 enumC6805qM213 = new EnumC6805qM2("ENUM", 12, 12, 1, enumC3555dN29);
        EnumC6805qM2 enumC6805qM214 = new EnumC6805qM2("SFIXED32", 13, 13, 1, enumC3555dN24);
        EnumC6805qM2 enumC6805qM215 = new EnumC6805qM2("SFIXED64", 14, 14, 1, enumC3555dN23);
        EnumC6805qM2 enumC6805qM216 = new EnumC6805qM2("SINT32", 15, 15, 1, enumC3555dN24);
        EnumC6805qM2 enumC6805qM217 = new EnumC6805qM2("SINT64", 16, 16, 1, enumC3555dN23);
        EnumC6805qM2 enumC6805qM218 = new EnumC6805qM2("GROUP", 17, 17, 1, enumC3555dN27);
        EnumC6805qM2 enumC6805qM219 = new EnumC6805qM2("DOUBLE_LIST", 18, 18, 2, enumC3555dN2);
        EnumC6805qM2 enumC6805qM220 = new EnumC6805qM2("FLOAT_LIST", 19, 19, 2, enumC3555dN22);
        EnumC6805qM2 enumC6805qM221 = new EnumC6805qM2("INT64_LIST", 20, 20, 2, enumC3555dN23);
        EnumC6805qM2 enumC6805qM222 = new EnumC6805qM2("UINT64_LIST", 21, 21, 2, enumC3555dN23);
        EnumC6805qM2 enumC6805qM223 = new EnumC6805qM2("INT32_LIST", 22, 22, 2, enumC3555dN24);
        EnumC6805qM2 enumC6805qM224 = new EnumC6805qM2("FIXED64_LIST", 23, 23, 2, enumC3555dN23);
        EnumC6805qM2 enumC6805qM225 = new EnumC6805qM2("FIXED32_LIST", 24, 24, 2, enumC3555dN24);
        EnumC6805qM2 enumC6805qM226 = new EnumC6805qM2("BOOL_LIST", 25, 25, 2, enumC3555dN25);
        EnumC6805qM2 enumC6805qM227 = new EnumC6805qM2("STRING_LIST", 26, 26, 2, enumC3555dN26);
        EnumC6805qM2 enumC6805qM228 = new EnumC6805qM2("MESSAGE_LIST", 27, 27, 2, enumC3555dN27);
        EnumC6805qM2 enumC6805qM229 = new EnumC6805qM2("BYTES_LIST", 28, 28, 2, enumC3555dN28);
        EnumC6805qM2 enumC6805qM230 = new EnumC6805qM2("UINT32_LIST", 29, 29, 2, enumC3555dN24);
        EnumC6805qM2 enumC6805qM231 = new EnumC6805qM2("ENUM_LIST", 30, 30, 2, enumC3555dN29);
        EnumC6805qM2 enumC6805qM232 = new EnumC6805qM2("SFIXED32_LIST", 31, 31, 2, enumC3555dN24);
        EnumC6805qM2 enumC6805qM233 = new EnumC6805qM2("SFIXED64_LIST", 32, 32, 2, enumC3555dN23);
        EnumC6805qM2 enumC6805qM234 = new EnumC6805qM2("SINT32_LIST", 33, 33, 2, enumC3555dN24);
        EnumC6805qM2 enumC6805qM235 = new EnumC6805qM2("SINT64_LIST", 34, 34, 2, enumC3555dN23);
        EnumC6805qM2 enumC6805qM236 = new EnumC6805qM2("DOUBLE_LIST_PACKED", 35, 35, 3, enumC3555dN2);
        O = enumC6805qM236;
        EnumC6805qM2 enumC6805qM237 = new EnumC6805qM2("FLOAT_LIST_PACKED", 36, 36, 3, enumC3555dN22);
        EnumC6805qM2 enumC6805qM238 = new EnumC6805qM2("INT64_LIST_PACKED", 37, 37, 3, enumC3555dN23);
        EnumC6805qM2 enumC6805qM239 = new EnumC6805qM2("UINT64_LIST_PACKED", 38, 38, 3, enumC3555dN23);
        EnumC6805qM2 enumC6805qM240 = new EnumC6805qM2("INT32_LIST_PACKED", 39, 39, 3, enumC3555dN24);
        EnumC6805qM2 enumC6805qM241 = new EnumC6805qM2("FIXED64_LIST_PACKED", 40, 40, 3, enumC3555dN23);
        EnumC6805qM2 enumC6805qM242 = new EnumC6805qM2("FIXED32_LIST_PACKED", 41, 41, 3, enumC3555dN24);
        EnumC6805qM2 enumC6805qM243 = new EnumC6805qM2("BOOL_LIST_PACKED", 42, 42, 3, enumC3555dN25);
        EnumC6805qM2 enumC6805qM244 = new EnumC6805qM2("UINT32_LIST_PACKED", 43, 43, 3, enumC3555dN24);
        EnumC6805qM2 enumC6805qM245 = new EnumC6805qM2("ENUM_LIST_PACKED", 44, 44, 3, enumC3555dN29);
        EnumC6805qM2 enumC6805qM246 = new EnumC6805qM2("SFIXED32_LIST_PACKED", 45, 45, 3, enumC3555dN24);
        EnumC6805qM2 enumC6805qM247 = new EnumC6805qM2("SFIXED64_LIST_PACKED", 46, 46, 3, enumC3555dN23);
        EnumC6805qM2 enumC6805qM248 = new EnumC6805qM2("SINT32_LIST_PACKED", 47, 47, 3, enumC3555dN24);
        EnumC6805qM2 enumC6805qM249 = new EnumC6805qM2("SINT64_LIST_PACKED", 48, 48, 3, enumC3555dN23);
        P = enumC6805qM249;
        R = new EnumC6805qM2[]{enumC6805qM2, enumC6805qM22, enumC6805qM23, enumC6805qM24, enumC6805qM25, enumC6805qM26, enumC6805qM27, enumC6805qM28, enumC6805qM29, enumC6805qM210, enumC6805qM211, enumC6805qM212, enumC6805qM213, enumC6805qM214, enumC6805qM215, enumC6805qM216, enumC6805qM217, enumC6805qM218, enumC6805qM219, enumC6805qM220, enumC6805qM221, enumC6805qM222, enumC6805qM223, enumC6805qM224, enumC6805qM225, enumC6805qM226, enumC6805qM227, enumC6805qM228, enumC6805qM229, enumC6805qM230, enumC6805qM231, enumC6805qM232, enumC6805qM233, enumC6805qM234, enumC6805qM235, enumC6805qM236, enumC6805qM237, enumC6805qM238, enumC6805qM239, enumC6805qM240, enumC6805qM241, enumC6805qM242, enumC6805qM243, enumC6805qM244, enumC6805qM245, enumC6805qM246, enumC6805qM247, enumC6805qM248, enumC6805qM249, new EnumC6805qM2("GROUP_LIST", 49, 49, 2, enumC3555dN27), new EnumC6805qM2("MAP", 50, 50, 4, EnumC3555dN2.N)};
        EnumC6805qM2[] values = values();
        Q = new EnumC6805qM2[values.length];
        for (EnumC6805qM2 enumC6805qM250 : values) {
            Q[enumC6805qM250.N] = enumC6805qM250;
        }
    }

    public EnumC6805qM2(String str, int i, int i2, int i3, EnumC3555dN2 enumC3555dN2) {
        this.N = i2;
        int i4 = i3 - 1;
        if (i4 == 1) {
            enumC3555dN2.getClass();
        } else if (i4 == 3) {
            enumC3555dN2.getClass();
        }
        if (i3 == 1) {
            EnumC3555dN2 enumC3555dN22 = EnumC3555dN2.N;
            enumC3555dN2.ordinal();
        }
    }

    public static EnumC6805qM2[] values() {
        return (EnumC6805qM2[]) R.clone();
    }

    public final int a() {
        return this.N;
    }
}
