package defpackage;

import java.util.Arrays;

/* renamed from: od1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6372od1 {
    public int[] a;
    public int b;

    public C6372od1(int i) {
        int[] iArr;
        if (i == 0) {
            iArr = AbstractC0307Cy0.a;
        } else {
            iArr = new int[i];
        }
        this.a = iArr;
    }

    public final void a(int i) {
        b(this.b + 1);
        int[] iArr = this.a;
        int i2 = this.b;
        iArr[i2] = i;
        this.b = i2 + 1;
    }

    public final void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            this.a = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
        }
    }

    public final int c(int i) {
        if (i >= 0 && i < this.b) {
            return this.a[i];
        }
        StringBuilder h = AbstractC1815Rl1.h("Index ", i, " must be in 0..");
        h.append(this.b - 1);
        throw new IndexOutOfBoundsException(h.toString());
    }

    public final int d(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.b)) {
            StringBuilder h = AbstractC1815Rl1.h("Index ", i, " must be in 0..");
            h.append(this.b - 1);
            throw new IndexOutOfBoundsException(h.toString());
        }
        int[] iArr = this.a;
        int i3 = iArr[i];
        if (i != i2 - 1) {
            AbstractC6140ni.g(i, i + 1, i2, iArr, iArr);
        }
        this.b--;
        return i3;
    }

    public final void e(int i, int i2) {
        if (i < 0 || i >= this.b) {
            StringBuilder h = AbstractC1815Rl1.h("set index ", i, " must be between 0 .. ");
            h.append(this.b - 1);
            throw new IndexOutOfBoundsException(h.toString());
        }
        int[] iArr = this.a;
        int i3 = iArr[i];
        iArr[i] = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6372od1) {
            C6372od1 c6372od1 = (C6372od1) obj;
            int i = c6372od1.b;
            int i2 = this.b;
            if (i == i2) {
                int[] iArr = this.a;
                int[] iArr2 = c6372od1.a;
                C9204zy0 v = BU2.v(0, i2);
                int i3 = v.N;
                int i4 = v.O;
                if (i3 > i4) {
                    return true;
                }
                while (iArr[i3] == iArr2[i3]) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.a;
        int i = this.b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += Integer.hashCode(iArr[i3]) * 31;
        }
        return i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.a;
        int i = this.b;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sb.append((CharSequence) "]");
                break;
            }
            int i3 = iArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i3);
            i2++;
        }
        return sb.toString();
    }

    public /* synthetic */ C6372od1() {
        this(16);
    }
}
