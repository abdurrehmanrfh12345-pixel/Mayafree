package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: ha0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4608ha0 {
    public static final C4608ha0 a = new Object();
    public static final List b = TK.m("password", "passcode", "पासवर्ड");
    public static final List c = TK.m("code", "verification", "verify");
    public static final List d = TK.m("promo", "coupon", "referral", "refer", "invite", "country", "area", "dial", "discount", "voucher", "gift", "product", "item", "hsn", "sac", "std", "isd", "branch", "employee", "student", "roll", "order", "tracking", "booking", "pnr", "reference", "pin code", "pincode", "postal", "zip", "zipcode", "postcode", "ifsc", "captcha");
    public static final C6534pH1 e = new C6534pH1("(?<![A-Za-z0-9])[A-Za-z]{3}[PCHFATBLJGpchfatbljg][A-Za-z][0-9]{4}[A-Za-z](?![A-Za-z0-9])");
    public static final C6534pH1 f = new C6534pH1("(?<![0-9])(?<![0-9][ -])[0-9](?:[ -]?[0-9]){12,18}(?![ -]?[0-9])");
    public static final C6534pH1 g = new C6534pH1("(?<![0-9])(?<![0-9][ -])[0-9](?:[ -]?[0-9]){11}(?![ -]?[0-9])");
    public static final C6534pH1 h = new C6534pH1("[2-9][0-9]{3}[ -][0-9]{4}[ -][0-9]{4}");
    public static final int[][] i = {new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, new int[]{1, 2, 3, 4, 0, 6, 7, 8, 9, 5}, new int[]{2, 3, 4, 0, 1, 7, 8, 9, 5, 6}, new int[]{3, 4, 0, 1, 2, 8, 9, 5, 6, 7}, new int[]{4, 0, 1, 2, 3, 9, 5, 6, 7, 8}, new int[]{5, 9, 8, 7, 6, 0, 4, 3, 2, 1}, new int[]{6, 5, 9, 8, 7, 1, 0, 4, 3, 2}, new int[]{7, 6, 5, 9, 8, 2, 1, 0, 4, 3}, new int[]{8, 7, 6, 5, 9, 3, 2, 1, 0, 4}, new int[]{9, 8, 7, 6, 5, 4, 3, 2, 1, 0}};
    public static final int[][] j = {new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, new int[]{1, 5, 7, 6, 2, 8, 3, 0, 9, 4}, new int[]{5, 8, 0, 3, 7, 9, 6, 1, 4, 2}, new int[]{8, 9, 1, 6, 0, 4, 3, 5, 2, 7}, new int[]{9, 4, 5, 3, 1, 2, 6, 8, 7, 0}, new int[]{4, 2, 8, 6, 5, 7, 3, 9, 0, 1}, new int[]{2, 7, 9, 3, 8, 0, 6, 4, 1, 5}, new int[]{7, 0, 4, 6, 9, 1, 3, 2, 5, 8}};

    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC4357ga0 b(C3507dB2 c3507dB2, List list) {
        boolean z;
        boolean z2;
        EnumC6875qe0 b2;
        if (c3507dB2.c() != 1 && c3507dB2.c() != 3) {
            return null;
        }
        List list2 = C7124re0.a;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C3507dB2 c3507dB22 = (C3507dB2) it.next();
                if (c3507dB22.a != c3507dB2.a && a.a(c3507dB22)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        String str = c3507dB2.c;
        boolean b3 = TX2.b(str, "email");
        if (c3507dB2.c() == 1 && c3507dB2.s == 1) {
            String str2 = c3507dB2.k;
            if (TX2.b(str2, "numeric") || TX2.b(str2, "decimal") || TX2.b(str, "number") || TX2.b(str, "tel")) {
                z2 = true;
                b2 = C7124re0.b(new C6625pe0(c3507dB2.g, c3507dB2.e, c3507dB2.i, c3507dB2.f, c3507dB2.j, c3507dB2.h, b3, z2, z));
                if (b2 == null) {
                    return EnumC4357ga0.valueOf(b2.name());
                }
                return null;
            }
        }
        z2 = false;
        b2 = C7124re0.b(new C6625pe0(c3507dB2.g, c3507dB2.e, c3507dB2.i, c3507dB2.f, c3507dB2.j, c3507dB2.h, b3, z2, z));
        if (b2 == null) {
        }
    }

    public static boolean c(C3507dB2 c3507dB2) {
        if (c3507dB2.c() != 1) {
            return false;
        }
        if (TX2.b(c3507dB2.c, "password")) {
            return true;
        }
        String str = c3507dB2.j;
        if (AbstractC1564Pa2.x(str, "current-password", false) || AbstractC1564Pa2.x(str, "new-password", false)) {
            return true;
        }
        return BT2.a(BT2.d(c3507dB2.d()), b);
    }

    public final boolean a(C3507dB2 c3507dB2) {
        EnumC4357ga0 b2 = b(c3507dB2, H30.N);
        return b2 == EnumC4357ga0.CARD || b2 == EnumC4357ga0.CVV;
    }
}
