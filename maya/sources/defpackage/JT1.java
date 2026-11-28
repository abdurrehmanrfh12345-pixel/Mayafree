package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class JT1 {
    public static final JT1 a = new Object();
    public static final LinkedHashMap b = new LinkedHashMap();

    public static boolean a(String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            d(currentTimeMillis);
            if (((IT1) linkedHashMap.get(c(str, str2))) == null) {
                return false;
            }
            AtomicLong atomicLong = AbstractC0389Ds2.a;
            return !AbstractC0389Ds2.a(r3.b);
        }
    }

    public static boolean b(String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            d(currentTimeMillis);
            String c = c(str, str2);
            IT1 it1 = (IT1) linkedHashMap.get(c);
            if (it1 == null) {
                return false;
            }
            AtomicLong atomicLong = AbstractC0389Ds2.a;
            if (!AbstractC0389Ds2.a(it1.b)) {
                return false;
            }
            linkedHashMap.remove(c);
            return true;
        }
    }

    public static String c(String str, String str2) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        Locale locale = Locale.ROOT;
        return AbstractC3830eU.j(AbstractC1815Rl1.l("\\s+", obj.toLowerCase(locale), " "), " ", AbstractC1815Rl1.l("\\s+", AbstractC1564Pa2.s0(str2).toString().toLowerCase(locale), " "));
    }

    public static void d(long j) {
        Iterator it = b.entrySet().iterator();
        while (it.hasNext()) {
            if (Boolean.valueOf(j - ((IT1) ((Map.Entry) it.next()).getValue()).a > 600000).booleanValue()) {
                it.remove();
            }
        }
    }

    public static void e(JT1 jt1, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        jt1.getClass();
        String c = c(str, str2);
        LinkedHashMap linkedHashMap = b;
        synchronized (linkedHashMap) {
            d(currentTimeMillis);
            linkedHashMap.put(c, new IT1(currentTimeMillis, AbstractC0389Ds2.a.get()));
            while (true) {
                LinkedHashMap linkedHashMap2 = b;
                if (linkedHashMap2.size() > 16) {
                    linkedHashMap2.remove(SK.J(linkedHashMap2.keySet()));
                }
            }
        }
    }
}
