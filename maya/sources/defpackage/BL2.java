package defpackage;

/* loaded from: classes.dex */
public final class BL2 extends HL2 {
    public final int Q;
    public final int R;

    public BL2(byte[] bArr, int i, int i2) {
        super(bArr);
        JL2.q(i, i + i2, bArr.length);
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.HL2, defpackage.JL2
    public final byte d(int i) {
        JL2.u(i, this.R);
        return this.P[this.Q + i];
    }

    @Override // defpackage.HL2, defpackage.JL2
    public final byte e(int i) {
        return this.P[this.Q + i];
    }

    @Override // defpackage.HL2, defpackage.JL2
    public final int g() {
        return this.R;
    }

    @Override // defpackage.HL2, defpackage.JL2
    public final void h(int i, byte[] bArr, int i2, int i3) {
        System.arraycopy(this.P, this.Q + i, bArr, i2, i3);
    }

    @Override // defpackage.HL2
    public final int v() {
        return this.Q;
    }
}
