package defpackage;

/* loaded from: classes.dex */
public final class HO0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ PM0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HO0(PM0 pm0, int i) {
        super(1);
        this.O = i;
        this.P = pm0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        switch (this.O) {
            case 0:
                int intValue = ((Number) obj).intValue();
                int ordinal = this.P.ordinal();
                if (ordinal == 0) {
                    str = "laal";
                } else if (ordinal == 1) {
                    str = "hari";
                } else if (ordinal == 2) {
                    str = "peeli";
                } else {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    str = "neeli";
                }
                return AbstractC4244g8.k(str, intValue + 1, " goti ");
            case 1:
                int intValue2 = ((Number) obj).intValue();
                int ordinal2 = this.P.ordinal();
                if (ordinal2 == 0) {
                    str2 = "laal";
                } else if (ordinal2 == 1) {
                    str2 = "hari";
                } else if (ordinal2 == 2) {
                    str2 = "peeli";
                } else {
                    if (ordinal2 != 3) {
                        throw new RuntimeException();
                    }
                    str2 = "neeli";
                }
                return AbstractC4244g8.k(str2, intValue2 + 1, " goti ");
            case 2:
                int intValue3 = ((Number) obj).intValue();
                int ordinal3 = this.P.ordinal();
                if (ordinal3 == 0) {
                    str3 = "laal";
                } else if (ordinal3 == 1) {
                    str3 = "hari";
                } else if (ordinal3 == 2) {
                    str3 = "peeli";
                } else {
                    if (ordinal3 != 3) {
                        throw new RuntimeException();
                    }
                    str3 = "neeli";
                }
                return AbstractC4244g8.k(str3, intValue3 + 1, " goti ");
            case 3:
                int intValue4 = ((Number) obj).intValue();
                int ordinal4 = this.P.ordinal();
                if (ordinal4 == 0) {
                    str4 = "laal";
                } else if (ordinal4 == 1) {
                    str4 = "hari";
                } else if (ordinal4 == 2) {
                    str4 = "peeli";
                } else {
                    if (ordinal4 != 3) {
                        throw new RuntimeException();
                    }
                    str4 = "neeli";
                }
                return AbstractC4244g8.k(str4, intValue4 + 1, " goti ");
            default:
                int intValue5 = ((Number) obj).intValue();
                int ordinal5 = this.P.ordinal();
                if (ordinal5 == 0) {
                    str5 = "laal";
                } else if (ordinal5 == 1) {
                    str5 = "hari";
                } else if (ordinal5 == 2) {
                    str5 = "peeli";
                } else {
                    if (ordinal5 != 3) {
                        throw new RuntimeException();
                    }
                    str5 = "neeli";
                }
                return AbstractC4244g8.k(str5, intValue5 + 1, " goti ");
        }
    }
}
