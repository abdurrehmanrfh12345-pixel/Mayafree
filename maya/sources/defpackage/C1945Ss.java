package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* renamed from: Ss, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1945Ss implements InterfaceC5434kt, InterfaceC5183jt, Cloneable, ByteChannel {
    public FR1 N;
    public long O;

    @Override // defpackage.InterfaceC5434kt
    public final String C() {
        return a0(Long.MAX_VALUE);
    }

    public final C1737Qs D(C1737Qs c1737Qs) {
        byte[] bArr = AbstractC2956b.a;
        if (c1737Qs == AbstractC6890qi.a) {
            c1737Qs = new C1737Qs();
        }
        if (c1737Qs.N != null) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        c1737Qs.N = this;
        c1737Qs.O = true;
        return c1737Qs;
    }

    @Override // defpackage.InterfaceC5434kt
    public final byte[] F() {
        return G(this.O);
    }

    public final byte[] G(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount: ").toString());
        }
        if (this.O < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // defpackage.InterfaceC5434kt
    public final int H() {
        int readInt = readInt();
        return ((readInt & 255) << 24) | (((-16777216) & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    public final short I() {
        short readShort = readShort();
        return (short) (((readShort & 255) << 8) | ((65280 & readShort) >>> 8));
    }

    public final String J(long j, Charset charset) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount: ").toString());
        }
        if (this.O < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        FR1 fr1 = this.N;
        int i = fr1.b;
        if (i + j > fr1.c) {
            return new String(G(j), charset);
        }
        int i2 = (int) j;
        String str = new String(fr1.a, i, i2, charset);
        int i3 = fr1.b + i2;
        fr1.b = i3;
        this.O -= j;
        if (i3 == fr1.c) {
            this.N = fr1.a();
            IR1.a(fr1);
        }
        return str;
    }

    @Override // defpackage.InterfaceC5434kt
    public final boolean K() {
        return this.O == 0;
    }

    @Override // defpackage.InterfaceC5183jt
    public final /* bridge */ /* synthetic */ InterfaceC5183jt L(int i) {
        f0(i);
        return this;
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt O(byte[] bArr) {
        c0(bArr, 0, bArr.length);
        return this;
    }

    public final String P() {
        return J(this.O, GC.a);
    }

    public final C2677Zt R(int i) {
        if (i == 0) {
            return C2677Zt.Q;
        }
        AbstractC6890qi.b(this.O, 0L, i);
        FR1 fr1 = this.N;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = fr1.c;
            int i6 = fr1.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            fr1 = fr1.f;
        }
        byte[][] bArr = new byte[i4];
        int[] iArr = new int[i4 * 2];
        FR1 fr12 = this.N;
        int i7 = 0;
        while (i2 < i) {
            bArr[i7] = fr12.a;
            i2 += fr12.c - fr12.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = fr12.b;
            fr12.d = true;
            i7++;
            fr12 = fr12.f;
        }
        return new JR1(bArr, iArr);
    }

    @Override // defpackage.InterfaceC5434kt
    public final String S() {
        long m = m((byte) 10, 0L, Long.MAX_VALUE);
        if (m != -1) {
            return AbstractC2956b.a(this, m);
        }
        long j = this.O;
        if (j != 0) {
            return J(j, GC.a);
        }
        return null;
    }

    @Override // defpackage.InterfaceC5183jt
    public final long T(InterfaceC6994r72 interfaceC6994r72) {
        long j = 0;
        while (true) {
            long X = interfaceC6994r72.X(this, 8192L);
            if (X == -1) {
                return j;
            }
            j += X;
        }
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt U() {
        return this;
    }

    public final FR1 V(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        FR1 fr1 = this.N;
        if (fr1 == null) {
            FR1 b = IR1.b();
            this.N = b;
            b.g = b;
            b.f = b;
            return b;
        }
        FR1 fr12 = fr1.g;
        if (fr12.c + i <= 8192 && fr12.e) {
            return fr12;
        }
        FR1 b2 = IR1.b();
        fr12.b(b2);
        return b2;
    }

    public final void W(C2677Zt c2677Zt) {
        c2677Zt.q(this, c2677Zt.d());
    }

    @Override // defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
        }
        long j2 = this.O;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c1945Ss.j(this, j);
        return j;
    }

    @Override // defpackage.InterfaceC5434kt
    public final long Y() {
        long readLong = readLong();
        return ((readLong & 255) << 56) | (((-72057594037927936L) & readLong) >>> 56) | ((71776119061217280L & readLong) >>> 40) | ((280375465082880L & readLong) >>> 24) | ((1095216660480L & readLong) >>> 8) | ((4278190080L & readLong) << 8) | ((16711680 & readLong) << 24) | ((65280 & readLong) << 40);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [Ss, java.lang.Object] */
    @Override // defpackage.InterfaceC5434kt
    public final String a0(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "limit < 0: ").toString());
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long m = m((byte) 10, 0L, j2);
        if (m != -1) {
            return AbstractC2956b.a(this, m);
        }
        if (j2 < this.O && g(j2 - 1) == 13 && g(j2) == 10) {
            return AbstractC2956b.a(this, j2);
        }
        ?? obj = new Object();
        d(obj, 0L, Math.min(32, this.O));
        throw new EOFException("\\n not found: limit=" + Math.min(this.O, j) + " content=" + obj.o(obj.O).e() + (char) 8230);
    }

    public final void c() {
        r(this.O);
    }

    public final void c0(byte[] bArr, int i, int i2) {
        long j = i2;
        AbstractC6890qi.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            FR1 V = V(1);
            int min = Math.min(i3 - i, 8192 - V.c);
            int i4 = i + min;
            System.arraycopy(bArr, i, V.a, V.c, i4 - i);
            V.c += min;
            i = i4;
        }
        this.O += j;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Ss, java.lang.Object] */
    public final Object clone() {
        ?? obj = new Object();
        if (this.O != 0) {
            FR1 fr1 = this.N;
            FR1 c = fr1.c();
            obj.N = c;
            c.g = c;
            c.f = c;
            for (FR1 fr12 = fr1.f; fr12 != fr1; fr12 = fr12.f) {
                c.g.b(fr12.c());
            }
            obj.O = this.O;
        }
        return obj;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.InterfaceC4856iZ1
    public final void close() {
    }

    public final void d(C1945Ss c1945Ss, long j, long j2) {
        AbstractC6890qi.b(this.O, j, j2);
        if (j2 == 0) {
            return;
        }
        c1945Ss.O += j2;
        FR1 fr1 = this.N;
        while (true) {
            long j3 = fr1.c - fr1.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            fr1 = fr1.f;
        }
        while (j2 > 0) {
            FR1 c = fr1.c();
            int i = c.b + ((int) j);
            c.b = i;
            c.c = Math.min(i + ((int) j2), c.c);
            FR1 fr12 = c1945Ss.N;
            if (fr12 == null) {
                c.g = c;
                c.f = c;
                c1945Ss.N = c;
            } else {
                fr12.g.b(c);
            }
            j2 -= c.c - c.b;
            fr1 = fr1.f;
            j = 0;
        }
    }

    @Override // defpackage.InterfaceC5434kt
    public final int d0(C7161rn1 c7161rn1) {
        int b = AbstractC2956b.b(this, c7161rn1, false);
        if (b == -1) {
            return -1;
        }
        r(c7161rn1.N[b].d());
        return b;
    }

    @Override // defpackage.InterfaceC5434kt
    public final C1945Ss e() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1945Ss) {
                long j = this.O;
                C1945Ss c1945Ss = (C1945Ss) obj;
                if (j == c1945Ss.O) {
                    if (j != 0) {
                        FR1 fr1 = this.N;
                        FR1 fr12 = c1945Ss.N;
                        int i = fr1.b;
                        int i2 = fr12.b;
                        long j2 = 0;
                        while (j2 < this.O) {
                            long min = Math.min(fr1.c - i, fr12.c - i2);
                            long j3 = 0;
                            while (j3 < min) {
                                int i3 = i + 1;
                                byte b = fr1.a[i];
                                int i4 = i2 + 1;
                                if (b == fr12.a[i2]) {
                                    j3++;
                                    i2 = i4;
                                    i = i3;
                                }
                            }
                            if (i == fr1.c) {
                                FR1 fr13 = fr1.f;
                                i = fr13.b;
                                fr1 = fr13;
                            }
                            if (i2 == fr12.c) {
                                fr12 = fr12.f;
                                i2 = fr12.b;
                            }
                            j2 += min;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.InterfaceC6994r72
    public final C3655dm2 f() {
        return C3655dm2.d;
    }

    public final void f0(int i) {
        FR1 V = V(1);
        int i2 = V.c;
        V.c = i2 + 1;
        V.a[i2] = (byte) i;
        this.O++;
    }

    @Override // defpackage.InterfaceC5183jt, defpackage.InterfaceC4856iZ1, java.io.Flushable
    public final void flush() {
    }

    public final byte g(long j) {
        AbstractC6890qi.b(this.O, j, 1L);
        FR1 fr1 = this.N;
        fr1.getClass();
        long j2 = this.O;
        if (j2 - j < j) {
            while (j2 > j) {
                fr1 = fr1.g;
                j2 -= fr1.c - fr1.b;
            }
            return fr1.a[(int) ((fr1.b + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = fr1.c;
            int i2 = fr1.b;
            long j4 = (i - i2) + j3;
            if (j4 > j) {
                return fr1.a[(int) ((i2 + j) - j3)];
            }
            fr1 = fr1.f;
            j3 = j4;
        }
    }

    public final void g0(long j) {
        byte[] bArr;
        if (j == 0) {
            f0(48);
            return;
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                u0(0, "-9223372036854775808", 20);
                return;
            }
            z = true;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        FR1 V = V(i);
        int i2 = V.c + i;
        while (true) {
            bArr = V.a;
            if (j == 0) {
                break;
            }
            long j2 = 10;
            i2--;
            bArr[i2] = AbstractC2956b.a[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        V.c += i;
        this.O += i;
    }

    public final int hashCode() {
        FR1 fr1 = this.N;
        if (fr1 == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = fr1.c;
            for (int i3 = fr1.b; i3 < i2; i3++) {
                i = (i * 31) + fr1.a[i3];
            }
            fr1 = fr1.f;
        } while (fr1 != this.N);
        return i;
    }

    @Override // defpackage.InterfaceC5183jt
    public final /* bridge */ /* synthetic */ InterfaceC5183jt i(byte[] bArr, int i, int i2) {
        c0(bArr, i, i2);
        return this;
    }

    @Override // defpackage.InterfaceC5434kt
    public final void i0(long j) {
        if (this.O < j) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final void j(C1945Ss c1945Ss, long j) {
        FR1 b;
        if (c1945Ss == this) {
            throw new IllegalArgumentException("source == this".toString());
        }
        AbstractC6890qi.b(c1945Ss.O, 0L, j);
        while (j > 0) {
            FR1 fr1 = c1945Ss.N;
            int i = fr1.c - fr1.b;
            if (j < i) {
                FR1 fr12 = this.N;
                FR1 fr13 = fr12 != null ? fr12.g : null;
                if (fr13 != null && fr13.e) {
                    if ((fr13.c + j) - (fr13.d ? 0 : fr13.b) <= 8192) {
                        fr1.d(fr13, (int) j);
                        c1945Ss.O -= j;
                        this.O += j;
                        return;
                    }
                }
                int i2 = (int) j;
                if (i2 <= 0 || i2 > i) {
                    throw new IllegalArgumentException("byteCount out of range".toString());
                }
                if (i2 >= 1024) {
                    b = fr1.c();
                } else {
                    b = IR1.b();
                    int i3 = fr1.b;
                    AbstractC6140ni.k(fr1.a, b.a, 0, i3, i3 + i2, 2);
                }
                b.c = b.b + i2;
                fr1.b += i2;
                fr1.g.b(b);
                c1945Ss.N = b;
            }
            FR1 fr14 = c1945Ss.N;
            long j2 = fr14.c - fr14.b;
            c1945Ss.N = fr14.a();
            FR1 fr15 = this.N;
            if (fr15 == null) {
                this.N = fr14;
                fr14.g = fr14;
                fr14.f = fr14;
            } else {
                fr15.g.b(fr14);
                FR1 fr16 = fr14.g;
                if (fr16 == fr14) {
                    throw new IllegalStateException("cannot compact".toString());
                }
                if (fr16.e) {
                    int i4 = fr14.c - fr14.b;
                    if (i4 <= (8192 - fr16.c) + (fr16.d ? 0 : fr16.b)) {
                        fr14.d(fr16, i4);
                        fr14.a();
                        IR1.a(fr14);
                    }
                }
            }
            c1945Ss.O -= j2;
            this.O += j2;
            j -= j2;
        }
    }

    @Override // defpackage.InterfaceC5183jt
    public final /* bridge */ /* synthetic */ InterfaceC5183jt j0(String str) {
        v0(str);
        return this;
    }

    @Override // defpackage.InterfaceC5183jt
    public final /* bridge */ /* synthetic */ InterfaceC5183jt k0(long j) {
        g0(j);
        return this;
    }

    @Override // defpackage.InterfaceC5183jt
    public final /* bridge */ /* synthetic */ InterfaceC5183jt l(C2677Zt c2677Zt) {
        W(c2677Zt);
        return this;
    }

    public final long m(byte b, long j, long j2) {
        FR1 fr1;
        long j3 = 0;
        if (0 > j || j > j2) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.O);
            YK1.f(sb, " fromIndex=", j, " toIndex=");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j4 = this.O;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (fr1 = this.N) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                fr1 = fr1.g;
                j4 -= fr1.c - fr1.b;
            }
            while (j4 < j2) {
                int min = (int) Math.min(fr1.c, (fr1.b + j2) - j4);
                for (int i = (int) ((fr1.b + j) - j4); i < min; i++) {
                    if (fr1.a[i] == b) {
                        return (i - fr1.b) + j4;
                    }
                }
                j4 += fr1.c - fr1.b;
                fr1 = fr1.f;
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = (fr1.c - fr1.b) + j3;
            if (j5 > j) {
                break;
            }
            fr1 = fr1.f;
            j3 = j5;
        }
        while (j3 < j2) {
            int min2 = (int) Math.min(fr1.c, (fr1.b + j2) - j3);
            for (int i2 = (int) ((fr1.b + j) - j3); i2 < min2; i2++) {
                if (fr1.a[i2] == b) {
                    return (i2 - fr1.b) + j3;
                }
            }
            j3 += fr1.c - fr1.b;
            fr1 = fr1.f;
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.InterfaceC5434kt
    public final void m0(C1945Ss c1945Ss, long j) {
        long j2 = this.O;
        if (j2 >= j) {
            c1945Ss.j(this, j);
        } else {
            c1945Ss.j(this, j2);
            throw new EOFException();
        }
    }

    @Override // defpackage.InterfaceC5183jt
    public final /* bridge */ /* synthetic */ InterfaceC5183jt n(long j) {
        r0(j);
        return this;
    }

    @Override // defpackage.InterfaceC5434kt
    public final C2677Zt o(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount: ").toString());
        }
        if (this.O < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new C2677Zt(G(j));
        }
        C2677Zt R = R((int) j);
        r(j);
        return R;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1 A[EDGE_INSN: B:40:0x00a1->B:37:0x00a1 BREAK  A[LOOP:0: B:4:0x0012->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Type inference failed for: r1v9, types: [Ss, java.lang.Object] */
    @Override // defpackage.InterfaceC5434kt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long o0() {
        int i;
        if (this.O == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            FR1 fr1 = this.N;
            int i3 = fr1.b;
            int i4 = fr1.c;
            while (i3 < i4) {
                byte b = fr1.a[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else if (b >= 65 && b <= 70) {
                    i = b - 55;
                } else {
                    if (i2 == 0) {
                        char[] cArr = AbstractC9107za.b;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    z = true;
                    if (i3 != i4) {
                        this.N = fr1.a();
                        IR1.a(fr1);
                    } else {
                        fr1.b = i3;
                    }
                    if (!z) {
                        break;
                    }
                }
                if ((j & (-1152921504606846976L)) != 0) {
                    ?? obj = new Object();
                    obj.r0(j);
                    obj.f0(b);
                    throw new NumberFormatException("Number too large: ".concat(obj.P()));
                }
                j = (j << 4) | i;
                i3++;
                i2++;
            }
            if (i3 != i4) {
            }
            if (!z) {
            }
        } while (this.N != null);
        this.O -= i2;
        return j;
    }

    @Override // defpackage.InterfaceC5434kt
    public final String p0(Charset charset) {
        return J(this.O, charset);
    }

    @Override // defpackage.InterfaceC5434kt
    public final InputStream q0() {
        return new C1841Rs(this, 0);
    }

    @Override // defpackage.InterfaceC5434kt
    public final void r(long j) {
        while (j > 0) {
            FR1 fr1 = this.N;
            if (fr1 == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j, fr1.c - fr1.b);
            long j2 = min;
            this.O -= j2;
            j -= j2;
            int i = fr1.b + min;
            fr1.b = i;
            if (i == fr1.c) {
                this.N = fr1.a();
                IR1.a(fr1);
            }
        }
    }

    public final void r0(long j) {
        if (j == 0) {
            f0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        FR1 V = V(i);
        int i2 = V.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            V.a[i3] = AbstractC2956b.a[(int) (15 & j)];
            j >>>= 4;
        }
        V.c += i;
        this.O += i;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        FR1 fr1 = this.N;
        if (fr1 == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), fr1.c - fr1.b);
        byteBuffer.put(fr1.a, fr1.b, min);
        int i = fr1.b + min;
        fr1.b = i;
        this.O -= min;
        if (i == fr1.c) {
            this.N = fr1.a();
            IR1.a(fr1);
        }
        return min;
    }

    @Override // defpackage.InterfaceC5434kt
    public final byte readByte() {
        long j = this.O;
        if (j == 0) {
            throw new EOFException();
        }
        FR1 fr1 = this.N;
        int i = fr1.b;
        int i2 = fr1.c;
        int i3 = i + 1;
        byte b = fr1.a[i];
        this.O = j - 1;
        if (i3 == i2) {
            this.N = fr1.a();
            IR1.a(fr1);
        } else {
            fr1.b = i3;
        }
        return b;
    }

    @Override // defpackage.InterfaceC5434kt
    public final void readFully(byte[] bArr) {
        int i = 0;
        while (i < bArr.length) {
            int z = z(bArr, i, bArr.length - i);
            if (z == -1) {
                throw new EOFException();
            }
            i += z;
        }
    }

    @Override // defpackage.InterfaceC5434kt
    public final int readInt() {
        long j = this.O;
        if (j < 4) {
            throw new EOFException();
        }
        FR1 fr1 = this.N;
        int i = fr1.b;
        int i2 = fr1.c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = fr1.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = i4 | (bArr[i3] & 255);
        this.O = j - 4;
        if (i5 == i2) {
            this.N = fr1.a();
            IR1.a(fr1);
        } else {
            fr1.b = i5;
        }
        return i6;
    }

    @Override // defpackage.InterfaceC5434kt
    public final long readLong() {
        long j = this.O;
        if (j < 8) {
            throw new EOFException();
        }
        FR1 fr1 = this.N;
        int i = fr1.b;
        int i2 = fr1.c;
        if (i2 - i < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = fr1.a;
        int i3 = i + 7;
        long j2 = ((bArr[i + 1] & 255) << 48) | ((bArr[i] & 255) << 56) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
        int i4 = i + 8;
        long j3 = j2 | (bArr[i3] & 255);
        this.O = j - 8;
        if (i4 == i2) {
            this.N = fr1.a();
            IR1.a(fr1);
        } else {
            fr1.b = i4;
        }
        return j3;
    }

    @Override // defpackage.InterfaceC5434kt
    public final short readShort() {
        long j = this.O;
        if (j < 2) {
            throw new EOFException();
        }
        FR1 fr1 = this.N;
        int i = fr1.b;
        int i2 = fr1.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        int i3 = i + 1;
        byte[] bArr = fr1.a;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.O = j - 2;
        if (i5 == i2) {
            this.N = fr1.a();
            IR1.a(fr1);
        } else {
            fr1.b = i5;
        }
        return (short) i6;
    }

    public final void s0(int i) {
        FR1 V = V(4);
        int i2 = V.c;
        byte[] bArr = V.a;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        V.c = i2 + 4;
        this.O += 4;
    }

    @Override // defpackage.InterfaceC5183jt
    public final InterfaceC5183jt t() {
        return this;
    }

    public final void t0(int i) {
        FR1 V = V(2);
        int i2 = V.c;
        byte[] bArr = V.a;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        V.c = i2 + 2;
        this.O += 2;
    }

    public final String toString() {
        long j = this.O;
        if (j <= 2147483647L) {
            return R((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.O).toString());
    }

    @Override // defpackage.InterfaceC5183jt
    public final /* bridge */ /* synthetic */ InterfaceC5183jt u(int i) {
        t0(i);
        return this;
    }

    public final void u0(int i, String str, int i2) {
        char charAt;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("beginIndex < 0: ", i).toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i2, i, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i2 > str.length()) {
            StringBuilder h = AbstractC1815Rl1.h("endIndex > string.length: ", i2, " > ");
            h.append(str.length());
            throw new IllegalArgumentException(h.toString().toString());
        }
        while (i < i2) {
            char charAt2 = str.charAt(i);
            if (charAt2 < 128) {
                FR1 V = V(1);
                int i3 = V.c - i;
                int min = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                byte[] bArr = V.a;
                bArr[i + i3] = (byte) charAt2;
                while (true) {
                    i = i4;
                    if (i >= min || (charAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) charAt;
                }
                int i5 = V.c;
                int i6 = (i3 + i) - i5;
                V.c = i5 + i6;
                this.O += i6;
            } else {
                if (charAt2 < 2048) {
                    FR1 V2 = V(2);
                    int i7 = V2.c;
                    byte[] bArr2 = V2.a;
                    bArr2[i7] = (byte) ((charAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((charAt2 & '?') | 128);
                    V2.c = i7 + 2;
                    this.O += 2;
                } else if (charAt2 < 55296 || charAt2 > 57343) {
                    FR1 V3 = V(3);
                    int i8 = V3.c;
                    byte[] bArr3 = V3.a;
                    bArr3[i8] = (byte) ((charAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((charAt2 & '?') | 128);
                    V3.c = i8 + 3;
                    this.O += 3;
                } else {
                    int i9 = i + 1;
                    char charAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (charAt2 > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                        f0(63);
                        i = i9;
                    } else {
                        int i10 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                        FR1 V4 = V(4);
                        int i11 = V4.c;
                        byte[] bArr4 = V4.a;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        V4.c = i11 + 4;
                        this.O += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    @Override // defpackage.InterfaceC5434kt
    public final boolean v(long j) {
        return this.O >= j;
    }

    public final void v0(String str) {
        u0(0, str, str.length());
    }

    public final long w(C2677Zt c2677Zt) {
        int i;
        int i2;
        FR1 fr1 = this.N;
        if (fr1 == null) {
            return -1L;
        }
        long j = this.O;
        long j2 = 0;
        if (j < 0) {
            while (j > 0) {
                fr1 = fr1.g;
                j -= fr1.c - fr1.b;
            }
            byte[] bArr = c2677Zt.N;
            if (bArr.length == 2) {
                byte b = bArr[0];
                byte b2 = bArr[1];
                while (j < this.O) {
                    i = (int) ((fr1.b + j2) - j);
                    int i3 = fr1.c;
                    while (i < i3) {
                        byte b3 = fr1.a[i];
                        if (b3 != b && b3 != b2) {
                            i++;
                        }
                        i2 = fr1.b;
                    }
                    j2 = (fr1.c - fr1.b) + j;
                    fr1 = fr1.f;
                    j = j2;
                }
                return -1L;
            }
            while (j < this.O) {
                i = (int) ((fr1.b + j2) - j);
                int i4 = fr1.c;
                while (i < i4) {
                    byte b4 = fr1.a[i];
                    for (byte b5 : bArr) {
                        if (b4 == b5) {
                            i2 = fr1.b;
                        }
                    }
                    i++;
                }
                j2 = (fr1.c - fr1.b) + j;
                fr1 = fr1.f;
                j = j2;
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = (fr1.c - fr1.b) + j;
            if (j3 > 0) {
                break;
            }
            fr1 = fr1.f;
            j = j3;
        }
        byte[] bArr2 = c2677Zt.N;
        if (bArr2.length == 2) {
            byte b6 = bArr2[0];
            byte b7 = bArr2[1];
            while (j < this.O) {
                i = (int) ((fr1.b + j2) - j);
                int i5 = fr1.c;
                while (i < i5) {
                    byte b8 = fr1.a[i];
                    if (b8 != b6 && b8 != b7) {
                        i++;
                    }
                    i2 = fr1.b;
                }
                j2 = (fr1.c - fr1.b) + j;
                fr1 = fr1.f;
                j = j2;
            }
            return -1L;
        }
        while (j < this.O) {
            i = (int) ((fr1.b + j2) - j);
            int i6 = fr1.c;
            while (i < i6) {
                byte b9 = fr1.a[i];
                for (byte b10 : bArr2) {
                    if (b9 == b10) {
                        i2 = fr1.b;
                    }
                }
                i++;
            }
            j2 = (fr1.c - fr1.b) + j;
            fr1 = fr1.f;
            j = j2;
        }
        return -1L;
        return (i - i2) + j;
    }

    public final void w0(int i) {
        String str;
        int i2 = 0;
        if (i < 128) {
            f0(i);
            return;
        }
        if (i < 2048) {
            FR1 V = V(2);
            int i3 = V.c;
            byte[] bArr = V.a;
            bArr[i3] = (byte) ((i >> 6) | 192);
            bArr[1 + i3] = (byte) ((i & 63) | 128);
            V.c = i3 + 2;
            this.O += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            f0(63);
            return;
        }
        if (i < 65536) {
            FR1 V2 = V(3);
            int i4 = V2.c;
            byte[] bArr2 = V2.a;
            bArr2[i4] = (byte) ((i >> 12) | 224);
            bArr2[1 + i4] = (byte) (((i >> 6) & 63) | 128);
            bArr2[2 + i4] = (byte) ((i & 63) | 128);
            V2.c = i4 + 3;
            this.O += 3;
            return;
        }
        if (i <= 1114111) {
            FR1 V3 = V(4);
            int i5 = V3.c;
            byte[] bArr3 = V3.a;
            bArr3[i5] = (byte) ((i >> 18) | 240);
            bArr3[1 + i5] = (byte) (((i >> 12) & 63) | 128);
            bArr3[2 + i5] = (byte) (((i >> 6) & 63) | 128);
            bArr3[3 + i5] = (byte) ((i & 63) | 128);
            V3.c = i5 + 4;
            this.O += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = AbstractC9107za.b;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            while (i2 < 8 && cArr2[i2] == '0') {
                i2++;
            }
            if (i2 < 0) {
                throw new IndexOutOfBoundsException(AbstractC5894mj.i("startIndex: ", i2, ", endIndex: 8, size: 8"));
            }
            if (i2 > 8) {
                throw new IllegalArgumentException(AbstractC5894mj.i("startIndex: ", i2, " > endIndex: 8"));
            }
            str = new String(cArr2, i2, 8 - i2);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            FR1 V = V(1);
            int min = Math.min(i, 8192 - V.c);
            byteBuffer.get(V.a, V.c, min);
            i -= min;
            V.c += min;
        }
        this.O += remaining;
        return remaining;
    }

    @Override // defpackage.InterfaceC5183jt
    public final /* bridge */ /* synthetic */ InterfaceC5183jt x(int i) {
        s0(i);
        return this;
    }

    public final boolean y(long j, C2677Zt c2677Zt) {
        byte[] bArr = c2677Zt.N;
        int length = bArr.length;
        if (j < 0 || length < 0 || this.O - j < length || bArr.length < length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (g(i + j) != c2677Zt.N[i]) {
                return false;
            }
        }
        return true;
    }

    public final int z(byte[] bArr, int i, int i2) {
        AbstractC6890qi.b(bArr.length, i, i2);
        FR1 fr1 = this.N;
        if (fr1 == null) {
            return -1;
        }
        int min = Math.min(i2, fr1.c - fr1.b);
        int i3 = fr1.b;
        System.arraycopy(fr1.a, i3, bArr, i, (i3 + min) - i3);
        int i4 = fr1.b + min;
        fr1.b = i4;
        this.O -= min;
        if (i4 == fr1.c) {
            this.N = fr1.a();
            IR1.a(fr1);
        }
        return min;
    }
}
