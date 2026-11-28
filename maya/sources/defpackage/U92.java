package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class U92 implements Runnable {
    public static final Object U = new Object();
    public final Executor N;
    public final InterfaceC3638di1 O;
    public final AtomicReference Q;
    public final AtomicBoolean P = new AtomicBoolean(true);
    public Object R = U;
    public int S = -1;
    public boolean T = false;

    public U92(AtomicReference atomicReference, Executor executor, InterfaceC3638di1 interfaceC3638di1) {
        this.Q = atomicReference;
        this.N = executor;
        this.O = interfaceC3638di1;
    }

    public final void a(int i) {
        synchronized (this) {
            try {
                if (!this.P.get()) {
                    return;
                }
                if (i <= this.S) {
                    return;
                }
                this.S = i;
                if (this.T) {
                    return;
                }
                this.T = true;
                try {
                    this.N.execute(this);
                } finally {
                    synchronized (this) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            try {
                if (!this.P.get()) {
                    this.T = false;
                    return;
                }
                Object obj = this.Q.get();
                int i = this.S;
                while (true) {
                    if (!Objects.equals(this.R, obj)) {
                        this.R = obj;
                        if (obj instanceof AbstractC0878Il) {
                            InterfaceC3638di1 interfaceC3638di1 = this.O;
                            ((AbstractC0878Il) obj).getClass();
                            interfaceC3638di1.a(null);
                        } else {
                            this.O.b(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i == this.S || !this.P.get()) {
                                break;
                            }
                            obj = this.Q.get();
                            i = this.S;
                        } finally {
                        }
                    }
                }
                this.T = false;
            } finally {
            }
        }
    }
}
