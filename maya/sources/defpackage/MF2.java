package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class MF2 extends DE1 implements Serializable {
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;

    public MF2(int i, int i2) {
        int i3 = ~i;
        this.P = i;
        this.Q = i2;
        this.R = 0;
        this.S = 0;
        this.T = i3;
        this.U = (i << 10) ^ (i2 >>> 4);
        if ((i | i2 | i3) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.".toString());
        }
        for (int i4 = 0; i4 < 64; i4++) {
            e();
        }
    }

    @Override // defpackage.DE1
    public final int a(int i) {
        return ((-i) >> 31) & (e() >>> (32 - i));
    }

    @Override // defpackage.DE1
    public final int e() {
        int i = this.P;
        int i2 = i ^ (i >>> 2);
        this.P = this.Q;
        this.Q = this.R;
        this.R = this.S;
        int i3 = this.T;
        this.S = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.T = i4;
        int i5 = this.U + 362437;
        this.U = i5;
        return i4 + i5;
    }
}
