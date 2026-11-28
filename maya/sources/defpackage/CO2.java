package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.charset.Charset;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class CO2 extends JL2 {
    public static final int[] U = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Reader.READ_DONE};
    public final int P;
    public final JL2 Q;
    public final JL2 R;
    public final int S;
    public final int T;

    public CO2(JL2 jl2, JL2 jl22) {
        this.Q = jl2;
        this.R = jl22;
        int g = jl2.g();
        this.S = g;
        this.P = jl22.g() + g;
        this.T = Math.max(jl2.i(), jl22.i()) + 1;
    }

    public static int v(int i) {
        return i >= 47 ? Reader.READ_DONE : U[i];
    }

    @Override // defpackage.JL2
    public final byte d(int i) {
        JL2.u(i, this.P);
        return e(i);
    }

    @Override // defpackage.JL2
    public final byte e(int i) {
        int i2 = this.S;
        return i < i2 ? this.Q.e(i) : this.R.e(i - i2);
    }

    @Override // defpackage.JL2
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JL2)) {
            return false;
        }
        JL2 jl2 = (JL2) obj;
        int g = jl2.g();
        int i = this.P;
        if (i != g) {
            return false;
        }
        if (i == 0) {
            return true;
        }
        int i2 = this.N;
        int i3 = jl2.N;
        if (i2 != 0 && i3 != 0 && i2 != i3) {
            return false;
        }
        C8562xO2 c8562xO2 = new C8562xO2(this);
        HL2 next = c8562xO2.next();
        C8562xO2 c8562xO22 = new C8562xO2(jl2);
        HL2 next2 = c8562xO22.next();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int g2 = next.g() - i4;
            int g3 = next2.g() - i5;
            int min = Math.min(g2, g3);
            if (!(i4 == 0 ? next.w(next2, i5, min) : next2.w(next, i4, min))) {
                return false;
            }
            i6 += min;
            if (i6 >= i) {
                if (i6 == i) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (min == g2) {
                i4 = 0;
                next = c8562xO2.next();
            } else {
                i4 += min;
                next = next;
            }
            if (min == g3) {
                next2 = c8562xO22.next();
                i5 = 0;
            } else {
                i5 += min;
            }
        }
    }

    @Override // defpackage.JL2
    public final int g() {
        return this.P;
    }

    @Override // defpackage.JL2
    public final void h(int i, byte[] bArr, int i2, int i3) {
        int i4 = i + i3;
        JL2 jl2 = this.Q;
        int i5 = this.S;
        if (i4 <= i5) {
            jl2.h(i, bArr, i2, i3);
            return;
        }
        JL2 jl22 = this.R;
        if (i >= i5) {
            jl22.h(i - i5, bArr, i2, i3);
            return;
        }
        int i6 = i5 - i;
        jl2.h(i, bArr, i2, i6);
        jl22.h(0, bArr, i2 + i6, i3 - i6);
    }

    @Override // defpackage.JL2
    public final int i() {
        return this.T;
    }

    @Override // defpackage.JL2, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C5563lO2(this);
    }

    @Override // defpackage.JL2
    public final boolean j() {
        return this.P >= v(this.T);
    }

    @Override // defpackage.JL2
    public final int k(int i, int i2, int i3) {
        int i4 = i2 + i3;
        JL2 jl2 = this.Q;
        int i5 = this.S;
        if (i4 <= i5) {
            return jl2.k(i, i2, i3);
        }
        JL2 jl22 = this.R;
        if (i2 >= i5) {
            return jl22.k(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return jl22.k(jl2.k(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.JL2
    public final int l(int i, int i2, int i3) {
        int i4 = i2 + i3;
        JL2 jl2 = this.Q;
        int i5 = this.S;
        if (i4 <= i5) {
            return jl2.l(i, i2, i3);
        }
        JL2 jl22 = this.R;
        if (i2 >= i5) {
            return jl22.l(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return jl22.l(jl2.l(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.JL2
    public final JL2 m(int i, int i2) {
        int i3 = this.P;
        int q = JL2.q(i, i2, i3);
        if (q == 0) {
            return JL2.O;
        }
        if (q == i3) {
            return this;
        }
        JL2 jl2 = this.Q;
        int i4 = this.S;
        if (i2 <= i4) {
            return jl2.m(i, i2);
        }
        JL2 jl22 = this.R;
        if (i < i4) {
            return new CO2(jl2.m(i, jl2.g()), jl22.m(0, i2 - i4));
        }
        return jl22.m(i - i4, i2 - i4);
    }

    @Override // defpackage.JL2
    public final String n() {
        byte[] bArr;
        Charset charset = XM2.a;
        int g = g();
        if (g == 0) {
            bArr = XM2.b;
        } else {
            byte[] bArr2 = new byte[g];
            h(0, bArr2, 0, g);
            bArr = bArr2;
        }
        return new String(bArr, charset);
    }

    @Override // defpackage.JL2
    public final void o(ZU2 zu2) {
        this.Q.o(zu2);
        this.R.o(zu2);
    }

    @Override // defpackage.JL2
    public final boolean p() {
        int l = this.Q.l(0, 0, this.S);
        JL2 jl2 = this.R;
        return jl2.l(l, 0, jl2.g()) == 0;
    }

    @Override // defpackage.JL2
    /* renamed from: r */
    public final AbstractC4789iI2 iterator() {
        return new C5563lO2(this);
    }
}
