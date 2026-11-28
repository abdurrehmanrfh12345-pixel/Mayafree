package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: fU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4081fU {
    public static final C6527pF2 i;
    public C3079bU e;
    public long f;
    public long g;
    public final int a = 48;
    public final long b = 20000;
    public final long c = 1500;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    static {
        H30 h30 = H30.N;
        i = new C6527pF2(h30, h30, false, 4);
    }

    public final void a(C3079bU c3079bU) {
        int i2;
        if (c3079bU.e) {
            return;
        }
        c3079bU.e = true;
        long j = c3079bU.d;
        if (j <= 0 || (i2 = c3079bU.a) <= 0) {
            return;
        }
        this.f += j;
        this.g += i2;
    }

    public final synchronized boolean b() {
        boolean z;
        if (this.d.isEmpty()) {
            z = this.h.isEmpty();
        }
        return z;
    }

    public final synchronized void c(int i2, List list, long j, long j2, boolean z, C4230g41 c4230g41) {
        int i3;
        long j3;
        try {
            C3079bU c3079bU = this.e;
            if (c3079bU != null) {
                a(c3079bU);
            }
            int i4 = 0;
            if (i2 < 0) {
                j3 = j;
                i3 = 0;
            } else {
                i3 = i2;
                j3 = j;
            }
            C3079bU c3079bU2 = new C3079bU(i3, j3);
            this.e = c3079bU2;
            int i5 = 2;
            if (z) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    C2828aU c2828aU = (C2828aU) it.next();
                    int i6 = c2828aU.b;
                    if (i6 == 2) {
                        this.h.add(new ZT(c2828aU.a, i6, "tagged"));
                        it.remove();
                    }
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C3329cU c3329cU = (C3329cU) it2.next();
                if (!z || c3329cU.b != i5) {
                    ArrayList arrayList = this.d;
                    C8405wm c8405wm = c3329cU.a;
                    arrayList.add(new C2828aU(c8405wm, c3329cU.b, ((Number) c4230g41.l(c8405wm.a)).longValue(), j2, 0L, c3079bU2, BU2.l(c3329cU.c, i4, c3079bU2.a)));
                    i4 = 0;
                    i5 = 2;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        r9 = r8.e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized C6527pF2 d(long j, long j2) {
        C6527pF2 c6527pF2;
        long j3;
        if (this.d.isEmpty() && this.h.isEmpty()) {
            return i;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.h);
        this.h.clear();
        synchronized (this) {
            long j4 = this.g;
            long j5 = 0;
            long f = j4 > 0 ? BU2.f(this.f / j4, 1L) : 3428L;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                C2828aU c2828aU = (C2828aU) it.next();
                C3079bU c3079bU = c2828aU.f;
                if (c3079bU == null || !c3079bU.e || c3079bU.d > j5) {
                    if (c3079bU.e) {
                        long j6 = c3079bU.b;
                        int i2 = c3079bU.a;
                        j3 = j6 + (i2 > 0 ? (c3079bU.d * c2828aU.g) / i2 : 0L);
                    } else {
                        j3 = (c2828aU.g * f) + c3079bU.b;
                    }
                    long j7 = c2828aU.c;
                    long j8 = this.a;
                    long j9 = j7 * j8;
                    long j10 = f;
                    if (j > (this.c * j8) + j3) {
                        arrayList2.add(new ZT(c2828aU.a, c2828aU.b, "late"));
                        it.remove();
                    } else {
                        long j11 = j3 - j9;
                        if (j >= j11) {
                            arrayList.add(new C3580dU(c2828aU.a, c2828aU.b, j7, (j - j11) / j8));
                            it.remove();
                        } else if (j2 - c2828aU.d > this.b) {
                            arrayList2.add(new ZT(c2828aU.a, c2828aU.b, "stale"));
                            it.remove();
                        }
                    }
                    f = j10;
                    j5 = 0;
                } else {
                    arrayList2.add(new ZT(c2828aU.a, c2828aU.b, "silent"));
                    it.remove();
                }
            }
            c6527pF2 = new C6527pF2(arrayList, arrayList2, false, 4);
        }
        return c6527pF2;
    }
}
