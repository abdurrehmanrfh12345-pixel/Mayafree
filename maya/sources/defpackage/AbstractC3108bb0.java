package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: bb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3108bb0 {
    public static final Set a = AbstractC7835uU1.h("q", "query", "search", "s", "keyword", "keywords", "k", "term", "searchterm", "search_query");
    public static final List b = TK.m("coupon", "promo", "voucher", "discount", "pincode", "pin code", "zip", "zipcode", "postal", "postcode", "pin");
    public static final Set c = AbstractC7835uU1.h("text", "search", "email", "tel", "number", "url", "password", "textarea", "");

    /* JADX WARN: Code restructure failed: missing block: B:84:0x01b6, code lost:
    
        if (r1 != false) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2857ab0 a(C3507dB2 c3507dB2, BB2 bb2) {
        Object obj;
        C3757eB2 c3757eB2;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        if (b(c3507dB2)) {
            return new C2857ab0("google sign-in", 3, false);
        }
        if (c3507dB2.c() != 4 && c3507dB2.c() != 5) {
            return new C2857ab0("not a button", 2, false);
        }
        String a2 = c3507dB2.a();
        boolean z5 = a2.length() <= 40;
        if (z5) {
            List list = C7124re0.a;
            if (C7124re0.a(a2)) {
                return new C2857ab0("label", 1, !BT2.e(BT2.d(a2), C7124re0.l) ? true : !BT2.a(BT2.d(bb2.e), C7124re0.m));
            }
        }
        if (c3507dB2.c() == 5) {
            return new C2857ab0("link", 2, false);
        }
        List list2 = C7124re0.a;
        boolean z6 = !AbstractC2396Xa2.p(a2) && BT2.e(BT2.d(a2), C7124re0.k);
        if (z5) {
            if ((!AbstractC2396Xa2.p(a2) && AbstractC1564Pa2.s0(a2).toString().length() <= 40 && (AbstractC2396Xa2.p(a2) || !BT2.e(BT2.d(a2), C7124re0.k))) ? BT2.e(BT2.d(a2), C7124re0.j) : false) {
                return new C2857ab0("label", 1, true);
            }
        }
        if (!c3507dB2.u) {
            return new C2857ab0("button", 2, false);
        }
        if (z6) {
            return new C2857ab0("step", 2, false);
        }
        int i2 = c3507dB2.t;
        if (i2 < 0) {
            c3757eB2 = null;
        } else {
            Iterator it = bb2.g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((C3757eB2) obj).a == i2) {
                    break;
                }
            }
            c3757eB2 = (C3757eB2) obj;
        }
        Set set = c;
        if (c3757eB2 != null) {
            if (!TX2.b(c3757eB2.d, "search") && !BT2.c(BT2.d(c3757eB2.b), "search")) {
                List list3 = c3757eB2.e;
                boolean z7 = list3 instanceof Collection;
                if (!z7 || !list3.isEmpty()) {
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        if (TX2.b(((C1727Qp1) it2.next()).N, "search")) {
                            break;
                        }
                    }
                }
                if (z7 && list3.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it3 = list3.iterator();
                    i = 0;
                    while (it3.hasNext()) {
                        if (set.contains(((C1727Qp1) it3.next()).N) && (i = i + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                if (i <= 2) {
                    if (!z7 || !list3.isEmpty()) {
                        Iterator it4 = list3.iterator();
                        while (it4.hasNext()) {
                            if (TX2.b(((C1727Qp1) it4.next()).N, "password")) {
                                z3 = false;
                                break;
                            }
                        }
                    }
                    z3 = true;
                    if (z3) {
                        if (!z7 || !list3.isEmpty()) {
                            Iterator it5 = list3.iterator();
                            while (it5.hasNext()) {
                                if (a.contains(((C1727Qp1) it5.next()).O)) {
                                    z4 = true;
                                    break;
                                }
                            }
                        }
                        z4 = false;
                    }
                }
                z2 = false;
                if (z2) {
                    return new C2857ab0("search form", 2, false);
                }
            }
            z2 = true;
            if (z2) {
            }
        }
        if (c3757eB2 != null) {
            ArrayList arrayList = new ArrayList();
            List list4 = c3757eB2.e;
            for (Object obj2 : list4) {
                if (set.contains(((C1727Qp1) obj2).N)) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty() && arrayList.size() <= 2) {
                if (!list4.isEmpty()) {
                    Iterator it6 = list4.iterator();
                    while (it6.hasNext()) {
                        if (TX2.b(((C1727Qp1) it6.next()).N, "password")) {
                            break;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it7 = arrayList.iterator();
                    while (it7.hasNext()) {
                        if (BT2.a(BT2.d((String) ((C1727Qp1) it7.next()).O), b)) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            z = false;
            if (z) {
                return new C2857ab0("coupon/pincode check", 2, false);
            }
        }
        return new C2857ab0("form submit", 1, true);
    }

    public static boolean b(C3507dB2 c3507dB2) {
        if (AbstractC1564Pa2.x(c3507dB2.v, "accounts.google.com/", false)) {
            return true;
        }
        StringBuilder i = AbstractC1815Rl1.i(c3507dB2.a(), " ");
        i.append(c3507dB2.e);
        String d = BT2.d(i.toString());
        if (BT2.c(d, "google")) {
            return BT2.a(d, TK.m("sign", "signin", "sign in", "login", "log in", "continue", "with", "account"));
        }
        return false;
    }
}
