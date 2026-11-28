package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public final class PE1 implements InterfaceC5434kt {
    public final InterfaceC6994r72 N;
    public final C1945Ss O = new Object();
    public boolean P;

    /* JADX WARN: Type inference failed for: r1v1, types: [Ss, java.lang.Object] */
    public PE1(InterfaceC6994r72 interfaceC6994r72) {
        this.N = interfaceC6994r72;
    }

    @Override // defpackage.InterfaceC5434kt
    public final String C() {
        return a0(Long.MAX_VALUE);
    }

    @Override // defpackage.InterfaceC5434kt
    public final byte[] F() {
        InterfaceC6994r72 interfaceC6994r72 = this.N;
        C1945Ss c1945Ss = this.O;
        c1945Ss.T(interfaceC6994r72);
        return c1945Ss.G(c1945Ss.O);
    }

    @Override // defpackage.InterfaceC5434kt
    public final int H() {
        i0(4L);
        return this.O.H();
    }

    @Override // defpackage.InterfaceC5434kt
    public final boolean K() {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        C1945Ss c1945Ss = this.O;
        return c1945Ss.K() && this.N.X(c1945Ss, 8192L) == -1;
    }

    @Override // defpackage.InterfaceC5434kt
    public final String S() {
        long c = c((byte) 10, 0L, Long.MAX_VALUE);
        C1945Ss c1945Ss = this.O;
        if (c != -1) {
            return AbstractC2956b.a(c1945Ss, c);
        }
        long j = c1945Ss.O;
        if (j != 0) {
            return g(j);
        }
        return null;
    }

    @Override // defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
        }
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        C1945Ss c1945Ss2 = this.O;
        if (c1945Ss2.O == 0 && this.N.X(c1945Ss2, 8192L) == -1) {
            return -1L;
        }
        return c1945Ss2.X(c1945Ss, Math.min(j, c1945Ss2.O));
    }

    @Override // defpackage.InterfaceC5434kt
    public final long Y() {
        i0(8L);
        return this.O.Y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [Ss, java.lang.Object] */
    @Override // defpackage.InterfaceC5434kt
    public final String a0(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "limit < 0: ").toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long c = c((byte) 10, 0L, j2);
        C1945Ss c1945Ss = this.O;
        if (c != -1) {
            return AbstractC2956b.a(c1945Ss, c);
        }
        if (j2 < Long.MAX_VALUE && v(j2) && c1945Ss.g(j2 - 1) == 13 && v(1 + j2) && c1945Ss.g(j2) == 10) {
            return AbstractC2956b.a(c1945Ss, j2);
        }
        ?? obj = new Object();
        c1945Ss.d(obj, 0L, Math.min(32, c1945Ss.O));
        throw new EOFException("\\n not found: limit=" + Math.min(c1945Ss.O, j) + " content=" + obj.o(obj.O).e() + (char) 8230);
    }

    public final long c(byte b, long j, long j2) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        long j3 = 0;
        if (0 > j2) {
            throw new IllegalArgumentException(AT0.e(j2, "fromIndex=0 toIndex=").toString());
        }
        while (j3 < j2) {
            long m = this.O.m(b, j3, j2);
            if (m != -1) {
                return m;
            }
            C1945Ss c1945Ss = this.O;
            long j4 = c1945Ss.O;
            if (j4 >= j2 || this.N.X(c1945Ss, 8192L) == -1) {
                return -1L;
            }
            j3 = Math.max(j3, j4);
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.P) {
            return;
        }
        this.P = true;
        this.N.close();
        this.O.c();
    }

    public final short d() {
        i0(2L);
        return this.O.I();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
    
        return -1;
     */
    @Override // defpackage.InterfaceC5434kt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d0(C7161rn1 c7161rn1) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            C1945Ss c1945Ss = this.O;
            int b = AbstractC2956b.b(c1945Ss, c7161rn1, true);
            if (b != -2) {
                if (b != -1) {
                    c1945Ss.r(c7161rn1.N[b].d());
                    return b;
                }
            } else if (this.N.X(c1945Ss, 8192L) == -1) {
                break;
            }
        }
    }

    @Override // defpackage.InterfaceC5434kt
    public final C1945Ss e() {
        return this.O;
    }

    @Override // defpackage.InterfaceC6994r72
    public final C3655dm2 f() {
        return this.N.f();
    }

    public final String g(long j) {
        i0(j);
        C1945Ss c1945Ss = this.O;
        c1945Ss.getClass();
        return c1945Ss.J(j, GC.a);
    }

    @Override // defpackage.InterfaceC5434kt
    public final void i0(long j) {
        if (!v(j)) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.P;
    }

    @Override // defpackage.InterfaceC5434kt
    public final void m0(C1945Ss c1945Ss, long j) {
        C1945Ss c1945Ss2 = this.O;
        try {
            i0(j);
            c1945Ss2.m0(c1945Ss, j);
        } catch (EOFException e) {
            c1945Ss.T(c1945Ss2);
            throw e;
        }
    }

    @Override // defpackage.InterfaceC5434kt
    public final C2677Zt o(long j) {
        i0(j);
        return this.O.o(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        defpackage.AbstractC5857mZ2.a(16);
        defpackage.AbstractC5857mZ2.a(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(java.lang.Integer.toString(r2, 16)));
     */
    @Override // defpackage.InterfaceC5434kt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long o0() {
        C1945Ss c1945Ss;
        i0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean v = v(i2);
            c1945Ss = this.O;
            if (!v) {
                break;
            }
            byte g = c1945Ss.g(i);
            if ((g < 48 || g > 57) && ((g < 97 || g > 102) && (g < 65 || g > 70))) {
                break;
            }
            i = i2;
        }
        return c1945Ss.o0();
    }

    @Override // defpackage.InterfaceC5434kt
    public final String p0(Charset charset) {
        C1945Ss c1945Ss = this.O;
        c1945Ss.T(this.N);
        return c1945Ss.J(c1945Ss.O, charset);
    }

    @Override // defpackage.InterfaceC5434kt
    public final InputStream q0() {
        return new C1841Rs(this, 1);
    }

    @Override // defpackage.InterfaceC5434kt
    public final void r(long j) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j > 0) {
            C1945Ss c1945Ss = this.O;
            if (c1945Ss.O == 0 && this.N.X(c1945Ss, 8192L) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j, c1945Ss.O);
            c1945Ss.r(min);
            j -= min;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        C1945Ss c1945Ss = this.O;
        if (c1945Ss.O == 0 && this.N.X(c1945Ss, 8192L) == -1) {
            return -1;
        }
        return c1945Ss.read(byteBuffer);
    }

    @Override // defpackage.InterfaceC5434kt
    public final byte readByte() {
        i0(1L);
        return this.O.readByte();
    }

    @Override // defpackage.InterfaceC5434kt
    public final void readFully(byte[] bArr) {
        C1945Ss c1945Ss = this.O;
        try {
            i0(bArr.length);
            c1945Ss.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = c1945Ss.O;
                if (j <= 0) {
                    throw e;
                }
                int z = c1945Ss.z(bArr, i, (int) j);
                if (z == -1) {
                    throw new AssertionError();
                }
                i += z;
            }
        }
    }

    @Override // defpackage.InterfaceC5434kt
    public final int readInt() {
        i0(4L);
        return this.O.readInt();
    }

    @Override // defpackage.InterfaceC5434kt
    public final long readLong() {
        i0(8L);
        return this.O.readLong();
    }

    @Override // defpackage.InterfaceC5434kt
    public final short readShort() {
        i0(2L);
        return this.O.readShort();
    }

    public final String toString() {
        return "buffer(" + this.N + ')';
    }

    @Override // defpackage.InterfaceC5434kt
    public final boolean v(long j) {
        C1945Ss c1945Ss;
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
        }
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            c1945Ss = this.O;
            if (c1945Ss.O >= j) {
                return true;
            }
        } while (this.N.X(c1945Ss, 8192L) != -1);
        return false;
    }
}
