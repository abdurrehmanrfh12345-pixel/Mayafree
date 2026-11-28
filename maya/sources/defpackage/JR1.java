package defpackage;

import java.security.MessageDigest;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class JR1 extends C2677Zt {
    public final transient byte[][] R;
    public final transient int[] S;

    public JR1(byte[][] bArr, int[] iArr) {
        super(C2677Zt.Q.N);
        this.R = bArr;
        this.S = iArr;
    }

    @Override // defpackage.C2677Zt
    public final String a() {
        return s().a();
    }

    @Override // defpackage.C2677Zt
    public final C2677Zt c(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.R;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.S;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        return new C2677Zt(messageDigest.digest());
    }

    @Override // defpackage.C2677Zt
    public final int d() {
        return this.S[this.R.length - 1];
    }

    @Override // defpackage.C2677Zt
    public final String e() {
        return s().e();
    }

    @Override // defpackage.C2677Zt
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2677Zt) {
            C2677Zt c2677Zt = (C2677Zt) obj;
            if (c2677Zt.d() == d() && k(0, c2677Zt, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.C2677Zt
    public final int f(int i, byte[] bArr) {
        return s().f(i, bArr);
    }

    @Override // defpackage.C2677Zt
    public final byte[] h() {
        return r();
    }

    @Override // defpackage.C2677Zt
    public final int hashCode() {
        int i = this.O;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.R;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.S;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.O = i3;
        return i3;
    }

    @Override // defpackage.C2677Zt
    public final byte i(int i) {
        byte[][] bArr = this.R;
        int length = bArr.length - 1;
        int[] iArr = this.S;
        AbstractC6890qi.b(iArr[length], i, 1L);
        int k = AbstractC5321kQ2.k(this, i);
        return bArr[k][(i - (k == 0 ? 0 : iArr[k - 1])) + iArr[bArr.length + k]];
    }

    @Override // defpackage.C2677Zt
    public final int j(int i, byte[] bArr) {
        return s().j(i, bArr);
    }

    @Override // defpackage.C2677Zt
    public final boolean k(int i, C2677Zt c2677Zt, int i2) {
        if (i < 0 || i > d() - i2) {
            return false;
        }
        int i3 = i2 + i;
        int k = AbstractC5321kQ2.k(this, i);
        int i4 = 0;
        while (i < i3) {
            int[] iArr = this.S;
            int i5 = k == 0 ? 0 : iArr[k - 1];
            int i6 = iArr[k] - i5;
            byte[][] bArr = this.R;
            int i7 = iArr[bArr.length + k];
            int min = Math.min(i3, i6 + i5) - i;
            if (!c2677Zt.l(i4, bArr[k], (i - i5) + i7, min)) {
                return false;
            }
            i4 += min;
            i += min;
            k++;
        }
        return true;
    }

    @Override // defpackage.C2677Zt
    public final boolean l(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > d() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int k = AbstractC5321kQ2.k(this, i);
        while (i < i4) {
            int[] iArr = this.S;
            int i5 = k == 0 ? 0 : iArr[k - 1];
            int i6 = iArr[k] - i5;
            byte[][] bArr2 = this.R;
            int i7 = iArr[bArr2.length + k];
            int min = Math.min(i4, i6 + i5) - i;
            if (!AbstractC6890qi.a(bArr2[k], (i - i5) + i7, bArr, i2, min)) {
                return false;
            }
            i2 += min;
            i += min;
            k++;
        }
        return true;
    }

    @Override // defpackage.C2677Zt
    public final C2677Zt m(int i, int i2) {
        if (i2 == -1234567890) {
            i2 = d();
        }
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("beginIndex=", i, " < 0").toString());
        }
        if (i2 > d()) {
            StringBuilder h = AbstractC1815Rl1.h("endIndex=", i2, " > length(");
            h.append(d());
            h.append(')');
            throw new IllegalArgumentException(h.toString().toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i2, i, "endIndex=", " < beginIndex=").toString());
        }
        if (i == 0 && i2 == d()) {
            return this;
        }
        if (i == i2) {
            return C2677Zt.Q;
        }
        int k = AbstractC5321kQ2.k(this, i);
        int k2 = AbstractC5321kQ2.k(this, i2 - 1);
        int i4 = k2 + 1;
        byte[][] bArr = this.R;
        PT2.a(i4, bArr.length);
        byte[][] bArr2 = (byte[][]) Arrays.copyOfRange(bArr, k, i4);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.S;
        if (k <= k2) {
            int i5 = k;
            int i6 = 0;
            while (true) {
                iArr[i6] = Math.min(iArr2[i5] - i, i3);
                int i7 = i6 + 1;
                iArr[i6 + bArr2.length] = iArr2[bArr.length + i5];
                if (i5 == k2) {
                    break;
                }
                i5++;
                i6 = i7;
            }
        }
        int i8 = k != 0 ? iArr2[k - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i8) + iArr[length];
        return new JR1(bArr2, iArr);
    }

    @Override // defpackage.C2677Zt
    public final C2677Zt o() {
        return s().o();
    }

    @Override // defpackage.C2677Zt
    public final void q(C1945Ss c1945Ss, int i) {
        int k = AbstractC5321kQ2.k(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.S;
            int i3 = k == 0 ? 0 : iArr[k - 1];
            int i4 = iArr[k] - i3;
            byte[][] bArr = this.R;
            int i5 = iArr[bArr.length + k];
            int min = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            FR1 fr1 = new FR1(bArr[k], i6, i6 + min, true, false);
            FR1 fr12 = c1945Ss.N;
            if (fr12 == null) {
                fr1.g = fr1;
                fr1.f = fr1;
                c1945Ss.N = fr1;
            } else {
                fr12.g.b(fr1);
            }
            i2 += min;
            k++;
        }
        c1945Ss.O += i;
    }

    public final byte[] r() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.R;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.S;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            System.arraycopy(bArr2[i], i4, bArr, i3, (i4 + i6) - i4);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public final C2677Zt s() {
        return new C2677Zt(r());
    }

    @Override // defpackage.C2677Zt
    public final String toString() {
        return s().toString();
    }
}
