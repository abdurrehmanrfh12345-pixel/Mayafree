package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class KK extends MK {
    public final byte[] R;
    public int S;
    public int T;
    public int U;
    public final int V;
    public int W;
    public int X;

    public KK(byte[] bArr, int i, int i2, boolean z) {
        super(0);
        this.X = Reader.READ_DONE;
        this.R = bArr;
        this.S = i2 + i;
        this.U = i;
        this.V = i;
    }

    @Override // defpackage.MK
    public final long A() {
        return F();
    }

    @Override // defpackage.MK
    public final boolean B(int i) {
        int y;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            int i4 = this.S - this.U;
            byte[] bArr = this.R;
            if (i4 >= 10) {
                while (i3 < 10) {
                    int i5 = this.U;
                    this.U = i5 + 1;
                    if (bArr[i5] < 0) {
                        i3++;
                    }
                }
                throw C8958yz0.c();
            }
            while (i3 < 10) {
                int i6 = this.U;
                if (i6 == this.S) {
                    throw C8958yz0.e();
                }
                this.U = i6 + 1;
                if (bArr[i6] < 0) {
                    i3++;
                }
            }
            throw C8958yz0.c();
            return true;
        }
        if (i2 == 1) {
            I(8);
            return true;
        }
        if (i2 == 2) {
            I(E());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw C8958yz0.b();
            }
            I(4);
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

    public final int C() {
        int i = this.U;
        if (this.S - i < 4) {
            throw C8958yz0.e();
        }
        this.U = i + 4;
        byte[] bArr = this.R;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long D() {
        int i = this.U;
        if (this.S - i < 8) {
            throw C8958yz0.e();
        }
        this.U = i + 8;
        byte[] bArr = this.R;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public final int E() {
        int i;
        int i2 = this.U;
        int i3 = this.S;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.R;
            byte b = bArr[i2];
            if (b >= 0) {
                this.U = i4;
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
                this.U = i5;
                return i;
            }
        }
        return (int) G();
    }

    public final long F() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.U;
        int i2 = this.S;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.R;
            byte b = bArr[i];
            if (b >= 0) {
                this.U = i3;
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
                this.U = i4;
                return j;
            }
        }
        return G();
    }

    public final long G() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.U;
            if (i2 == this.S) {
                throw C8958yz0.e();
            }
            this.U = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.R[i2] & 128) == 0) {
                return j;
            }
        }
        throw C8958yz0.c();
    }

    public final void H() {
        int i = this.S + this.T;
        this.S = i;
        int i2 = i - this.V;
        int i3 = this.X;
        if (i2 <= i3) {
            this.T = 0;
            return;
        }
        int i4 = i2 - i3;
        this.T = i4;
        this.S = i - i4;
    }

    public final void I(int i) {
        if (i >= 0) {
            int i2 = this.S;
            int i3 = this.U;
            if (i <= i2 - i3) {
                this.U = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw C8958yz0.e();
        }
        throw C8958yz0.d();
    }

    @Override // defpackage.MK
    public final void c(int i) {
        if (this.W != i) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.MK
    public final int d() {
        return this.U - this.V;
    }

    @Override // defpackage.MK
    public final boolean f() {
        return this.U == this.S;
    }

    @Override // defpackage.MK
    public final void h(int i) {
        this.X = i;
        H();
    }

    @Override // defpackage.MK
    public final int i(int i) {
        if (i < 0) {
            throw C8958yz0.d();
        }
        int d = d() + i;
        if (d < 0) {
            throw new IOException("Failed to parse the message.");
        }
        int i2 = this.X;
        if (d > i2) {
            throw C8958yz0.e();
        }
        this.X = d;
        H();
        return i2;
    }

    @Override // defpackage.MK
    public final boolean j() {
        return F() != 0;
    }

    @Override // defpackage.MK
    public final C2573Yt k() {
        byte[] bArr;
        int E = E();
        byte[] bArr2 = this.R;
        if (E > 0) {
            int i = this.S;
            int i2 = this.U;
            if (E <= i - i2) {
                C2573Yt f = C2573Yt.f(bArr2, i2, E);
                this.U += E;
                return f;
            }
        }
        if (E == 0) {
            return C2573Yt.P;
        }
        if (E > 0) {
            int i3 = this.S;
            int i4 = this.U;
            if (E <= i3 - i4) {
                int i5 = E + i4;
                this.U = i5;
                bArr = Arrays.copyOfRange(bArr2, i4, i5);
                C2573Yt c2573Yt = C2573Yt.P;
                return new C2573Yt(bArr);
            }
        }
        if (E > 0) {
            throw C8958yz0.e();
        }
        if (E != 0) {
            throw C8958yz0.d();
        }
        bArr = AbstractC1866Ry0.b;
        C2573Yt c2573Yt2 = C2573Yt.P;
        return new C2573Yt(bArr);
    }

    @Override // defpackage.MK
    public final double l() {
        return Double.longBitsToDouble(D());
    }

    @Override // defpackage.MK
    public final int m() {
        return E();
    }

    @Override // defpackage.MK
    public final int n() {
        return C();
    }

    @Override // defpackage.MK
    public final long o() {
        return D();
    }

    @Override // defpackage.MK
    public final float p() {
        return Float.intBitsToFloat(C());
    }

    @Override // defpackage.MK
    public final int q() {
        return E();
    }

    @Override // defpackage.MK
    public final long r() {
        return F();
    }

    @Override // defpackage.MK
    public final int s() {
        return C();
    }

    @Override // defpackage.MK
    public final long t() {
        return D();
    }

    @Override // defpackage.MK
    public final int u() {
        int E = E();
        return (-(E & 1)) ^ (E >>> 1);
    }

    @Override // defpackage.MK
    public final long v() {
        long F = F();
        return (-(F & 1)) ^ (F >>> 1);
    }

    @Override // defpackage.MK
    public final String w() {
        int E = E();
        if (E > 0) {
            int i = this.S;
            int i2 = this.U;
            if (E <= i - i2) {
                String str = new String(this.R, i2, E, AbstractC1866Ry0.a);
                this.U += E;
                return str;
            }
        }
        if (E == 0) {
            return "";
        }
        if (E < 0) {
            throw C8958yz0.d();
        }
        throw C8958yz0.e();
    }

    @Override // defpackage.MK
    public final String x() {
        int E = E();
        if (E > 0) {
            int i = this.S;
            int i2 = this.U;
            if (E <= i - i2) {
                String b = AbstractC0701Gs2.a.b(this.R, i2, E);
                this.U += E;
                return b;
            }
        }
        if (E == 0) {
            return "";
        }
        if (E <= 0) {
            throw C8958yz0.d();
        }
        throw C8958yz0.e();
    }

    @Override // defpackage.MK
    public final int y() {
        if (f()) {
            this.W = 0;
            return 0;
        }
        int E = E();
        this.W = E;
        if ((E >>> 3) != 0) {
            return E;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    @Override // defpackage.MK
    public final int z() {
        return E();
    }
}
