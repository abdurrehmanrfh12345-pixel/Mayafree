package defpackage;

import java.util.Arrays;

/* renamed from: zd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9121zd1 {
    public Object[] a = new Object[16];
    public int b;

    public final void a(Object obj) {
        int i = this.b + 1;
        Object[] objArr = this.a;
        if (objArr.length < i) {
            this.a = Arrays.copyOf(objArr, Math.max(i, (objArr.length * 3) / 2));
        }
        Object[] objArr2 = this.a;
        int i2 = this.b;
        objArr2[i2] = obj;
        this.b = i2 + 1;
    }

    public final int b(Object obj) {
        int i = 0;
        if (obj == null) {
            Object[] objArr = this.a;
            int i2 = this.b;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        Object[] objArr2 = this.a;
        int i3 = this.b;
        while (i < i3) {
            if (obj.equals(objArr2[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void c(Object obj) {
        int i;
        int b = b(obj);
        if (b >= 0) {
            if (b < 0 || b >= (i = this.b)) {
                StringBuilder h = AbstractC1815Rl1.h("Index ", b, " must be in 0..");
                h.append(this.b - 1);
                throw new IndexOutOfBoundsException(h.toString());
            }
            Object[] objArr = this.a;
            Object obj2 = objArr[b];
            if (b != i - 1) {
                AbstractC6140ni.i(objArr, objArr, b, b + 1, i);
            }
            int i2 = this.b - 1;
            this.b = i2;
            objArr[i2] = null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9121zd1) {
            C9121zd1 c9121zd1 = (C9121zd1) obj;
            int i = c9121zd1.b;
            int i2 = this.b;
            if (i == i2) {
                Object[] objArr = this.a;
                Object[] objArr2 = c9121zd1.a;
                C9204zy0 v = BU2.v(0, i2);
                int i3 = v.N;
                int i4 = v.O;
                if (i3 > i4) {
                    return true;
                }
                while (TX2.b(objArr[i3], objArr2[i3])) {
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
        Object[] objArr = this.a;
        int i = this.b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            i2 += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.a;
        int i = this.b;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sb.append((CharSequence) "]");
                break;
            }
            Object obj = objArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
            i2++;
        }
        return sb.toString();
    }
}
