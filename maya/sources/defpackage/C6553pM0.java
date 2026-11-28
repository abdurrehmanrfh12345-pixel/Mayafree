package defpackage;

import java.util.Arrays;

/* renamed from: pM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6553pM0 implements Cloneable {
    public /* synthetic */ boolean N;
    public /* synthetic */ long[] O;
    public /* synthetic */ Object[] P;
    public /* synthetic */ int Q;

    public C6553pM0(int i) {
        if (i == 0) {
            this.O = AbstractC3539dJ2.b;
            this.P = AbstractC3539dJ2.c;
            return;
        }
        int i2 = i * 8;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 8;
        this.O = new long[i5];
        this.P = new Object[i5];
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C6553pM0 clone() {
        C6553pM0 c6553pM0 = (C6553pM0) super.clone();
        c6553pM0.O = (long[]) this.O.clone();
        c6553pM0.P = (Object[]) this.P.clone();
        return c6553pM0;
    }

    public final long b(int i) {
        if (!(i >= 0 && i < this.Q)) {
            VX2.c("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.N) {
            int i2 = this.Q;
            long[] jArr = this.O;
            Object[] objArr = this.P;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != AbstractC5297kK2.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.N = false;
            this.Q = i3;
        }
        return this.O[i];
    }

    public final void c(long j, Object obj) {
        int b = AbstractC3539dJ2.b(this.O, this.Q, j);
        if (b >= 0) {
            this.P[b] = obj;
            return;
        }
        int i = ~b;
        int i2 = this.Q;
        Object obj2 = AbstractC5297kK2.a;
        if (i < i2) {
            Object[] objArr = this.P;
            if (objArr[i] == obj2) {
                this.O[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.N) {
            long[] jArr = this.O;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.P;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.N = false;
                this.Q = i3;
                i = ~AbstractC3539dJ2.b(this.O, i3, j);
            }
        }
        int i5 = this.Q;
        if (i5 >= this.O.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            this.O = Arrays.copyOf(this.O, i9);
            this.P = Arrays.copyOf(this.P, i9);
        }
        int i10 = this.Q - i;
        if (i10 != 0) {
            long[] jArr2 = this.O;
            int i11 = i + 1;
            System.arraycopy(jArr2, i, jArr2, i11, i10);
            Object[] objArr3 = this.P;
            AbstractC6140ni.i(objArr3, objArr3, i11, i, this.Q);
        }
        this.O[i] = j;
        this.P[i] = obj;
        this.Q++;
    }

    public final void d(long j) {
        int b = AbstractC3539dJ2.b(this.O, this.Q, j);
        if (b >= 0) {
            Object[] objArr = this.P;
            Object obj = objArr[b];
            Object obj2 = AbstractC5297kK2.a;
            if (obj != obj2) {
                objArr[b] = obj2;
                this.N = true;
            }
        }
    }

    public final int e() {
        if (this.N) {
            int i = this.Q;
            long[] jArr = this.O;
            Object[] objArr = this.P;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != AbstractC5297kK2.a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.N = false;
            this.Q = i2;
        }
        return this.Q;
    }

    public final Object f(int i) {
        if (!(i >= 0 && i < this.Q)) {
            VX2.c("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.N) {
            int i2 = this.Q;
            long[] jArr = this.O;
            Object[] objArr = this.P;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != AbstractC5297kK2.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.N = false;
            this.Q = i3;
        }
        return this.P[i];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.Q * 28);
        sb.append('{');
        int i = this.Q;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(b(i2));
            sb.append('=');
            Object f = f(i2);
            if (f != sb) {
                sb.append(f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ C6553pM0(Object obj) {
        this(10);
    }
}
