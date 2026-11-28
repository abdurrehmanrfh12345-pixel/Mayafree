package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class PL2 extends ZU2 {
    public static final Logger f = Logger.getLogger(PL2.class.getName());
    public static final boolean g = FP2.e;
    public C1121Kt2 b;
    public final byte[] c;
    public final int d;
    public int e;

    public PL2(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i)));
        }
        this.c = bArr;
        this.e = 0;
        this.d = i;
    }

    public static int C(int i, AbstractC4299gL2 abstractC4299gL2, FO2 fo2) {
        int l = l(i << 3);
        return abstractC4299gL2.b(fo2) + l + l;
    }

    public static int D(AbstractC4299gL2 abstractC4299gL2, FO2 fo2) {
        int b = abstractC4299gL2.b(fo2);
        return l(b) + b;
    }

    public static int E(String str) {
        int length;
        try {
            length = VP2.c(str);
        } catch (SP2 unused) {
            length = str.getBytes(XM2.a).length;
        }
        return l(length) + length;
    }

    public static int l(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int m(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void A(int i, long j) {
        z(i << 3);
        B(j);
    }

    public final void B(long j) {
        boolean z = g;
        int i = this.d;
        byte[] bArr = this.c;
        if (!z || i - this.e < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i2 = this.e;
                    this.e = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new OK(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(i), 1), e);
                }
            }
            int i3 = this.e;
            this.e = i3 + 1;
            bArr[i3] = (byte) j;
            return;
        }
        while (true) {
            int i4 = (int) j;
            if ((j & (-128)) == 0) {
                int i5 = this.e;
                this.e = i5 + 1;
                FP2.c.u(bArr, FP2.f + i5, (byte) i4);
                return;
            }
            int i6 = this.e;
            this.e = i6 + 1;
            FP2.c.u(bArr, FP2.f + i6, (byte) ((i4 | 128) & 255));
            j >>>= 7;
        }
    }

    public final void n(byte b) {
        try {
            byte[] bArr = this.c;
            int i = this.e;
            this.e = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new OK(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
        }
    }

    public final void o(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, this.c, this.e, i2);
            this.e += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new OK(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), Integer.valueOf(i2)), e);
        }
    }

    public final void p(int i, JL2 jl2) {
        z((i << 3) | 2);
        z(jl2.g());
        jl2.o(this);
    }

    public final void q(int i, int i2) {
        z((i << 3) | 5);
        r(i2);
    }

    public final void r(int i) {
        try {
            byte[] bArr = this.c;
            int i2 = this.e;
            int i3 = i2 + 1;
            this.e = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.e = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.e = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.e = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new OK(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
        }
    }

    public final void s(int i, long j) {
        z((i << 3) | 1);
        t(j);
    }

    public final void t(long j) {
        try {
            byte[] bArr = this.c;
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.e = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.e = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.e = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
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
        } catch (IndexOutOfBoundsException e) {
            throw new OK(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
        }
    }

    public final void u(int i, int i2) {
        z(i << 3);
        v(i2);
    }

    public final void v(int i) {
        if (i >= 0) {
            z(i);
        } else {
            B(i);
        }
    }

    public final void w(int i, String str) {
        z((i << 3) | 2);
        int i2 = this.e;
        try {
            int l = l(str.length() * 3);
            int l2 = l(str.length());
            int i3 = this.d;
            byte[] bArr = this.c;
            if (l2 == l) {
                int i4 = i2 + l2;
                this.e = i4;
                int b = VP2.b(str, bArr, i4, i3 - i4);
                this.e = i2;
                z((b - i2) - l2);
                this.e = b;
            } else {
                z(VP2.c(str));
                int i5 = this.e;
                this.e = VP2.b(str, bArr, i5, i3 - i5);
            }
        } catch (SP2 e) {
            this.e = i2;
            f.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
            byte[] bytes = str.getBytes(XM2.a);
            try {
                int length = bytes.length;
                z(length);
                o(bytes, 0, length);
            } catch (IndexOutOfBoundsException e2) {
                throw new OK(e2);
            }
        } catch (IndexOutOfBoundsException e3) {
            throw new OK(e3);
        }
    }

    public final void x(int i, int i2) {
        z((i << 3) | i2);
    }

    public final void y(int i, int i2) {
        z(i << 3);
        z(i2);
    }

    public final void z(int i) {
        while (true) {
            int i2 = i & (-128);
            byte[] bArr = this.c;
            if (i2 == 0) {
                int i3 = this.e;
                this.e = i3 + 1;
                bArr[i3] = (byte) i;
                return;
            } else {
                try {
                    int i4 = this.e;
                    this.e = i4 + 1;
                    bArr[i4] = (byte) ((i | 128) & 255);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new OK(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
                }
            }
            throw new OK(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.e), Integer.valueOf(this.d), 1), e);
        }
    }
}
