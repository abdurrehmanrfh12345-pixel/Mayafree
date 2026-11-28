package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: wD0 */
/* loaded from: classes.dex */
public final class C8266wD0 {
    public static volatile String b;
    public static volatile long c;
    public static volatile String e;
    public static volatile long f;
    public static final C8266wD0 a = new Object();
    public static final C3886ei d = new C3886ei();

    public static ArrayList a(long j, long j2) {
        ArrayList arrayList;
        C3886ei c3886ei = d;
        synchronized (c3886ei) {
            try {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = c3886ei.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (j2 - ((Number) ((C1727Qp1) next).O).longValue() <= j) {
                        arrayList2.add(next);
                    }
                }
                arrayList = new ArrayList(UK.t(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList.add((String) ((C1727Qp1) it2.next()).N);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public static /* synthetic */ ArrayList b(int i, long j) {
        if ((i & 1) != 0) {
            j = 90000;
        }
        return a(j, System.currentTimeMillis());
    }

    public static String c(int i, long j) {
        if ((i & 1) != 0) {
            j = 12000;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String str = b;
        if (str == null) {
            return null;
        }
        if (currentTimeMillis - c > j) {
            str = null;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00bd, code lost:
    
        if (defpackage.AbstractC7710tz2.c.contains(r8.substring(r4, r1)) == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bf, code lost:
    
        defpackage.AbstractC7710tz2.b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(String str) {
        char charAt;
        char charAt2;
        long currentTimeMillis = System.currentTimeMillis();
        String str2 = b;
        int i = 0;
        if (str2 != null && (!AbstractC2396Xa2.p(str2)) && !AbstractC2396Xa2.u(str, str2, false) && !AbstractC2396Xa2.u(str2, str, false)) {
            C3886ei c3886ei = d;
            synchronized (c3886ei) {
                c3886ei.h(new C1727Qp1(str2, Long.valueOf(c)));
                while (true) {
                    C3886ei c3886ei2 = d;
                    if (c3886ei2.P <= 3) {
                        break;
                    } else {
                        c3886ei2.o();
                    }
                }
            }
        }
        b = str;
        c = currentTimeMillis;
        boolean z = AbstractC7710tz2.b;
        if (AbstractC7710tz2.a == 0 || AbstractC7710tz2.b || str.length() == 0) {
            return;
        }
        List list = AbstractC7710tz2.d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC1564Pa2.x(str, (String) it.next(), false)) {
                    break;
                }
            }
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        while (i < lowerCase.length()) {
            while (i < lowerCase.length() && ('a' > (charAt2 = lowerCase.charAt(i)) || charAt2 >= '{')) {
                i++;
            }
            int i2 = i;
            while (i2 < lowerCase.length() && 'a' <= (charAt = lowerCase.charAt(i2)) && charAt < '{') {
                i2++;
            }
            i = i2;
        }
    }

    public static String e(int i, long j) {
        if ((i & 1) != 0) {
            j = 12000;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String str = e;
        if (str == null) {
            return null;
        }
        if (currentTimeMillis - f > j) {
            str = null;
        }
        return str;
    }
}
