package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class LK extends MK {
    public final InputStream R;
    public final byte[] S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;

    public LK(InputStream inputStream) {
        super(0);
        this.Y = Reader.READ_DONE;
        AbstractC1866Ry0.a(inputStream, "input");
        this.R = inputStream;
        this.S = new byte[4096];
        this.T = 0;
        this.V = 0;
        this.X = 0;
    }

    @Override // defpackage.MK
    public final long A() {
        return I();
    }

    @Override // defpackage.MK
    public final boolean B(int i) {
        int y;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            int i4 = this.T - this.V;
            byte[] bArr = this.S;
            if (i4 >= 10) {
                while (i3 < 10) {
                    int i5 = this.V;
                    this.V = i5 + 1;
                    if (bArr[i5] < 0) {
                        i3++;
                    }
                }
                throw C8958yz0.c();
            }
            while (i3 < 10) {
                if (this.V == this.T) {
                    L(1);
                }
                int i6 = this.V;
                this.V = i6 + 1;
                if (bArr[i6] < 0) {
                    i3++;
                }
            }
            throw C8958yz0.c();
            return true;
        }
        if (i2 == 1) {
            M(8);
            return true;
        }
        if (i2 == 2) {
            M(H());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw C8958yz0.b();
            }
            M(4);
            return true;
        }
        do {
            y = y();
            if (y == 0) {
                break;
            }
        } while (B(y));
        c(((i >>> 3) << 3) | 4);
        return true;
    }

    public final byte[] C(int i) {
        byte[] D = D(i);
        if (D != null) {
            return D;
        }
        int i2 = this.V;
        int i3 = this.T;
        int i4 = i3 - i2;
        this.X += i3;
        this.V = 0;
        this.T = 0;
        ArrayList E = E(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.S, i2, bArr, 0, i4);
        Iterator it = E.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
            i4 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] D(int i) {
        if (i == 0) {
            return AbstractC1866Ry0.b;
        }
        if (i < 0) {
            throw C8958yz0.d();
        }
        int i2 = this.X;
        int i3 = this.V;
        int i4 = i2 + i3 + i;
        if (i4 - this.P > 0) {
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.Y;
        if (i4 > i5) {
            M((i5 - i2) - i3);
            throw C8958yz0.e();
        }
        int i6 = this.T - i3;
        int i7 = i - i6;
        InputStream inputStream = this.R;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (C8958yz0 e) {
                e.N = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.S, this.V, bArr, 0, i6);
        this.X += this.T;
        this.V = 0;
        this.T = 0;
        while (i6 < i) {
            try {
                int read = inputStream.read(bArr, i6, i - i6);
                if (read == -1) {
                    throw C8958yz0.e();
                }
                this.X += read;
                i6 += read;
            } catch (C8958yz0 e2) {
                e2.N = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList E(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.R.read(bArr, i2, min - i2);
                if (read == -1) {
                    throw C8958yz0.e();
                }
                this.X += read;
                i2 += read;
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int F() {
        int i = this.V;
        if (this.T - i < 4) {
            L(4);
            i = this.V;
        }
        this.V = i + 4;
        byte[] bArr = this.S;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long G() {
        int i = this.V;
        if (this.T - i < 8) {
            L(8);
            i = this.V;
        }
        this.V = i + 8;
        byte[] bArr = this.S;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public final int H() {
        int i;
        int i2 = this.V;
        int i3 = this.T;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.S;
            byte b = bArr[i2];
            if (b >= 0) {
                this.V = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.V = i5;
                return i;
            }
        }
        return (int) J();
    }

    public final long I() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.V;
        int i2 = this.T;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.S;
            byte b = bArr[i];
            if (b >= 0) {
                this.V = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (bArr[i8] << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (bArr[i4] << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (bArr[i8] << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (bArr[i4] << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (bArr[i8] << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.V = i4;
                return j;
            }
        }
        return J();
    }

    public final long J() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.V == this.T) {
                L(1);
            }
            int i2 = this.V;
            this.V = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.S[i2] & 128) == 0) {
                return j;
            }
        }
        throw C8958yz0.c();
    }

    public final void K() {
        int i = this.T + this.U;
        this.T = i;
        int i2 = this.X + i;
        int i3 = this.Y;
        if (i2 <= i3) {
            this.U = 0;
            return;
        }
        int i4 = i2 - i3;
        this.U = i4;
        this.T = i - i4;
    }

    public final void L(int i) {
        if (N(i)) {
            return;
        }
        if (i <= (this.P - this.X) - this.V) {
            throw C8958yz0.e();
        }
        throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void M(int i) {
        int i2 = this.T;
        int i3 = this.V;
        if (i <= i2 - i3 && i >= 0) {
            this.V = i3 + i;
            return;
        }
        InputStream inputStream = this.R;
        if (i < 0) {
            throw C8958yz0.d();
        }
        int i4 = this.X;
        int i5 = i4 + i3;
        int i6 = i5 + i;
        int i7 = this.Y;
        if (i6 > i7) {
            M((i7 - i4) - i3);
            throw C8958yz0.e();
        }
        this.X = i5;
        int i8 = i2 - i3;
        this.T = 0;
        this.V = 0;
        while (i8 < i) {
            long j = i - i8;
            try {
                try {
                    long skip = inputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i8 += (int) skip;
                    }
                } catch (C8958yz0 e) {
                    e.N = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.X += i8;
                K();
                throw th;
            }
        }
        this.X += i8;
        K();
        if (i8 >= i) {
            return;
        }
        int i9 = this.T;
        int i10 = i9 - this.V;
        this.V = i9;
        L(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.T;
            if (i11 <= i12) {
                this.V = i11;
                return;
            } else {
                i10 += i12;
                this.V = i12;
                L(1);
            }
        }
    }

    public final boolean N(int i) {
        int i2 = this.V;
        int i3 = i2 + i;
        int i4 = this.T;
        if (i3 <= i4) {
            throw new IllegalStateException(AbstractC5894mj.i("refillBuffer() called when ", i, " bytes were already available in buffer"));
        }
        int i5 = this.X;
        int i6 = this.P;
        if (i > (i6 - i5) - i2 || i5 + i2 + i > this.Y) {
            return false;
        }
        byte[] bArr = this.S;
        if (i2 > 0) {
            if (i4 > i2) {
                System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
            }
            this.X += i2;
            this.T -= i2;
            this.V = 0;
        }
        int i7 = this.T;
        int min = Math.min(bArr.length - i7, (i6 - this.X) - i7);
        InputStream inputStream = this.R;
        try {
            int read = inputStream.read(bArr, i7, min);
            if (read == 0 || read < -1 || read > bArr.length) {
                throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
            }
            if (read <= 0) {
                return false;
            }
            this.T += read;
            K();
            if (this.T >= i) {
                return true;
            }
            return N(i);
        } catch (C8958yz0 e) {
            e.N = true;
            throw e;
        }
    }

    @Override // defpackage.MK
    public final void c(int i) {
        if (this.W != i) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.MK
    public final int d() {
        return this.X + this.V;
    }

    @Override // defpackage.MK
    public final boolean f() {
        return this.V == this.T && !N(1);
    }

    @Override // defpackage.MK
    public final void h(int i) {
        this.Y = i;
        K();
    }

    @Override // defpackage.MK
    public final int i(int i) {
        if (i < 0) {
            throw C8958yz0.d();
        }
        int i2 = this.X + this.V + i;
        int i3 = this.Y;
        if (i2 > i3) {
            throw C8958yz0.e();
        }
        this.Y = i2;
        K();
        return i3;
    }

    @Override // defpackage.MK
    public final boolean j() {
        return I() != 0;
    }

    @Override // defpackage.MK
    public final C2573Yt k() {
        int H = H();
        int i = this.T;
        int i2 = this.V;
        int i3 = i - i2;
        byte[] bArr = this.S;
        if (H <= i3 && H > 0) {
            C2573Yt f = C2573Yt.f(bArr, i2, H);
            this.V += H;
            return f;
        }
        if (H == 0) {
            return C2573Yt.P;
        }
        byte[] D = D(H);
        if (D != null) {
            return C2573Yt.f(D, 0, D.length);
        }
        int i4 = this.V;
        int i5 = this.T;
        int i6 = i5 - i4;
        this.X += i5;
        this.V = 0;
        this.T = 0;
        ArrayList E = E(H - i6);
        byte[] bArr2 = new byte[H];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        Iterator it = E.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i6, bArr3.length);
            i6 += bArr3.length;
        }
        C2573Yt c2573Yt = C2573Yt.P;
        return new C2573Yt(bArr2);
    }

    @Override // defpackage.MK
    public final double l() {
        return Double.longBitsToDouble(G());
    }

    @Override // defpackage.MK
    public final int m() {
        return H();
    }

    @Override // defpackage.MK
    public final int n() {
        return F();
    }

    @Override // defpackage.MK
    public final long o() {
        return G();
    }

    @Override // defpackage.MK
    public final float p() {
        return Float.intBitsToFloat(F());
    }

    @Override // defpackage.MK
    public final int q() {
        return H();
    }

    @Override // defpackage.MK
    public final long r() {
        return I();
    }

    @Override // defpackage.MK
    public final int s() {
        return F();
    }

    @Override // defpackage.MK
    public final long t() {
        return G();
    }

    @Override // defpackage.MK
    public final int u() {
        int H = H();
        return (-(H & 1)) ^ (H >>> 1);
    }

    @Override // defpackage.MK
    public final long v() {
        long I = I();
        return (-(I & 1)) ^ (I >>> 1);
    }

    @Override // defpackage.MK
    public final String w() {
        int H = H();
        byte[] bArr = this.S;
        if (H > 0) {
            int i = this.T;
            int i2 = this.V;
            if (H <= i - i2) {
                String str = new String(bArr, i2, H, AbstractC1866Ry0.a);
                this.V += H;
                return str;
            }
        }
        if (H == 0) {
            return "";
        }
        if (H > this.T) {
            return new String(C(H), AbstractC1866Ry0.a);
        }
        L(H);
        String str2 = new String(bArr, this.V, H, AbstractC1866Ry0.a);
        this.V += H;
        return str2;
    }

    @Override // defpackage.MK
    public final String x() {
        int H = H();
        int i = this.V;
        int i2 = this.T;
        int i3 = i2 - i;
        byte[] bArr = this.S;
        if (H <= i3 && H > 0) {
            this.V = i + H;
        } else {
            if (H == 0) {
                return "";
            }
            i = 0;
            if (H <= i2) {
                L(H);
                this.V = H;
            } else {
                bArr = C(H);
            }
        }
        return AbstractC0701Gs2.a.b(bArr, i, H);
    }

    @Override // defpackage.MK
    public final int y() {
        if (f()) {
            this.W = 0;
            return 0;
        }
        int H = H();
        this.W = H;
        if ((H >>> 3) != 0) {
            return H;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    @Override // defpackage.MK
    public final int z() {
        return H();
    }
}
