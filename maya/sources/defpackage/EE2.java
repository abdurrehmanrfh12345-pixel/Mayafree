package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF12' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public class EE2 {
    public static final AE2 P;
    public static final BE2 Q;
    public static final CE2 R;
    public static final /* synthetic */ EE2[] S;
    public final FE2 N;
    public final int O;

    /* JADX INFO: Fake field, exist only in values array */
    EE2 EF10;

    /* JADX INFO: Fake field, exist only in values array */
    EE2 EF11;

    /* JADX INFO: Fake field, exist only in values array */
    EE2 EF12;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [EE2, AE2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [CE2, EE2] */
    /* JADX WARN: Type inference failed for: r8v2, types: [EE2, BE2] */
    static {
        EE2 ee2 = new EE2("DOUBLE", 0, FE2.DOUBLE, 1);
        EE2 ee22 = new EE2("FLOAT", 1, FE2.FLOAT, 5);
        FE2 fe2 = FE2.LONG;
        EE2 ee23 = new EE2("INT64", 2, fe2, 0);
        EE2 ee24 = new EE2("UINT64", 3, fe2, 0);
        FE2 fe22 = FE2.INT;
        EE2 ee25 = new EE2("INT32", 4, fe22, 0);
        EE2 ee26 = new EE2("FIXED64", 5, fe2, 1);
        EE2 ee27 = new EE2("FIXED32", 6, fe22, 5);
        EE2 ee28 = new EE2("BOOL", 7, FE2.BOOLEAN, 0);
        ?? ee29 = new EE2("STRING", 8, FE2.STRING, 2);
        P = ee29;
        FE2 fe23 = FE2.MESSAGE;
        ?? ee210 = new EE2("GROUP", 9, fe23, 3);
        Q = ee210;
        ?? ee211 = new EE2("MESSAGE", 10, fe23, 2);
        R = ee211;
        S = new EE2[]{ee2, ee22, ee23, ee24, ee25, ee26, ee27, ee28, ee29, ee210, ee211, new EE2("BYTES", 11, FE2.BYTE_STRING, 2), new EE2("UINT32", 12, fe22, 0), new EE2("ENUM", 13, FE2.ENUM, 0), new EE2("SFIXED32", 14, fe22, 5), new EE2("SFIXED64", 15, fe2, 1), new EE2("SINT32", 16, fe22, 0), new EE2("SINT64", 17, fe2, 0)};
    }

    public EE2(String str, int i, FE2 fe2, int i2) {
        this.N = fe2;
        this.O = i2;
    }

    public static EE2 valueOf(String str) {
        return (EE2) Enum.valueOf(EE2.class, str);
    }

    public static EE2[] values() {
        return (EE2[]) S.clone();
    }
}
