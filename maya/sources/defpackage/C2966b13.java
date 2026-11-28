package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* renamed from: b13, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2966b13 {
    public final Object a = new Object();
    public final C4862ib b = new C4862ib(10);
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    public final void a(Executor executor, InterfaceC0152Bl1 interfaceC0152Bl1) {
        this.b.y(new IP2(executor, interfaceC0152Bl1));
        l();
    }

    public final void b(Executor executor, InterfaceC0568Fl1 interfaceC0568Fl1) {
        this.b.y(new IP2(executor, interfaceC0568Fl1));
        l();
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    public final Object d() {
        Object obj;
        synchronized (this.a) {
            try {
                AbstractC8082vT2.m("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new RuntimeException(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final boolean e() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    public final boolean f() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } finally {
            }
        }
        return z;
    }

    public final void g(Exception exc) {
        AbstractC8082vT2.l(exc, "Exception must not be null");
        synchronized (this.a) {
            k();
            this.c = true;
            this.f = exc;
        }
        this.b.z(this);
    }

    public final void h(Object obj) {
        synchronized (this.a) {
            k();
            this.c = true;
            this.e = obj;
        }
        this.b.z(this);
    }

    public final void i() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.d = true;
                this.b.z(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.z(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        if (this.c) {
            int i = C3027bH.N;
            if (!e()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception c = c();
        }
    }

    public final void l() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.z(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
