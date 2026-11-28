package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import java.util.zip.Deflater;

/* loaded from: classes2.dex */
public final class GB2 implements Closeable {
    public final InterfaceC5183jt N;
    public final Random O;
    public final boolean P;
    public final boolean Q;
    public final long R;
    public final C1945Ss T;
    public boolean U;
    public C6752q91 V;
    public final C1945Ss S = new Object();
    public final byte[] W = new byte[4];
    public final C1737Qs X = new C1737Qs();

    /* JADX WARN: Type inference failed for: r2v1, types: [Ss, java.lang.Object] */
    public GB2(OE1 oe1, Random random, boolean z, boolean z2, long j) {
        this.N = oe1;
        this.O = random;
        this.P = z;
        this.Q = z2;
        this.R = j;
        this.T = oe1.O;
    }

    public final void c(int i, C2677Zt c2677Zt) {
        if (this.U) {
            throw new IOException("closed");
        }
        int d = c2677Zt.d();
        if (d > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
        }
        C1945Ss c1945Ss = this.T;
        c1945Ss.f0(i | 128);
        c1945Ss.f0(d | 128);
        Random random = this.O;
        byte[] bArr = this.W;
        random.nextBytes(bArr);
        c1945Ss.c0(bArr, 0, bArr.length);
        if (d > 0) {
            long j = c1945Ss.O;
            c2677Zt.q(c1945Ss, c2677Zt.d());
            C1737Qs c1737Qs = this.X;
            c1945Ss.D(c1737Qs);
            c1737Qs.d(j);
            AbstractC9082zT2.k(c1737Qs, bArr);
            c1737Qs.close();
        }
        this.N.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C6752q91 c6752q91 = this.V;
        if (c6752q91 != null) {
            c6752q91.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, C2677Zt c2677Zt) {
        C1945Ss c1945Ss;
        if (this.U) {
            throw new IOException("closed");
        }
        C1945Ss c1945Ss2 = this.S;
        c1945Ss2.getClass();
        c2677Zt.q(c1945Ss2, c2677Zt.d());
        int i2 = i | 128;
        if (this.P && c2677Zt.N.length >= this.R) {
            C6752q91 c6752q91 = this.V;
            if (c6752q91 == null) {
                c6752q91 = new C6752q91(this.Q, 0);
                this.V = c6752q91;
            }
            C1945Ss c1945Ss3 = c6752q91.P;
            if (c1945Ss3.O != 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (c6752q91.O) {
                ((Deflater) c6752q91.Q).reset();
            }
            long j = c1945Ss2.O;
            C6592pW c6592pW = (C6592pW) c6752q91.R;
            c6592pW.j(c1945Ss2, j);
            c6592pW.flush();
            if (c1945Ss3.y(c1945Ss3.O - r2.N.length, AbstractC7001r91.a)) {
                long j2 = c1945Ss3.O - 4;
                C1737Qs D = c1945Ss3.D(AbstractC6890qi.a);
                try {
                    D.c(j2);
                    PZ2.s(D, null);
                } finally {
                }
            } else {
                c1945Ss3.f0(0);
            }
            c1945Ss2.j(c1945Ss3, c1945Ss3.O);
            i2 = i | 192;
        }
        long j3 = c1945Ss2.O;
        C1945Ss c1945Ss4 = this.T;
        c1945Ss4.f0(i2);
        if (j3 <= 125) {
            c1945Ss4.f0(((int) j3) | 128);
        } else {
            if (j3 > 65535) {
                c1945Ss4.f0(255);
                FR1 V = c1945Ss4.V(8);
                int i3 = V.c;
                byte[] bArr = V.a;
                bArr[i3] = (byte) ((j3 >>> 56) & 255);
                bArr[i3 + 1] = (byte) ((j3 >>> 48) & 255);
                c1945Ss = c1945Ss2;
                bArr[i3 + 2] = (byte) ((j3 >>> 40) & 255);
                bArr[i3 + 3] = (byte) ((j3 >>> 32) & 255);
                bArr[i3 + 4] = (byte) ((j3 >>> 24) & 255);
                bArr[i3 + 5] = (byte) ((j3 >>> 16) & 255);
                bArr[i3 + 6] = (byte) ((j3 >>> 8) & 255);
                bArr[i3 + 7] = (byte) (j3 & 255);
                V.c = i3 + 8;
                c1945Ss4.O += 8;
                Random random = this.O;
                byte[] bArr2 = this.W;
                random.nextBytes(bArr2);
                c1945Ss4.c0(bArr2, 0, bArr2.length);
                if (j3 > 0) {
                    C1737Qs c1737Qs = this.X;
                    c1945Ss.D(c1737Qs);
                    c1737Qs.d(0L);
                    AbstractC9082zT2.k(c1737Qs, bArr2);
                    c1737Qs.close();
                }
                c1945Ss4.j(c1945Ss, j3);
                this.N.t();
            }
            c1945Ss4.f0(254);
            c1945Ss4.t0((int) j3);
        }
        c1945Ss = c1945Ss2;
        Random random2 = this.O;
        byte[] bArr22 = this.W;
        random2.nextBytes(bArr22);
        c1945Ss4.c0(bArr22, 0, bArr22.length);
        if (j3 > 0) {
        }
        c1945Ss4.j(c1945Ss, j3);
        this.N.t();
    }
}
