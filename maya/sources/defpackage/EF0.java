package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.List;

/* loaded from: classes.dex */
public final class EF0 implements InterfaceC4775iF0 {
    public final int a;
    public final List b;
    public final boolean c;
    public final O8 d;
    public final C2553Yo e;
    public final HD0 f;
    public final boolean g;
    public final int h;
    public final long i;
    public final Object j;
    public final Object k;
    public final a l;
    public int m;
    public final int n;
    public final int o;
    public final int p;
    public int q = Integer.MIN_VALUE;
    public final int[] r;

    public EF0(int i, List list, boolean z, O8 o8, C2553Yo c2553Yo, HD0 hd0, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, a aVar, long j2) {
        this.a = i;
        this.b = list;
        this.c = z;
        this.d = o8;
        this.e = c2553Yo;
        this.f = hd0;
        this.g = z2;
        this.h = i4;
        this.i = j;
        this.j = obj;
        this.k = obj2;
        this.l = aVar;
        int size = list.size();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) list.get(i7);
            boolean z3 = this.c;
            i5 += z3 ? abstractC8693xv1.O : abstractC8693xv1.N;
            i6 = Math.max(i6, !z3 ? abstractC8693xv1.O : abstractC8693xv1.N);
        }
        this.n = i5;
        int i8 = i5 + this.h;
        this.o = i8 >= 0 ? i8 : 0;
        this.p = i6;
        this.r = new int[this.b.size() * 2];
    }

    public final void a(AbstractC8443wv1 abstractC8443wv1) {
        if (this.q == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first".toString());
        }
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) list.get(i);
            boolean z = this.c;
            if (z) {
                int i2 = abstractC8693xv1.O;
            } else {
                int i3 = abstractC8693xv1.N;
            }
            long d = d(i);
            this.l.a(i, this.j);
            if (this.g) {
                d = MX2.a(z ? (int) (d >> 32) : (this.q - ((int) (d >> 32))) - (z ? abstractC8693xv1.O : abstractC8693xv1.N), z ? (this.q - ((int) (d & 4294967295L))) - (z ? abstractC8693xv1.O : abstractC8693xv1.N) : (int) (d & 4294967295L));
            }
            long c = C8454wy0.c(d, this.i);
            if (z) {
                AbstractC8443wv1.j(abstractC8443wv1, abstractC8693xv1, c);
            } else {
                AbstractC8443wv1.h(abstractC8443wv1, abstractC8693xv1, c);
            }
        }
    }

    @Override // defpackage.InterfaceC4775iF0
    public final int b() {
        return this.b.size();
    }

    @Override // defpackage.InterfaceC4775iF0
    public final int c() {
        return this.o;
    }

    @Override // defpackage.InterfaceC4775iF0
    public final long d(int i) {
        int i2 = i * 2;
        int[] iArr = this.r;
        return MX2.a(iArr[i2], iArr[i2 + 1]);
    }

    @Override // defpackage.InterfaceC4775iF0
    public final int e() {
        return 1;
    }

    @Override // defpackage.InterfaceC4775iF0
    public final Object f(int i) {
        return ((AbstractC8693xv1) this.b.get(i)).i();
    }

    @Override // defpackage.InterfaceC4775iF0
    public final int g() {
        return 0;
    }

    @Override // defpackage.InterfaceC4775iF0
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.InterfaceC4775iF0
    public final Object getKey() {
        return this.j;
    }

    public final void h(int i, int i2, int i3) {
        int i4;
        this.m = i;
        boolean z = this.c;
        this.q = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.r;
            if (z) {
                O8 o8 = this.d;
                if (o8 == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true".toString());
                }
                iArr[i6] = o8.a(abstractC8693xv1.N, i2, this.f);
                iArr[i6 + 1] = i;
                i4 = abstractC8693xv1.O;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                C2553Yo c2553Yo = this.e;
                if (c2553Yo == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false".toString());
                }
                iArr[i7] = c2553Yo.a(abstractC8693xv1.O, i3);
                i4 = abstractC8693xv1.N;
            }
            i += i4;
        }
    }
}
