package defpackage;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class HL2 extends JL2 {
    public final byte[] P;

    public HL2(byte[] bArr) {
        bArr.getClass();
        this.P = bArr;
    }

    @Override // defpackage.JL2
    public byte d(int i) {
        return this.P[i];
    }

    @Override // defpackage.JL2
    public byte e(int i) {
        return this.P[i];
    }

    @Override // defpackage.JL2
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JL2) || g() != ((JL2) obj).g()) {
            return false;
        }
        if (g() == 0) {
            return true;
        }
        if (!(obj instanceof HL2)) {
            return obj.equals(this);
        }
        HL2 hl2 = (HL2) obj;
        int i = this.N;
        int i2 = hl2.N;
        if (i == 0 || i2 == 0 || i == i2) {
            return w(hl2, 0, g());
        }
        return false;
    }

    @Override // defpackage.JL2
    public int g() {
        return this.P.length;
    }

    @Override // defpackage.JL2
    public void h(int i, byte[] bArr, int i2, int i3) {
        System.arraycopy(this.P, i, bArr, i2, i3);
    }

    @Override // defpackage.JL2
    public final int i() {
        return 0;
    }

    @Override // defpackage.JL2
    public final boolean j() {
        return true;
    }

    @Override // defpackage.JL2
    public final int k(int i, int i2, int i3) {
        int v = v() + i2;
        Charset charset = XM2.a;
        for (int i4 = v; i4 < v + i3; i4++) {
            i = (i * 31) + this.P[i4];
        }
        return i;
    }

    @Override // defpackage.JL2
    public final int l(int i, int i2, int i3) {
        int v = v() + i2;
        VP2.a.getClass();
        return C2566Yr0.A(i, this.P, v, i3 + v);
    }

    @Override // defpackage.JL2
    public final JL2 m(int i, int i2) {
        int q = JL2.q(i, i2, g());
        if (q == 0) {
            return JL2.O;
        }
        return new BL2(this.P, v() + i, q);
    }

    @Override // defpackage.JL2
    public final String n() {
        Charset charset = XM2.a;
        return new String(this.P, v(), g(), charset);
    }

    @Override // defpackage.JL2
    public final void o(ZU2 zu2) {
        ((PL2) zu2).o(this.P, v(), g());
    }

    @Override // defpackage.JL2
    public final boolean p() {
        int v = v();
        return VP2.d(this.P, v, g() + v);
    }

    public int v() {
        return 0;
    }

    public final boolean w(JL2 jl2, int i, int i2) {
        if (i2 > jl2.g()) {
            throw new IllegalArgumentException("Length too large: " + i2 + g());
        }
        int i3 = i + i2;
        if (i3 > jl2.g()) {
            int g = jl2.g();
            StringBuilder p = AbstractC5894mj.p(i, i2, "Ran off end of other: ", ", ", ", ");
            p.append(g);
            throw new IllegalArgumentException(p.toString());
        }
        if (!(jl2 instanceof HL2)) {
            return jl2.m(i, i3).equals(m(0, i2));
        }
        HL2 hl2 = (HL2) jl2;
        int v = v() + i2;
        int v2 = v();
        int v3 = hl2.v() + i;
        while (v2 < v) {
            if (this.P[v2] != hl2.P[v3]) {
                return false;
            }
            v2++;
            v3++;
        }
        return true;
    }
}
