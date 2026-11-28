package defpackage;

import java.util.Locale;
import java.util.Set;

/* renamed from: Om2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1508Om2 {
    public static final Set a = AbstractC7835uU1.h("sos_alert", "cancel_sos");

    public static boolean a(EnumC2336Wl2 enumC2336Wl2, EnumC8263wC1 enumC8263wC1) {
        return enumC2336Wl2.a(c(enumC8263wC1));
    }

    public static EnumC2336Wl2 b(String str) {
        String str2;
        String obj;
        String lowerCase = (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
        EnumC2336Wl2 enumC2336Wl2 = EnumC2336Wl2.P;
        if (lowerCase == null || lowerCase.length() == 0) {
            return enumC2336Wl2;
        }
        switch (lowerCase.hashCode()) {
            case -979806313:
                str2 = "promax";
                break;
            case -309630766:
                str2 = "pro_max";
                break;
            case 3151468:
                return !lowerCase.equals("free") ? enumC2336Wl2 : EnumC2336Wl2.N;
            case 874513475:
                return !lowerCase.equals("licensed") ? enumC2336Wl2 : EnumC2336Wl2.O;
            default:
                return enumC2336Wl2;
        }
        lowerCase.equals(str2);
        return enumC2336Wl2;
    }

    public static EnumC2336Wl2 c(EnumC8263wC1 enumC8263wC1) {
        int ordinal = enumC8263wC1.ordinal();
        EnumC2336Wl2 enumC2336Wl2 = EnumC2336Wl2.O;
        EnumC2336Wl2 enumC2336Wl22 = EnumC2336Wl2.P;
        switch (ordinal) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 7:
                return enumC2336Wl22;
            case 5:
            case 6:
            case 8:
                return enumC2336Wl2;
            default:
                throw new RuntimeException();
        }
    }
}
