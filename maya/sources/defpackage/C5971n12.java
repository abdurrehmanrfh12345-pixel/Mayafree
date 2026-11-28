package defpackage;

import java.util.ArrayList;

/* renamed from: n12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5971n12 {
    public final C6221o12 a;
    public final int[] b;
    public final int c;
    public final Object[] d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public final C0655Gh0 j;
    public int k;
    public int l;
    public int m;
    public boolean n;

    public C5971n12(C6221o12 c6221o12) {
        this.a = c6221o12;
        this.b = c6221o12.N;
        int i = c6221o12.O;
        this.c = i;
        this.d = c6221o12.P;
        this.e = c6221o12.Q;
        this.h = i;
        this.i = -1;
        this.j = new C0655Gh0(2, false);
    }

    public final C3245c9 a(int i) {
        ArrayList arrayList = this.a.U;
        int w = PZ2.w(i, this.c, arrayList);
        if (w >= 0) {
            return (C3245c9) arrayList.get(w);
        }
        C3245c9 c3245c9 = new C3245c9(i);
        arrayList.add(-(w + 1), c3245c9);
        return c3245c9;
    }

    public final Object b(int i, int[] iArr) {
        int t;
        if (!PZ2.j(i, iArr)) {
            return OO.a;
        }
        int i2 = i * 5;
        if (i2 >= iArr.length) {
            t = iArr.length;
        } else {
            t = PZ2.t(iArr[i2 + 1] >> 29) + iArr[i2 + 4];
        }
        return this.d[t];
    }

    public final void c() {
        int i;
        this.f = true;
        C6221o12 c6221o12 = this.a;
        c6221o12.getClass();
        if (this.a != c6221o12 || (i = c6221o12.R) <= 0) {
            ZE2.c("Unexpected reader close()");
            throw null;
        }
        c6221o12.R = i - 1;
    }

    public final void d() {
        if (this.k == 0) {
            if (!(this.g == this.h)) {
                ZE2.c("endGroup() not called at the end of a group");
                throw null;
            }
            int i = this.i;
            int[] iArr = this.b;
            int o = PZ2.o(i, iArr);
            this.i = o;
            int i2 = this.c;
            this.h = o < 0 ? i2 : PZ2.i(o, iArr) + o;
            int a = this.j.a();
            if (a < 0) {
                this.l = 0;
                this.m = 0;
            } else {
                this.l = a;
                this.m = o >= i2 - 1 ? this.e : PZ2.h(o + 1, iArr);
            }
        }
    }

    public final Object e() {
        int i = this.g;
        if (i < this.h) {
            return b(i, this.b);
        }
        return 0;
    }

    public final int f() {
        int i = this.g;
        if (i >= this.h) {
            return 0;
        }
        return this.b[i * 5];
    }

    public final Object g(int i, int i2) {
        int[] iArr = this.b;
        int p = PZ2.p(i, iArr);
        int i3 = i + 1;
        int i4 = p + i2;
        return i4 < (i3 < this.c ? iArr[(i3 * 5) + 4] : this.e) ? this.d[i4] : OO.a;
    }

    public final Object h() {
        int i;
        if (this.k > 0 || (i = this.l) >= this.m) {
            this.n = false;
            return OO.a;
        }
        this.n = true;
        this.l = i + 1;
        return this.d[i];
    }

    public final Object i(int i) {
        int[] iArr = this.b;
        if (!PZ2.l(i, iArr)) {
            return null;
        }
        if (!PZ2.l(i, iArr)) {
            return OO.a;
        }
        return this.d[iArr[(i * 5) + 4]];
    }

    public final Object j(int i, int[] iArr) {
        if (!PZ2.k(i, iArr)) {
            return null;
        }
        int i2 = i * 5;
        return this.d[PZ2.t(iArr[i2 + 1] >> 30) + iArr[i2 + 4]];
    }

    public final void k(int i) {
        if (!(this.k == 0)) {
            ZE2.c("Cannot reposition while in an empty region");
            throw null;
        }
        this.g = i;
        int[] iArr = this.b;
        int i2 = this.c;
        int o = i < i2 ? PZ2.o(i, iArr) : -1;
        this.i = o;
        if (o < 0) {
            this.h = i2;
        } else {
            this.h = PZ2.i(o, iArr) + o;
        }
        this.l = 0;
        this.m = 0;
    }

    public final int l() {
        if (!(this.k == 0)) {
            ZE2.c("Cannot skip while in an empty region");
            throw null;
        }
        int i = this.g;
        int[] iArr = this.b;
        int n = PZ2.l(i, iArr) ? 1 : PZ2.n(this.g, iArr);
        int i2 = this.g;
        this.g = PZ2.i(i2, iArr) + i2;
        return n;
    }

    public final void m() {
        if (!(this.k == 0)) {
            ZE2.c("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.g = this.h;
        this.l = 0;
        this.m = 0;
    }

    public final void n() {
        if (this.k <= 0) {
            int i = this.i;
            int i2 = this.g;
            int[] iArr = this.b;
            if (!(PZ2.o(i2, iArr) == i)) {
                BT2.f("Invalid slot table detected");
                throw null;
            }
            int i3 = this.l;
            int i4 = this.m;
            C0655Gh0 c0655Gh0 = this.j;
            if (i3 == 0 && i4 == 0) {
                c0655Gh0.b(-1);
            } else {
                c0655Gh0.b(i3);
            }
            this.i = i2;
            this.h = PZ2.i(i2, iArr) + i2;
            int i5 = i2 + 1;
            this.g = i5;
            this.l = PZ2.p(i2, iArr);
            this.m = i2 >= this.c - 1 ? this.e : PZ2.h(i5, iArr);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.g);
        sb.append(", key=");
        sb.append(f());
        sb.append(", parent=");
        sb.append(this.i);
        sb.append(", end=");
        return AbstractC5894mj.l(sb, this.h, ')');
    }
}
