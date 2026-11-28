package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF3' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class XP2 {
    public static final XP2 O;
    public static final XP2 P;
    public static final /* synthetic */ XP2[] Q;
    public final EnumC2815aQ2 N;

    /* JADX INFO: Fake field, exist only in values array */
    XP2 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    XP2 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    XP2 EF3;

    static {
        XP2 xp2 = new XP2("DOUBLE", 0, EnumC2815aQ2.Q);
        XP2 xp22 = new XP2("FLOAT", 1, EnumC2815aQ2.P);
        EnumC2815aQ2 enumC2815aQ2 = EnumC2815aQ2.O;
        XP2 xp23 = new XP2("INT64", 2, enumC2815aQ2);
        XP2 xp24 = new XP2("UINT64", 3, enumC2815aQ2);
        EnumC2815aQ2 enumC2815aQ22 = EnumC2815aQ2.N;
        XP2 xp25 = new XP2("INT32", 4, enumC2815aQ22);
        XP2 xp26 = new XP2("FIXED64", 5, enumC2815aQ2);
        XP2 xp27 = new XP2("FIXED32", 6, enumC2815aQ22);
        XP2 xp28 = new XP2("BOOL", 7, EnumC2815aQ2.R);
        XP2 xp29 = new XP2("STRING", 8, EnumC2815aQ2.S);
        EnumC2815aQ2 enumC2815aQ23 = EnumC2815aQ2.V;
        XP2 xp210 = new XP2("GROUP", 9, enumC2815aQ23);
        O = xp210;
        XP2 xp211 = new XP2("MESSAGE", 10, enumC2815aQ23);
        XP2 xp212 = new XP2("BYTES", 11, EnumC2815aQ2.T);
        XP2 xp213 = new XP2("UINT32", 12, enumC2815aQ22);
        XP2 xp214 = new XP2("ENUM", 13, EnumC2815aQ2.U);
        P = xp214;
        Q = new XP2[]{xp2, xp22, xp23, xp24, xp25, xp26, xp27, xp28, xp29, xp210, xp211, xp212, xp213, xp214, new XP2("SFIXED32", 14, enumC2815aQ22), new XP2("SFIXED64", 15, enumC2815aQ2), new XP2("SINT32", 16, enumC2815aQ22), new XP2("SINT64", 17, enumC2815aQ2)};
    }

    public XP2(String str, int i, EnumC2815aQ2 enumC2815aQ2) {
        this.N = enumC2815aQ2;
    }

    public static XP2[] values() {
        return (XP2[]) Q.clone();
    }
}
