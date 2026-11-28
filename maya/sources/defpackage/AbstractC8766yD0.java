package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: yD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8766yD0 {
    public static volatile int b;
    public static final AtomicInteger a = new AtomicInteger(1);
    public static final AtomicLong c = new AtomicLong(0);
    public static final AtomicLong d = new AtomicLong(0);
    public static final AtomicInteger e = new AtomicInteger(0);
    public static final AtomicInteger f = new AtomicInteger(0);
    public static final AtomicLong g = new AtomicLong(0);
    public static final AtomicLong h = new AtomicLong(0);
    public static final AtomicLong i = new AtomicLong(0);

    public static void a(long j) {
        if (j > 0) {
            g.addAndGet(j);
        }
    }

    public static void b() {
        c("t4", "first-response-byte gen=" + e.incrementAndGet());
    }

    public static void c(String str, String str2) {
        long j = c.get();
        if (j == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        d.set(elapsedRealtime);
        String concat = str2.length() == 0 ? "" : " ".concat(str2);
        File file = W5.a;
        W5.c("LAT cmd=" + b + " +" + (elapsedRealtime - j) + " " + str + concat);
    }

    public static void d(String str) {
        int i2;
        AtomicLong atomicLong = c;
        long j = atomicLong.get();
        if (j != 0 && ((i2 = e.get()) != 0 || f.get() != 0)) {
            long f2 = BU2.f(d.get() - j, 0L);
            File file = W5.a;
            int i3 = b;
            int i4 = f.get();
            long j2 = g.get();
            long j3 = i.get();
            StringBuilder sb = new StringBuilder("LAT cmd=");
            sb.append(i3);
            sb.append(" SUMMARY active_ms=");
            sb.append(f2);
            sb.append(" gens=");
            sb.append(i2);
            sb.append(" find_tool=");
            sb.append(i4);
            YK1.f(sb, " echo_mute_ms=", j2, " uplink_dropped_ms=");
            sb.append(j3);
            W5.c(sb.toString());
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long andSet = h.getAndSet(0L);
        long f3 = andSet == 0 ? -1L : BU2.f(elapsedRealtime - andSet, 0L);
        b = a.getAndIncrement();
        atomicLong.set(elapsedRealtime);
        d.set(elapsedRealtime);
        e.set(0);
        f.set(0);
        g.set(0L);
        i.set(0L);
        String e2 = (0 > f3 || f3 >= 60001) ? "" : AT0.e(f3, " lag_ms=");
        File file2 = W5.a;
        W5.c("LAT cmd=" + b + " +0 t0 " + str + e2);
    }
}
