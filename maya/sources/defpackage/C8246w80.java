package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Set;

/* renamed from: w80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8246w80 {
    public static final C8246w80 a = new Object();
    public static final HashMap b = new HashMap();
    public static final M92 c;
    public static final ME1 d;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, w80] */
    static {
        M92 b2 = AbstractC8066vP2.b(0);
        c = b2;
        d = new ME1(b2);
    }

    public static void e(long j, String str) {
        HashMap hashMap = b;
        Long l = (Long) hashMap.get(str);
        if (l == null) {
            l = 0L;
        }
        long longValue = l.longValue();
        if (j == 0) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, Long.valueOf(j));
        }
        if (longValue != j) {
            M92 m92 = c;
            m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
        }
    }

    public final synchronized void a(String str) {
        Long l = (Long) b.get(str);
        if (l == null) {
            return;
        }
        long longValue = l.longValue();
        Set set = AbstractC7746u80.a;
        e((longValue > SystemClock.elapsedRealtime() ? 1 : (longValue == SystemClock.elapsedRealtime() ? 0 : -1)) > 0 ? Long.MAX_VALUE : 0L, str);
    }

    public final synchronized boolean b(String str) {
        Long l;
        try {
            Set set = AbstractC7746u80.a;
            l = (Long) b.get(str);
            if (l == null) {
                l = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
        return l.longValue() > SystemClock.elapsedRealtime();
    }

    public final synchronized void c(String str, EnumC7496t80 enumC7496t80) {
        Long l = (Long) b.get(str);
        if (l == null) {
            return;
        }
        long longValue = l.longValue();
        Set set = AbstractC7746u80.a;
        e(AbstractC7746u80.b(longValue, SystemClock.elapsedRealtime(), enumC7496t80), str);
    }

    public final synchronized void d() {
        HashMap hashMap = b;
        if (hashMap.isEmpty()) {
            return;
        }
        hashMap.clear();
        M92 m92 = c;
        m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
    }
}
