package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class GE0 {
    public final int a;
    public final FE0[] b;
    public final IE0 c;
    public final List d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;

    public GE0(int i, FE0[] fe0Arr, IE0 ie0, List list, boolean z, int i2) {
        this.a = i;
        this.b = fe0Arr;
        this.c = ie0;
        this.d = list;
        this.e = z;
        this.f = i2;
        int i3 = 0;
        for (FE0 fe0 : fe0Arr) {
            i3 = Math.max(i3, fe0.m);
        }
        this.g = i3;
        int i4 = i3 + this.f;
        this.h = i4 >= 0 ? i4 : 0;
    }

    public final FE0[] a(int i, int i2, int i3) {
        FE0[] fe0Arr = this.b;
        int length = fe0Arr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            FE0 fe0 = fe0Arr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((C2430Xj0) this.d.get(i5)).a;
            int i9 = this.c.b[i6];
            int i10 = this.a;
            boolean z = this.e;
            fe0.h(i, i9, i2, i3, z ? i10 : i6, z ? i6 : i10);
            i6 += i8;
            i4++;
            i5 = i7;
        }
        return fe0Arr;
    }
}
