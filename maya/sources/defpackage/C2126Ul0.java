package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* renamed from: Ul0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2126Ul0 implements InterfaceC6994r72 {
    public byte N;
    public final PE1 O;
    public final Inflater P;
    public final C3947ex0 Q;
    public final CRC32 R;

    public C2126Ul0(InterfaceC6994r72 interfaceC6994r72) {
        PE1 pe1 = new PE1(interfaceC6994r72);
        this.O = pe1;
        Inflater inflater = new Inflater(true);
        this.P = inflater;
        this.Q = new C3947ex0(pe1, inflater);
        this.R = new CRC32();
    }

    public static void c(int i, String str, int i2) {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    @Override // defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        PE1 pe1;
        long j2;
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
        }
        if (j == 0) {
            return 0L;
        }
        byte b = this.N;
        CRC32 crc32 = this.R;
        PE1 pe12 = this.O;
        if (b == 0) {
            pe12.i0(10L);
            C1945Ss c1945Ss2 = pe12.O;
            byte g = c1945Ss2.g(3L);
            boolean z = ((g >> 1) & 1) == 1;
            if (z) {
                d(pe12.O, 0L, 10L);
            }
            c(8075, "ID1ID2", pe12.readShort());
            pe12.r(8L);
            if (((g >> 2) & 1) == 1) {
                pe12.i0(2L);
                if (z) {
                    d(pe12.O, 0L, 2L);
                }
                long I = c1945Ss2.I() & 65535;
                pe12.i0(I);
                if (z) {
                    d(pe12.O, 0L, I);
                    j2 = I;
                } else {
                    j2 = I;
                }
                pe12.r(j2);
            }
            if (((g >> 3) & 1) == 1) {
                long c = pe12.c((byte) 0, 0L, Long.MAX_VALUE);
                if (c == -1) {
                    throw new EOFException();
                }
                if (z) {
                    pe1 = pe12;
                    d(pe12.O, 0L, c + 1);
                } else {
                    pe1 = pe12;
                }
                pe1.r(c + 1);
            } else {
                pe1 = pe12;
            }
            if (((g >> 4) & 1) == 1) {
                long c2 = pe1.c((byte) 0, 0L, Long.MAX_VALUE);
                if (c2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    d(pe1.O, 0L, c2 + 1);
                }
                pe1.r(c2 + 1);
            }
            if (z) {
                c(pe1.d(), "FHCRC", (short) crc32.getValue());
                crc32.reset();
            }
            this.N = (byte) 1;
        } else {
            pe1 = pe12;
        }
        if (this.N == 1) {
            long j3 = c1945Ss.O;
            long X = this.Q.X(c1945Ss, j);
            if (X != -1) {
                d(c1945Ss, j3, X);
                return X;
            }
            this.N = (byte) 2;
        }
        if (this.N != 2) {
            return -1L;
        }
        c(pe1.H(), "CRC", (int) crc32.getValue());
        c(pe1.H(), "ISIZE", (int) this.P.getBytesWritten());
        this.N = (byte) 3;
        if (pe1.K()) {
            return -1L;
        }
        throw new IOException("gzip finished without exhausting source");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.Q.close();
    }

    public final void d(C1945Ss c1945Ss, long j, long j2) {
        FR1 fr1 = c1945Ss.N;
        while (true) {
            int i = fr1.c;
            int i2 = fr1.b;
            if (j < i - i2) {
                break;
            }
            j -= i - i2;
            fr1 = fr1.f;
        }
        while (j2 > 0) {
            int min = (int) Math.min(fr1.c - r6, j2);
            this.R.update(fr1.a, (int) (fr1.b + j), min);
            j2 -= min;
            fr1 = fr1.f;
            j = 0;
        }
    }

    @Override // defpackage.InterfaceC6994r72
    public final C3655dm2 f() {
        return this.O.N.f();
    }
}
