package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class DF0 implements J61 {
    public final EF0 a;
    public int b;
    public boolean c;
    public float d;
    public final float e;
    public final boolean f;
    public final InterfaceC7329sT g;
    public final PW h;
    public final long i;
    public final List j;
    public final int k;
    public final int l;
    public final int m;
    public final EnumC2135Un1 n;
    public final int o;
    public final int p;
    public final /* synthetic */ J61 q;

    public DF0(EF0 ef0, int i, boolean z, float f, J61 j61, float f2, boolean z2, AS as, PW pw, long j, List list, int i2, int i3, int i4, EnumC2135Un1 enumC2135Un1, int i5, int i6) {
        this.a = ef0;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = f2;
        this.f = z2;
        this.g = as;
        this.h = pw;
        this.i = j;
        this.j = list;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = enumC2135Un1;
        this.o = i5;
        this.p = i6;
        this.q = j61;
    }

    @Override // defpackage.J61
    public final int a() {
        return this.q.a();
    }

    @Override // defpackage.J61
    public final int b() {
        return this.q.b();
    }

    @Override // defpackage.J61
    public final Map c() {
        return this.q.c();
    }

    @Override // defpackage.J61
    public final void d() {
        this.q.d();
    }

    @Override // defpackage.J61
    public final InterfaceC0543Ff0 e() {
        return this.q.e();
    }

    public final boolean f(int i, boolean z) {
        EF0 ef0;
        int i2;
        if (this.f) {
            return false;
        }
        List list = this.j;
        if (list.isEmpty() || (ef0 = this.a) == null || (i2 = this.b - i) < 0 || i2 >= ef0.o) {
            return false;
        }
        EF0 ef02 = (EF0) SK.K(list);
        EF0 ef03 = (EF0) SK.S(list);
        ef02.getClass();
        ef03.getClass();
        int i3 = this.l;
        int i4 = this.k;
        if (i < 0) {
            if (Math.min((ef02.m + ef02.o) - i4, (ef03.m + ef03.o) - i3) <= (-i)) {
                return false;
            }
        } else if (Math.min(i4 - ef02.m, i3 - ef03.m) <= i) {
            return false;
        }
        this.b -= i;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            EF0 ef04 = (EF0) list.get(i5);
            ef04.getClass();
            ef04.m += i;
            int[] iArr = ef04.r;
            int length = iArr.length;
            for (int i6 = 0; i6 < length; i6++) {
                boolean z2 = ef04.c;
                if ((z2 && i6 % 2 == 1) || (!z2 && i6 % 2 == 0)) {
                    iArr[i6] = iArr[i6] + i;
                }
            }
            if (z) {
                int size2 = ef04.b.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    ef04.l.a(i7, ef04.j);
                }
            }
        }
        this.d = i;
        if (!this.c && i > 0) {
            this.c = true;
        }
        return true;
    }
}
