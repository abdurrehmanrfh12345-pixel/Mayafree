package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.List;

/* loaded from: classes.dex */
public final class FE0 implements InterfaceC4775iF0 {
    public final int a;
    public final Object b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final HD0 f;
    public final List g;
    public final long h;
    public final Object i;
    public final a j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public int o = Integer.MIN_VALUE;
    public final long p;
    public long q;
    public int r;
    public int s;

    public FE0(int i, Object obj, boolean z, int i2, int i3, boolean z2, HD0 hd0, int i4, int i5, List list, long j, Object obj2, a aVar, long j2, int i6, int i7) {
        this.a = i;
        this.b = obj;
        this.c = z;
        this.d = i2;
        this.e = z2;
        this.f = hd0;
        this.g = list;
        this.h = j;
        this.i = obj2;
        this.j = aVar;
        this.k = i6;
        this.l = i7;
        int size = list.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) list.get(i9);
            i8 = Math.max(i8, this.c ? abstractC8693xv1.O : abstractC8693xv1.N);
        }
        this.m = i8;
        int i10 = i8 + i3;
        this.n = i10 >= 0 ? i10 : 0;
        this.p = this.c ? OX2.a(this.d, i8) : OX2.a(i8, this.d);
        this.q = 0L;
        this.r = -1;
        this.s = -1;
    }

    public final void a(int i, int i2, int i3, int i4) {
        h(i, i2, i3, i4, -1, -1);
    }

    @Override // defpackage.InterfaceC4775iF0
    public final int b() {
        return this.g.size();
    }

    @Override // defpackage.InterfaceC4775iF0
    public final int c() {
        return this.n;
    }

    @Override // defpackage.InterfaceC4775iF0
    public final long d(int i) {
        return this.q;
    }

    @Override // defpackage.InterfaceC4775iF0
    public final int e() {
        return this.l;
    }

    @Override // defpackage.InterfaceC4775iF0
    public final Object f(int i) {
        return ((AbstractC8693xv1) this.g.get(i)).i();
    }

    @Override // defpackage.InterfaceC4775iF0
    public final int g() {
        return this.k;
    }

    @Override // defpackage.InterfaceC4775iF0
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.InterfaceC4775iF0
    public final Object getKey() {
        return this.b;
    }

    public final void h(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean z = this.c;
        this.o = z ? i4 : i3;
        if (!z) {
            i3 = i4;
        }
        if (z) {
            if (this.f == HD0.O) {
                i2 = (i3 - i2) - this.d;
            }
        }
        this.q = z ? MX2.a(i2, i) : MX2.a(i, i2);
        this.r = i5;
        this.s = i6;
    }
}
