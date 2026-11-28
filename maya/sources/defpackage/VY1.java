package defpackage;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class VY1 implements InterfaceC5143jj {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final int c;
    public final int d;
    public byte[] e;
    public long f;
    public CP g;
    public Executor h;

    public VY1(C1289Mk c1289Mk) {
        this.c = c1289Mk.a();
        this.d = c1289Mk.b;
    }

    public final void a() {
        AbstractC9082zT2.h("AudioStream has been released.", !this.b.get());
    }

    @Override // defpackage.InterfaceC5143jj
    public final void d() {
        a();
        if (this.a.getAndSet(true)) {
            return;
        }
        this.f = System.nanoTime();
        CP cp = this.g;
        Executor executor = this.h;
        if (cp == null || executor == null) {
            return;
        }
        executor.execute(new WB1(cp, 4));
    }

    @Override // defpackage.InterfaceC5143jj
    public final void e() {
        this.b.getAndSet(true);
    }

    @Override // defpackage.InterfaceC5143jj
    public final void f() {
        a();
        this.a.set(false);
    }

    @Override // defpackage.InterfaceC5143jj
    public final void g(CP cp, ExecutorC3081bU1 executorC3081bU1) {
        AbstractC9082zT2.h("AudioStream can not be started when setCallback.", !this.a.get());
        a();
        this.g = cp;
        this.h = executorC3081bU1;
    }

    @Override // defpackage.InterfaceC5143jj
    public final C1601Pk read(ByteBuffer byteBuffer) {
        a();
        AbstractC9082zT2.h("AudioStream has not been started.", this.a.get());
        long remaining = byteBuffer.remaining();
        int i = this.c;
        long c = AbstractC6087nU2.c(i, remaining);
        long j = i;
        AbstractC9082zT2.d("bytesPerFrame must be greater than 0.", j > 0);
        int i2 = (int) (j * c);
        if (i2 <= 0) {
            return new C1601Pk(0, this.f);
        }
        long a = this.f + AbstractC6087nU2.a(this.d, c);
        long nanoTime = a - System.nanoTime();
        if (nanoTime > 0) {
            try {
                Thread.sleep(TimeUnit.NANOSECONDS.toMillis(nanoTime));
            } catch (InterruptedException unused) {
            }
        }
        AbstractC9082zT2.h(null, i2 <= byteBuffer.remaining());
        byte[] bArr = this.e;
        if (bArr == null || bArr.length < i2) {
            this.e = new byte[i2];
        }
        int position = byteBuffer.position();
        byteBuffer.put(this.e, 0, i2).limit(position + i2).position(position);
        C1601Pk c1601Pk = new C1601Pk(i2, this.f);
        this.f = a;
        return c1601Pk;
    }
}
