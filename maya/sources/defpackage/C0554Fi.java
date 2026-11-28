package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: Fi, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0554Fi extends C3655dm2 {
    public static final ReentrantLock h;
    public static final Condition i;
    public static final long j;
    public static final long k;
    public static C0554Fi l;
    public boolean e;
    public C0554Fi f;
    public long g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        h = reentrantLock;
        i = reentrantLock.newCondition();
        long millis = TimeUnit.SECONDS.toMillis(60L);
        j = millis;
        k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [Fi, java.lang.Object] */
    public final void i() {
        C0554Fi c0554Fi;
        long j2 = this.c;
        boolean z = this.a;
        if (j2 != 0 || z) {
            ReentrantLock reentrantLock = h;
            reentrantLock.lock();
            try {
                if (!(!this.e)) {
                    throw new IllegalStateException("Unbalanced enter/exit".toString());
                }
                this.e = true;
                if (l == null) {
                    l = new Object();
                    C0242Ci c0242Ci = new C0242Ci("Okio Watchdog");
                    c0242Ci.setDaemon(true);
                    c0242Ci.start();
                }
                long nanoTime = System.nanoTime();
                if (j2 != 0 && z) {
                    this.g = Math.min(j2, c() - nanoTime) + nanoTime;
                } else if (j2 != 0) {
                    this.g = j2 + nanoTime;
                } else {
                    if (!z) {
                        throw new AssertionError();
                    }
                    this.g = c();
                }
                long j3 = this.g - nanoTime;
                C0554Fi c0554Fi2 = l;
                while (true) {
                    c0554Fi = c0554Fi2.f;
                    if (c0554Fi == null || j3 < c0554Fi.g - nanoTime) {
                        break;
                    } else {
                        c0554Fi2 = c0554Fi;
                    }
                }
                this.f = c0554Fi;
                c0554Fi2.f = this;
                if (c0554Fi2 == l) {
                    i.signal();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean j() {
        ReentrantLock reentrantLock = h;
        reentrantLock.lock();
        try {
            if (!this.e) {
                return false;
            }
            this.e = false;
            C0554Fi c0554Fi = l;
            while (c0554Fi != null) {
                C0554Fi c0554Fi2 = c0554Fi.f;
                if (c0554Fi2 == this) {
                    c0554Fi.f = this.f;
                    this.f = null;
                    return false;
                }
                c0554Fi = c0554Fi2;
            }
            reentrantLock.unlock();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public IOException k(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void l() {
    }
}
