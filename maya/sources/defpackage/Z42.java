package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Z42 implements Iterable, PA0 {
    public static final Z42 R = new Z42(0, 0, 0, null);
    public final long N;
    public final long O;
    public final int P;
    public final int[] Q;

    public Z42(long j, long j2, int i, int[] iArr) {
        this.N = j;
        this.O = j2;
        this.P = i;
        this.Q = iArr;
    }

    public final Z42 d(Z42 z42) {
        Z42 z422;
        int[] iArr;
        Z42 z423 = R;
        if (z42 == z423) {
            return this;
        }
        if (this == z423) {
            return z423;
        }
        int i = z42.P;
        int[] iArr2 = z42.Q;
        long j = z42.O;
        long j2 = z42.N;
        int i2 = this.P;
        if (i == i2 && iArr2 == (iArr = this.Q)) {
            return new Z42(this.N & (~j2), this.O & (~j), i2, iArr);
        }
        if (iArr2 != null) {
            z422 = this;
            for (int i3 : iArr2) {
                z422 = z422.e(i3);
            }
        } else {
            z422 = this;
        }
        int i4 = z42.P;
        if (j != 0) {
            for (int i5 = 0; i5 < 64; i5++) {
                if (((1 << i5) & j) != 0) {
                    z422 = z422.e(i5 + i4);
                }
            }
        }
        if (j2 != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j2) != 0) {
                    z422 = z422.e(i6 + 64 + i4);
                }
            }
        }
        return z422;
    }

    public final Z42 e(int i) {
        int[] iArr;
        int b;
        int i2 = this.P;
        int i3 = i - i2;
        if (i3 >= 0 && i3 < 64) {
            long j = 1 << i3;
            long j2 = this.O;
            if ((j2 & j) != 0) {
                return new Z42(this.N, j2 & (~j), i2, this.Q);
            }
        } else if (i3 >= 64 && i3 < 128) {
            long j3 = 1 << (i3 - 64);
            long j4 = this.N;
            if ((j4 & j3) != 0) {
                return new Z42(j4 & (~j3), this.O, i2, this.Q);
            }
        } else if (i3 < 0 && (iArr = this.Q) != null && (b = AbstractC5467l03.b(i, iArr)) >= 0) {
            int length = iArr.length;
            int i4 = length - 1;
            if (i4 == 0) {
                return new Z42(this.N, this.O, this.P, null);
            }
            int[] iArr2 = new int[i4];
            if (b > 0) {
                AbstractC6140ni.g(0, 0, b, iArr, iArr2);
            }
            if (b < i4) {
                AbstractC6140ni.g(b, b + 1, length, iArr, iArr2);
            }
            return new Z42(this.N, this.O, this.P, iArr2);
        }
        return this;
    }

    public final boolean f(int i) {
        int[] iArr;
        int i2 = i - this.P;
        if (i2 >= 0 && i2 < 64) {
            return ((1 << i2) & this.O) != 0;
        }
        if (i2 >= 64 && i2 < 128) {
            return ((1 << (i2 - 64)) & this.N) != 0;
        }
        if (i2 <= 0 && (iArr = this.Q) != null) {
            return AbstractC5467l03.b(i, iArr) >= 0;
        }
        return false;
    }

    public final Z42 h(Z42 z42) {
        Z42 z422;
        int[] iArr;
        Z42 z423 = z42;
        Z42 z424 = R;
        if (z423 == z424) {
            return this;
        }
        if (this == z424) {
            return z423;
        }
        int i = z423.P;
        long j = this.O;
        long j2 = this.N;
        int[] iArr2 = z423.Q;
        long j3 = z423.O;
        long j4 = z423.N;
        int i2 = this.P;
        if (i == i2 && iArr2 == (iArr = this.Q)) {
            return new Z42(j2 | j4, j | j3, i2, iArr);
        }
        int[] iArr3 = this.Q;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i3 : iArr3) {
                    z423 = z423.i(i3);
                }
            }
            int i4 = this.P;
            if (j != 0) {
                for (int i5 = 0; i5 < 64; i5++) {
                    if (((1 << i5) & j) != 0) {
                        z423 = z423.i(i5 + i4);
                    }
                }
            }
            if (j2 == 0) {
                return z423;
            }
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j2) != 0) {
                    z423 = z423.i(i6 + 64 + i4);
                }
            }
            return z423;
        }
        if (iArr2 != null) {
            z422 = this;
            for (int i7 : iArr2) {
                z422 = z422.i(i7);
            }
        } else {
            z422 = this;
        }
        int i8 = z423.P;
        if (j3 != 0) {
            for (int i9 = 0; i9 < 64; i9++) {
                if (((1 << i9) & j3) != 0) {
                    z422 = z422.i(i9 + i8);
                }
            }
        }
        if (j4 != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j4) != 0) {
                    z422 = z422.i(i10 + 64 + i8);
                }
            }
        }
        return z422;
    }

    public final Z42 i(int i) {
        long j;
        int i2;
        int i3 = this.P;
        int i4 = i - i3;
        long j2 = this.O;
        if (i4 < 0 || i4 >= 64) {
            long j3 = this.N;
            if (i4 < 64 || i4 >= 128) {
                int[] iArr = this.Q;
                if (i4 < 128) {
                    if (iArr == null) {
                        return new Z42(j3, j2, i3, new int[]{i});
                    }
                    int b = AbstractC5467l03.b(i, iArr);
                    if (b < 0) {
                        int i5 = -(b + 1);
                        int length = iArr.length;
                        int[] iArr2 = new int[length + 1];
                        AbstractC6140ni.g(0, 0, i5, iArr, iArr2);
                        AbstractC6140ni.g(i5 + 1, i5, length, iArr, iArr2);
                        iArr2[i5] = i;
                        return new Z42(this.N, this.O, this.P, iArr2);
                    }
                } else if (!f(i)) {
                    int i6 = ((i + 1) / 64) * 64;
                    int i7 = this.P;
                    ArrayList arrayList = null;
                    long j4 = j3;
                    while (true) {
                        if (i7 >= i6) {
                            j = j2;
                            i2 = i7;
                            break;
                        }
                        if (j2 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArr != null) {
                                    for (int i8 : iArr) {
                                        arrayList.add(Integer.valueOf(i8));
                                    }
                                }
                            }
                            for (int i9 = 0; i9 < 64; i9++) {
                                if (((1 << i9) & j2) != 0) {
                                    arrayList.add(Integer.valueOf(i9 + i7));
                                }
                            }
                        }
                        if (j4 == 0) {
                            i2 = i6;
                            j = 0;
                            break;
                        }
                        i7 += 64;
                        j2 = j4;
                        j4 = 0;
                    }
                    if (arrayList != null) {
                        iArr = SK.p0(arrayList);
                    }
                    return new Z42(j4, j, i2, iArr).i(i);
                }
            } else {
                long j5 = 1 << (i4 - 64);
                if ((j3 & j5) == 0) {
                    return new Z42(j3 | j5, j2, i3, this.Q);
                }
            }
        } else {
            long j6 = 1 << i4;
            if ((j2 & j6) == 0) {
                return new Z42(this.N, j2 | j6, i3, this.Q);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return YT1.c(new Y42(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(UK.t(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
