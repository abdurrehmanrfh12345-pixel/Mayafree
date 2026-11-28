package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* renamed from: dm2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C3655dm2 {
    public static final C3404cm2 d = new Object();
    public boolean a;
    public long b;
    public long c;

    public C3655dm2 a() {
        this.a = false;
        return this;
    }

    public C3655dm2 b() {
        this.c = 0L;
        return this;
    }

    public long c() {
        if (this.a) {
            return this.b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public C3655dm2 d(long j) {
        this.a = true;
        this.b = j;
        return this;
    }

    public boolean e() {
        return this.a;
    }

    public void f() {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public C3655dm2 g(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "timeout < 0: ").toString());
        }
        this.c = timeUnit.toNanos(j);
        return this;
    }

    public long h() {
        return this.c;
    }
}
