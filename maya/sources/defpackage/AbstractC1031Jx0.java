package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: Jx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1031Jx0 {
    public static final List a = TK.m("bottom_sheet_drag_handle_frame", "layout_comment_thread_edittext_multiline");
    public static final Set b = AbstractC7835uU1.h("next", "up", "upar", "uppar", "upper", "ooper", "agli", "agla", "agle", "aage");
    public static final Set c = AbstractC7835uU1.h("agli", "agla", "upar", "uppar", "अगली", "अगला", "ऊपर", "उपर", "आगे");
    public static final Set d = AbstractC7835uU1.h("previous", "prev", "back", "down", "niche", "neeche", "nichey", "neche", "pichhli", "pichli", "pichla", "pichhla", "peeche", "piche", "wapas");
    public static final Set e = AbstractC7835uU1.h("pichhl", "pichl", "peeche", "niche", "neeche", "पिछली", "पिछला", "पीछे", "नीचे", "निचे");

    static {
        AbstractC7835uU1.h("open", "next", "previous", "prev", "back", "like", "unlike", "auto_scroll_on", "auto_scroll", "auto", "auto_on", "autoscroll", "auto_scroll_off", "auto_off", "skip_ads_on", "skip_ads", "skip_ads_off");
    }

    public static String a(C3776eG1 c3776eG1) {
        String e2 = e(c3776eG1);
        if (e2 == null) {
            return null;
        }
        String str = c3776eG1.g;
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        return AbstractC3830eU.j(e2, "|", obj);
    }

    public static String b(C3776eG1 c3776eG1) {
        String obj;
        String obj2;
        String str = c3776eG1.f;
        if (str != null && (obj2 = AbstractC1564Pa2.s0(str).toString()) != null) {
            if (obj2.length() <= 0) {
                obj2 = null;
            }
            if (obj2 != null) {
                return obj2;
            }
        }
        String str2 = c3776eG1.e;
        if (str2 == null || (obj = AbstractC1564Pa2.s0(str2).toString()) == null || !AbstractC2396Xa2.u(obj, "Reel by ", true)) {
            return null;
        }
        String obj3 = AbstractC1564Pa2.s0(obj.substring(8)).toString();
        if (obj3.length() > 0) {
            return obj3;
        }
        return null;
    }

    public static boolean c(String str, String str2) {
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        String obj2 = str2 != null ? AbstractC1564Pa2.s0(str2).toString() : null;
        String str3 = obj2 != null ? obj2 : "";
        return obj.length() > 0 && str3.length() > 0 && !obj.equals(str3);
    }

    public static boolean d(C3776eG1 c3776eG1) {
        String str = c3776eG1.e;
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        String str2 = c3776eG1.f;
        String obj2 = str2 != null ? AbstractC1564Pa2.s0(str2).toString() : null;
        String str3 = obj2 != null ? obj2 : "";
        if (obj.length() == 0 || str3.length() == 0) {
            return false;
        }
        if (!AbstractC2396Xa2.u(obj, "Reel by ", true)) {
            return true;
        }
        String obj3 = AbstractC1564Pa2.s0(obj.substring(8)).toString();
        return obj3.length() == 0 || AbstractC2396Xa2.u(str3, obj3, true);
    }

    public static String e(C3776eG1 c3776eG1) {
        String str = c3776eG1.e;
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (obj.length() == 0) {
            return null;
        }
        String str2 = c3776eG1.f;
        String obj2 = str2 != null ? AbstractC1564Pa2.s0(str2).toString() : null;
        return AbstractC3830eU.j(obj, "|", obj2 != null ? obj2 : "");
    }

    public static boolean f(C3776eG1 c3776eG1) {
        String obj;
        String str = c3776eG1.l;
        return !(str == null || (obj = AbstractC1564Pa2.w0(str).toString()) == null || !AbstractC2396Xa2.u(obj, "Sponsored", true)) || c3776eG1.m;
    }

    public static boolean g(int i) {
        return i == 4 || i == 5;
    }

    public static int h(C3776eG1 c3776eG1) {
        if (c3776eG1.i == 1) {
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = c3776eG1.j;
            if (TX2.b(bool2, bool)) {
                return 1;
            }
            if (TX2.b(bool2, Boolean.FALSE) && AbstractC2396Xa2.o(c3776eG1.k, "Like")) {
                return 2;
            }
        }
        return 3;
    }

    public static String i(String str) {
        if (str == null) {
            str = "";
        }
        return AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(str.toLowerCase(Locale.ROOT)).replaceAll(" ")).toString();
    }

    public static int j(C3776eG1 c3776eG1) {
        if (!TX2.b(c3776eG1.a, "com.instagram.android")) {
            return 1;
        }
        if (!c3776eG1.b) {
            return 2;
        }
        if (c3776eG1.d) {
            return 3;
        }
        return c3776eG1.c ? 4 : 5;
    }

    public static int k(String str, List list) {
        String i = i(str);
        if (i.length() == 0 || list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (AbstractC1564Pa2.x(i((String) it.next()), i, false) && (i2 = i2 + 1) < 0) {
                TK.r();
                throw null;
            }
        }
        return i2;
    }

    public static final boolean l(ArrayList arrayList, String str, Set set, Set set2) {
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (set.contains((String) it.next())) {
                    break;
                }
            }
        }
        Set set3 = set2;
        if ((set3 instanceof Collection) && set3.isEmpty()) {
            return false;
        }
        Iterator it2 = set3.iterator();
        while (it2.hasNext()) {
            if (AbstractC1564Pa2.x(str, (String) it2.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(EnumC5732m41 enumC5732m41) {
        return (enumC5732m41 == EnumC5732m41.N || enumC5732m41 == EnumC5732m41.R) ? false : true;
    }
}
