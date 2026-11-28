package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* renamed from: fJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4039fJ1 {
    public long a;
    public final HashMap b;

    public C4039fJ1(int i) {
        switch (i) {
            case 1:
                this.a = 600000L;
                this.b = new HashMap();
                return;
            case 2:
                this.a = Long.MIN_VALUE;
                this.b = new HashMap();
                return;
            default:
                this.a = 20000L;
                this.b = new HashMap();
                return;
        }
    }

    public static boolean c(C4039fJ1 c4039fJ1, String str) {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (c4039fJ1.b) {
            Long l = (Long) c4039fJ1.b.get(str);
            c4039fJ1.b.put(str, Long.valueOf(currentTimeMillis));
            Iterator it = c4039fJ1.b.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (currentTimeMillis - ((Number) ((Map.Entry) it.next()).getValue()).longValue() > c4039fJ1.a) {
                    it.remove();
                }
            }
            if (l != null && currentTimeMillis - l.longValue() < c4039fJ1.a) {
                if (currentTimeMillis >= l.longValue()) {
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        if (r7 >= r9.b) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1968Sx2 a(long j, long j2, String str) {
        C1968Sx2 c1968Sx2;
        synchronized (this.b) {
            YK.x(this.b.entrySet(), new C1537Ou(j2, this, 9));
            c1968Sx2 = (C1968Sx2) this.b.get(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT));
            if (c1968Sx2 != null && c1968Sx2.a == j) {
            }
            c1968Sx2 = null;
        }
        return c1968Sx2;
    }

    public void b(String str) {
        synchronized (this.b) {
            this.b.remove(str);
        }
    }
}
