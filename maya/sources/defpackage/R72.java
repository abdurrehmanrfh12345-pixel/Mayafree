package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class R72 {
    public static volatile R72 s;
    public final InterfaceC0543Ff0 a;
    public final Context b;
    public int g;
    public int h;
    public int i;
    public long j;
    public int m;
    public boolean o;
    public boolean p;
    public boolean q;
    public final ExecutorService c = Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(13));
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final Object e = new Object();
    public final float[] f = new float[160000];
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final C3886ei l = new C3886ei();
    public final AtomicBoolean n = new AtomicBoolean(false);
    public volatile boolean r = true;

    public R72(Context context, C6343oW0 c6343oW0) {
        this.a = c6343oW0;
        this.b = context.getApplicationContext();
    }

    public final void a(float[] fArr, long j, boolean z, boolean z2) {
        int i;
        long j2;
        long j3;
        int i2;
        String str;
        if (this.n.getAndSet(false)) {
            this.l.clear();
            this.m = 0;
            this.o = false;
            this.p = false;
        }
        if (z2) {
            this.o = false;
            this.p = false;
        }
        C1727Qp1 c1727Qp1 = fArr.length == 0 ? new C1727Qp1(new float[0], C4749i82.g) : C2994b82.d.p(this.b).c(fArr);
        float[] fArr2 = (float[]) c1727Qp1.N;
        C4749i82 c4749i82 = (C4749i82) c1727Qp1.O;
        long currentTimeMillis = System.currentTimeMillis();
        if (!(fArr2.length == 0)) {
            long length = (fArr.length * 1000) / 16000;
            long j4 = (j > 0 ? j : currentTimeMillis) - length;
            float f = (float) length;
            long j5 = j4 + (c4749i82.e * f);
            long j6 = j4 + (c4749i82.f * f);
            i = 16000;
            this.l.h(new Q72(fArr2, currentTimeMillis, j5, j6));
            this.m += fArr2.length;
        } else {
            i = 16000;
        }
        while ((!this.l.isEmpty()) && (this.m > 96000 || currentTimeMillis - ((Q72) this.l.first()).b > 8000)) {
            this.m -= ((Q72) this.l.o()).a.length;
        }
        int i3 = z ? 9600 : i;
        int i4 = this.m;
        if (i4 < i3) {
            if (z && i4 >= 4000) {
                if (this.l.P == 1) {
                    boolean z3 = this.p;
                    boolean z4 = this.o;
                    if (z3 && z4 && c4749i82.b && c4749i82.c) {
                        try {
                            File file = W5.a;
                            W5.c("GUARD tail covered speech=" + String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i4 / 16000.0f)}, 1)) + "s");
                        } catch (Throwable unused) {
                        }
                        this.l.clear();
                        this.m = 0;
                    }
                }
                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                C2172Uw2.H = System.currentTimeMillis();
            }
            int i5 = this.m;
            if (i5 != 0) {
                String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i5 / 16000.0f)}, 1));
            }
            this.o = c4749i82.d;
            this.p = false;
            return;
        }
        this.o = c4749i82.d;
        this.p = true;
        float[] fArr3 = new float[i4];
        Iterator<E> it = this.l.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            Q72 q72 = (Q72) it.next();
            float[] fArr4 = q72.a;
            System.arraycopy(fArr4, 0, fArr3, i6, fArr4.length);
            i6 += q72.a.length;
        }
        Iterator it2 = this.l.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        long j7 = ((Q72) it2.next()).c;
        loop2: while (true) {
            j2 = j7;
            while (it2.hasNext()) {
                j7 = ((Q72) it2.next()).c;
                if (j2 > j7) {
                    break;
                }
            }
        }
        Iterator it3 = this.l.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        long j8 = ((Q72) it3.next()).d;
        loop4: while (true) {
            j3 = j8;
            while (it3.hasNext()) {
                j8 = ((Q72) it3.next()).d;
                if (j3 < j8) {
                    break;
                }
            }
        }
        this.l.clear();
        this.m = 0;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C2172Uw2 c2172Uw22 = C2172Uw2.a;
        C1860Rw2 v = C2172Uw2.v(fArr3);
        C1091Km0 c1091Km0 = C1091Km0.a;
        String str2 = v.b;
        int i7 = v.h;
        boolean z5 = i7 == 1 || i7 == 2;
        boolean z6 = i7 == 3;
        float f2 = v.c;
        float max = i7 == 5 ? 0.0f : Math.max(0.15f, C2172Uw2.u() * 0.5f);
        if (z5 && str2.equals("boss")) {
            i2 = 1;
        } else {
            if (!z5 || !str2.equals("blocked")) {
                if (z5) {
                    i2 = 2;
                } else if (!z6 && f2 >= max) {
                    i2 = 4;
                }
            }
            i2 = 3;
        }
        try {
            File file2 = W5.a;
            int i8 = v.h;
            String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(v.c)}, 1));
            String format2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i4 / 16000.0f)}, 1));
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            if (i2 == 1) {
                str = "OWNER";
            } else if (i2 == 2) {
                str = "KNOWN";
            } else if (i2 == 3) {
                str = "STRANGER";
            } else {
                if (i2 != 4) {
                    throw null;
                }
                str = "UNSURE";
            }
            W5.c("GUARD id conf=" + AbstractC2628Zg2.z(i8) + " score=" + format + " speech=" + format2 + "s ms=" + elapsedRealtime2 + " heard=" + str.toLowerCase(Locale.ROOT));
        } catch (Throwable unused2) {
        }
        C2172Uw2 c2172Uw23 = C2172Uw2.a;
        String str3 = v.a;
        String str4 = v.b;
        float f3 = v.c;
        int i9 = v.h;
        String str5 = v.f;
        C2172Uw2.w = v.i;
        if (AbstractC2396Xa2.p(str3)) {
            str3 = "Unknown";
        }
        C2172Uw2.s = str3;
        if (AbstractC2396Xa2.p(str4)) {
            str4 = "unknown";
        }
        C2172Uw2.t = str4;
        C2172Uw2.u = f3;
        C2172Uw2.P = i9;
        C2172Uw2.x = str5;
        C2172Uw2.v = System.currentTimeMillis();
        C1091Km0 c1091Km02 = C1091Km0.a;
        C0987Jm0 c0987Jm0 = new C0987Jm0(j2, j3, i2, v.c);
        synchronized (c1091Km02) {
            C1091Km0.b.h(c0987Jm0);
            while (true) {
                C3886ei c3886ei = C1091Km0.b;
                if (c3886ei.P > 24) {
                    c3886ei.o();
                }
            }
        }
        this.a.l(v);
        int i10 = AbstractC4852iY1.a;
    }

    public final Future b() {
        if (!this.d.get()) {
            return null;
        }
        C2172Uw2 c2172Uw2 = C2172Uw2.a;
        if (!C2172Uw2.z()) {
            return null;
        }
        if (!this.r && !C2172Uw2.o) {
            return null;
        }
        try {
            return this.c.submit(new WB1(this, 7));
        } catch (RejectedExecutionException unused) {
            return null;
        }
    }

    public final float[] c(int i) {
        float[] fArr = new float[i];
        int i2 = ((this.g - i) + 160000) % 160000;
        for (int i3 = 0; i3 < i; i3++) {
            fArr[i3] = this.f[(i2 + i3) % 160000];
        }
        return fArr;
    }

    public final void d() {
        this.d.set(false);
        synchronized (this.e) {
            this.i = 0;
            this.h = 0;
            this.g = 0;
            this.q = true;
        }
        this.n.set(true);
        if (s == this) {
            s = null;
        }
        this.c.shutdownNow();
    }

    public final void e() {
        this.d.set(true);
        s = this;
    }

    public final float[] f(int i) {
        if (this.i < i) {
            return null;
        }
        C2172Uw2 c2172Uw2 = C2172Uw2.a;
        if (!C2172Uw2.z() || (!this.r && !C2172Uw2.o)) {
            return null;
        }
        AtomicBoolean atomicBoolean = this.k;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return null;
        }
        int min = Math.min(this.i, Math.min(this.h, 160000));
        if (min <= 0) {
            atomicBoolean.set(false);
            return null;
        }
        this.i = 0;
        return c(min);
    }
}
