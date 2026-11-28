package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class OE1 implements InterfaceC5183jt {
    public final InterfaceC4856iZ1 N;
    public final C1945Ss O = new Object();
    public boolean P;

    /* JADX WARN: Type inference failed for: r1v1, types: [Ss, java.lang.Object] */
    public OE1(InterfaceC4856iZ1 interfaceC4856iZ1) {
        this.N = interfaceC4856iZ1;
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt L(int i) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        this.O.f0(i);
        U();
        return this;
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt O(byte[] bArr) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        C1945Ss c1945Ss = this.O;
        c1945Ss.getClass();
        c1945Ss.c0(bArr, 0, bArr.length);
        U();
        return this;
    }

    @Override // defpackage.InterfaceC5183jt
    public final long T(InterfaceC6994r72 interfaceC6994r72) {
        long j = 0;
        while (true) {
            long X = ((C0450Ei) interfaceC6994r72).X(this.O, 8192L);
            if (X == -1) {
                return j;
            }
            j += X;
            U();
        }
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt U() {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        C1945Ss c1945Ss = this.O;
        long j = c1945Ss.O;
        if (j == 0) {
            j = 0;
        } else {
            FR1 fr1 = c1945Ss.N.g;
            if (fr1.c < 8192 && fr1.e) {
                j -= r6 - fr1.b;
            }
        }
        if (j > 0) {
            this.N.j(c1945Ss, j);
        }
        return this;
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InterfaceC4856iZ1 interfaceC4856iZ1 = this.N;
        if (this.P) {
            return;
        }
        try {
            C1945Ss c1945Ss = this.O;
            long j = c1945Ss.O;
            if (j > 0) {
                interfaceC4856iZ1.j(c1945Ss, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            interfaceC4856iZ1.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.P = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.InterfaceC5183jt
    public final C1945Ss e() {
        return this.O;
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final C3655dm2 f() {
        return this.N.f();
    }

    @Override // defpackage.InterfaceC5183jt, defpackage.InterfaceC4856iZ1, java.io.Flushable
    public final void flush() {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        C1945Ss c1945Ss = this.O;
        long j = c1945Ss.O;
        InterfaceC4856iZ1 interfaceC4856iZ1 = this.N;
        if (j > 0) {
            interfaceC4856iZ1.j(c1945Ss, j);
        }
        interfaceC4856iZ1.flush();
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt i(byte[] bArr, int i, int i2) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        this.O.c0(bArr, i, i2);
        U();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.P;
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final void j(C1945Ss c1945Ss, long j) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        this.O.j(c1945Ss, j);
        U();
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt j0(String str) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        this.O.v0(str);
        U();
        return this;
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt k0(long j) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        this.O.g0(j);
        U();
        return this;
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt l(C2677Zt c2677Zt) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        this.O.W(c2677Zt);
        U();
        return this;
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt n(long j) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        this.O.r0(j);
        U();
        return this;
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt t() {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        C1945Ss c1945Ss = this.O;
        long j = c1945Ss.O;
        if (j > 0) {
            this.N.j(c1945Ss, j);
        }
        return this;
    }

    public final String toString() {
        return "buffer(" + this.N + ')';
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt u(int i) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        this.O.t0(i);
        U();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        int write = this.O.write(byteBuffer);
        U();
        return write;
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt x(int i) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        this.O.s0(i);
        U();
        return this;
    }
}
