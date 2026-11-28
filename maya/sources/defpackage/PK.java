package defpackage;

import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class PK extends SX2 {
    public static final Logger g = Logger.getLogger(PK.class.getName());
    public static final boolean h = AbstractC9178zr2.e;
    public CP b;
    public final byte[] c;
    public final int d;
    public int e;
    public final OutputStream f;

    public PK(OutputStream outputStream, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int max = Math.max(i, 20);
        this.c = new byte[max];
        this.d = max;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f = outputStream;
    }

    public static int A(int i, String str) {
        return B(str) + C(i);
    }

    public static int B(String str) {
        int length;
        try {
            length = AbstractC0701Gs2.b(str);
        } catch (C0597Fs2 unused) {
            length = str.getBytes(AbstractC1866Ry0.a).length;
        }
        return E(length) + length;
    }

    public static int C(int i) {
        return E(i << 3);
    }

    public static int D(int i, int i2) {
        return E(i2) + C(i);
    }

    public static int E(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int F(int i, long j) {
        return G(j) + C(i);
    }

    public static int G(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int k(int i) {
        return C(i) + 1;
    }

    public static int l(int i, C2573Yt c2573Yt) {
        return m(c2573Yt) + C(i);
    }

    public static int m(C2573Yt c2573Yt) {
        int size = c2573Yt.size();
        return E(size) + size;
    }

    public static int n(int i) {
        return C(i) + 8;
    }

    public static int o(int i, int i2) {
        return u(i2) + C(i);
    }

    public static int p(int i) {
        return C(i) + 4;
    }

    public static int q(int i) {
        return C(i) + 8;
    }

    public static int r(int i) {
        return C(i) + 4;
    }

    public static int s(int i, AbstractC4461h0 abstractC4461h0, KO1 ko1) {
        return abstractC4461h0.b(ko1) + (C(i) * 2);
    }

    public static int t(int i, int i2) {
        return u(i2) + C(i);
    }

    public static int u(int i) {
        if (i >= 0) {
            return E(i);
        }
        return 10;
    }

    public static int v(int i, long j) {
        return G(j) + C(i);
    }

    public static int w(int i) {
        return C(i) + 4;
    }

    public static int x(int i) {
        return C(i) + 8;
    }

    public static int y(int i, int i2) {
        return E((i2 >> 31) ^ (i2 << 1)) + C(i);
    }

    public static int z(int i, long j) {
        return G((j >> 63) ^ (j << 1)) + C(i);
    }

    public final void H() {
        this.f.write(this.c, 0, this.e);
        this.e = 0;
    }

    public final void I(int i) {
        if (this.d - this.e < i) {
            H();
        }
    }

    public final void J(String str, C0597Fs2 c0597Fs2) {
        g.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c0597Fs2);
        byte[] bytes = str.getBytes(AbstractC1866Ry0.a);
        try {
            c0(bytes.length);
            e(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new OK(e);
        }
    }

    public final void K(byte b) {
        if (this.e == this.d) {
            H();
        }
        int i = this.e;
        this.e = i + 1;
        this.c[i] = b;
    }

    public final void L(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        int i4 = this.d;
        int i5 = i4 - i3;
        byte[] bArr2 = this.c;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.e += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.e = i4;
        H();
        if (i7 > i4) {
            this.f.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.e = i7;
        }
    }

    public final void M(int i, boolean z) {
        I(11);
        h(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.e;
        this.e = i2 + 1;
        this.c[i2] = b;
    }

    public final void N(int i, byte[] bArr) {
        c0(i);
        L(bArr, 0, i);
    }

    public final void O(int i, C2573Yt c2573Yt) {
        a0(i, 2);
        P(c2573Yt);
    }

    public final void P(C2573Yt c2573Yt) {
        c0(c2573Yt.size());
        e(c2573Yt.O, c2573Yt.h(), c2573Yt.size());
    }

    public final void Q(int i, int i2) {
        I(14);
        h(i, 5);
        f(i2);
    }

    public final void R(int i) {
        I(4);
        f(i);
    }

    public final void S(int i, long j) {
        I(18);
        h(i, 1);
        g(j);
    }

    public final void T(long j) {
        I(8);
        g(j);
    }

    public final void U(int i, int i2) {
        I(20);
        h(i, 0);
        if (i2 >= 0) {
            i(i2);
        } else {
            j(i2);
        }
    }

    public final void V(int i) {
        if (i >= 0) {
            c0(i);
        } else {
            e0(i);
        }
    }

    public final void W(int i, AbstractC4461h0 abstractC4461h0, KO1 ko1) {
        a0(i, 2);
        c0(abstractC4461h0.b(ko1));
        ko1.a(abstractC4461h0, this.b);
    }

    public final void X(AbstractC4461h0 abstractC4461h0) {
        c0(((AbstractC1382Nh0) abstractC4461h0).b(null));
        abstractC4461h0.c(this);
    }

    public final void Y(int i, String str) {
        a0(i, 2);
        Z(str);
    }

    public final void Z(String str) {
        try {
            int length = str.length() * 3;
            int E = E(length);
            int i = E + length;
            int i2 = this.d;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int c = AbstractC0701Gs2.a.c(str, bArr, 0, length);
                c0(c);
                L(bArr, 0, c);
                return;
            }
            if (i > i2 - this.e) {
                H();
            }
            int E2 = E(str.length());
            int i3 = this.e;
            byte[] bArr2 = this.c;
            try {
                try {
                    if (E2 == E) {
                        int i4 = i3 + E2;
                        this.e = i4;
                        int c2 = AbstractC0701Gs2.a.c(str, bArr2, i4, i2 - i4);
                        this.e = i3;
                        i((c2 - i3) - E2);
                        this.e = c2;
                    } else {
                        int b = AbstractC0701Gs2.b(str);
                        i(b);
                        this.e = AbstractC0701Gs2.a.c(str, bArr2, this.e, b);
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new OK(e);
                }
            } catch (C0597Fs2 e2) {
                this.e = i3;
                throw e2;
            }
        } catch (C0597Fs2 e3) {
            J(str, e3);
        }
    }

    public final void a0(int i, int i2) {
        c0((i << 3) | i2);
    }

    public final void b0(int i, int i2) {
        I(20);
        h(i, 0);
        i(i2);
    }

    public final void c0(int i) {
        I(5);
        i(i);
    }

    public final void d0(int i, long j) {
        I(20);
        h(i, 0);
        j(j);
    }

    @Override // defpackage.SX2
    public final void e(byte[] bArr, int i, int i2) {
        L(bArr, i, i2);
    }

    public final void e0(long j) {
        I(10);
        j(j);
    }

    public final void f(int i) {
        int i2 = this.e;
        int i3 = i2 + 1;
        this.e = i3;
        byte[] bArr = this.c;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.e = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.e = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.e = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    public final void g(long j) {
        int i = this.e;
        int i2 = i + 1;
        this.e = i2;
        byte[] bArr = this.c;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.e = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.e = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.e = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.e = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.e = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.e = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.e = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void h(int i, int i2) {
        i((i << 3) | i2);
    }

    public final void i(int i) {
        boolean z = h;
        byte[] bArr = this.c;
        if (z) {
            while ((i & (-128)) != 0) {
                int i2 = this.e;
                this.e = i2 + 1;
                AbstractC9178zr2.n(bArr, i2, (byte) ((i & 127) | 128));
                i >>>= 7;
            }
            int i3 = this.e;
            this.e = i3 + 1;
            AbstractC9178zr2.n(bArr, i3, (byte) i);
            return;
        }
        while ((i & (-128)) != 0) {
            int i4 = this.e;
            this.e = i4 + 1;
            bArr[i4] = (byte) ((i & 127) | 128);
            i >>>= 7;
        }
        int i5 = this.e;
        this.e = i5 + 1;
        bArr[i5] = (byte) i;
    }

    public final void j(long j) {
        boolean z = h;
        byte[] bArr = this.c;
        if (z) {
            while ((j & (-128)) != 0) {
                int i = this.e;
                this.e = i + 1;
                AbstractC9178zr2.n(bArr, i, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i2 = this.e;
            this.e = i2 + 1;
            AbstractC9178zr2.n(bArr, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i3 = this.e;
            this.e = i3 + 1;
            bArr[i3] = (byte) ((((int) j) & 127) | 128);
            j >>>= 7;
        }
        int i4 = this.e;
        this.e = i4 + 1;
        bArr[i4] = (byte) j;
    }
}
