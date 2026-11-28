package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: Qb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1672Qb2 {
    public static final List a = TK.m("send", "post", "submit", "search", "reply", "publish", "share comment", "bhejo", "bhejen", "bheje", "भेजें", "भेजे", "भेजो", "पोस्ट", "খুঁজুন", "পাঠান");
    public static final List b = TK.m("mic", "voice", "record", "audio", "emoji", "sticker", "gif", "attach", "camera", "gallery", "photo", "plus", "add", "more", "menu", "back", "close", "cancel", "clear", "profile", "repost");

    public static boolean a(String str, String str2) {
        return Pattern.compile("(^|[^a-z])" + Pattern.quote(str2) + "([^a-z]|$)").matcher(str).find();
    }

    public static boolean b(C1937Sq c1937Sq, C2177Uy c2177Uy) {
        C1937Sq c1937Sq2 = c2177Uy.e;
        return c1937Sq2.e() >= c1937Sq.b + (-48) && c1937Sq2.e() <= c1937Sq.d + 48;
    }

    public static boolean c(C2177Uy c2177Uy) {
        String f = f(c2177Uy);
        List list = b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (a(f, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(String str, String str2) {
        return (str2 == null || str2.equals(str) || !TX2.b(AbstractC1564Pa2.v0(str2, '\n', '\r', ' '), AbstractC1564Pa2.u0(str).toString())) ? false : true;
    }

    public static C2177Uy e(C1937Sq c1937Sq, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C2177Uy c2177Uy = (C2177Uy) next;
            if (c2177Uy.f && c2177Uy.h && !c2177Uy.g) {
                C1937Sq c1937Sq2 = c2177Uy.e;
                if (!TX2.b(c1937Sq2, c1937Sq) && b(c1937Sq, c2177Uy) && c1937Sq2.d() > c1937Sq.d() && c2177Uy.c().equals("(no label)") && !c(c2177Uy)) {
                    arrayList2.add(next);
                }
            }
        }
        return (C2177Uy) SK.i0(arrayList2);
    }

    public static String f(C2177Uy c2177Uy) {
        String str = c2177Uy.d;
        return SK.R(AbstractC6140ni.v(new String[]{c2177Uy.b, c2177Uy.c, str != null ? str.replace('_', ' ') : null}), " ", null, null, null, 62).toLowerCase(Locale.ROOT);
    }
}
