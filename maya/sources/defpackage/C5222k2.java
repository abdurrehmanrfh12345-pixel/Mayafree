package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: k2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5222k2 {
    public static volatile boolean a;
    public static volatile long b;
    public static final List c = TK.m("reel", "shoot", "camera", "video", "record", "scene", "shooting");
    public static final List d = TK.m("pack up", "packup", "acting khatam", "acting band", "shoot khatam", "shooting khatam", "shoot ho gaya", "shooting ho gayi", "acting ho gayi", "normal ho jao", "acting mode band");
    public static final List e = TK.m("meri acting", "mera acting", "acting kaisi", "acting kaisa", "kaisi lagi meri", "kaisa laga meri", "kaisa laga mera", "kaisa tha mera", "kaisi thi meri", "ye take kaisa");

    public static boolean a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (a && currentTimeMillis - b > 900000) {
            a = false;
        }
        return a;
    }

    public static boolean b(String str) {
        String obj = AbstractC1564Pa2.s0(str.toLowerCase(Locale.ROOT)).toString();
        List list = d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC1564Pa2.x(obj, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        List d0 = AbstractC1564Pa2.d0(obj, new char[]{' ', ',', '.', '!', '?'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : d0) {
            if (((String) obj2).length() > 0) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.size() <= 4 && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (TX2.b((String) it2.next(), "cut")) {
                    return true;
                }
            }
        }
        return false;
    }
}
