package defpackage;

import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Zs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2673Zs implements InterfaceC5143jj {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
    public final ExecutorC3081bU1 d;
    public final Object e;
    public C2569Ys f;
    public final InterfaceC5143jj g;
    public final int h;
    public final int i;
    public final int j;
    public final AtomicBoolean k;
    public int l;

    public C2673Zs(C5644lj c5644lj, C1289Mk c1289Mk) {
        U50 u50;
        if (U50.P != null) {
            u50 = U50.P;
        } else {
            synchronized (U50.class) {
                try {
                    if (U50.P == null) {
                        U50.P = new U50();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            u50 = U50.P;
        }
        this.d = new ExecutorC3081bU1(u50);
        this.e = new Object();
        this.f = null;
        this.k = new AtomicBoolean(false);
        this.g = c5644lj;
        int a = c1289Mk.a();
        this.h = a;
        int i = c1289Mk.b;
        this.i = i;
        AbstractC9082zT2.d("mBytesPerFrame must be greater than 0.", ((long) a) > 0);
        AbstractC9082zT2.d("mSampleRate must be greater than 0.", ((long) i) > 0);
        this.j = 500;
        this.l = a * 1024;
    }

    public final void a() {
        AbstractC9082zT2.h("AudioStream has been released.", !this.b.get());
    }

    public final void b() {
        if (this.k.get()) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.l);
            C2569Ys c2569Ys = new C2569Ys(allocateDirect, this.g.read(allocateDirect), this.h, this.i);
            int i = this.j;
            synchronized (this.e) {
                try {
                    this.c.offer(c2569Ys);
                    while (this.c.size() > i) {
                        this.c.poll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.k.get()) {
                this.d.execute(new RunnableC2465Xs(this, 2));
            }
        }
    }

    @Override // defpackage.InterfaceC5143jj
    public final void d() {
        a();
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        FutureTask futureTask = new FutureTask(new RunnableC2465Xs(this, 1), null);
        this.d.execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException e) {
            atomicBoolean.set(false);
            throw new Exception(e);
        }
    }

    @Override // defpackage.InterfaceC5143jj
    public final void e() {
        if (this.b.getAndSet(true)) {
            return;
        }
        this.d.execute(new RunnableC2465Xs(this, 3));
    }

    @Override // defpackage.InterfaceC5143jj
    public final void f() {
        a();
        if (this.a.getAndSet(false)) {
            this.d.execute(new RunnableC2465Xs(this, 0));
        }
    }

    @Override // defpackage.InterfaceC5143jj
    public final void g(CP cp, ExecutorC3081bU1 executorC3081bU1) {
        AbstractC9082zT2.h("AudioStream can not be started when setCallback.", !this.a.get());
        a();
        this.d.execute(new RunnableC3221c3(this, cp, executorC3081bU1, 3));
    }

    @Override // defpackage.InterfaceC5143jj
    public final C1601Pk read(ByteBuffer byteBuffer) {
        boolean z;
        a();
        AbstractC9082zT2.h("AudioStream has not been started.", this.a.get());
        this.d.execute(new RunnableC3369ce(this, byteBuffer.remaining(), 1));
        C1601Pk c1601Pk = new C1601Pk(0, 0L);
        do {
            synchronized (this.e) {
                try {
                    C2569Ys c2569Ys = this.f;
                    this.f = null;
                    if (c2569Ys == null) {
                        c2569Ys = (C2569Ys) this.c.poll();
                    }
                    if (c2569Ys != null) {
                        c1601Pk = c2569Ys.a(byteBuffer);
                        if (c2569Ys.c.remaining() > 0) {
                            this.f = c2569Ys;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            z = c1601Pk.a <= 0 && this.a.get() && !this.b.get();
            if (z) {
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException unused) {
                }
            }
        } while (z);
        return c1601Pk;
    }
}
