package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class PO {
    public final TO a;
    public C4511hC b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final C0655Gh0 d = new C0655Gh0(2, false);
    public boolean e = true;
    public final C6522pE1 h = new C6522pE1();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public PO(TO to, C4511hC c4511hC) {
        this.a = to;
        this.b = c4511hC;
    }

    public final void a(ArrayList arrayList, C0203By0 c0203By0) {
        C4511hC c4511hC = this.b;
        c4511hC.getClass();
        if (!arrayList.isEmpty()) {
            C8407wm1 c8407wm1 = C8407wm1.c;
            C2906an1 c2906an1 = c4511hC.c;
            c2906an1.i(c8407wm1);
            AbstractC6067nP2.b(c2906an1, 1, arrayList);
            AbstractC6067nP2.b(c2906an1, 0, c0203By0);
            int i = c2906an1.i;
            int i2 = c8407wm1.a;
            int c = C2906an1.c(c2906an1, i2);
            int i3 = c8407wm1.b;
            if (i == c && c2906an1.j == C2906an1.c(c2906an1, i3)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                if (((1 << i5) & c2906an1.i) != 0) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c8407wm1.b(i5));
                    i4++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                if (((1 << i7) & c2906an1.j) != 0) {
                    if (i4 > 0) {
                        sb3.append(", ");
                    }
                    sb3.append(c8407wm1.c(i7));
                    i6++;
                }
            }
            String sb4 = sb3.toString();
            StringBuilder sb5 = new StringBuilder("Error while pushing ");
            sb5.append(c8407wm1);
            sb5.append(". Not all arguments were provided. Missing ");
            sb5.append(i4);
            sb5.append(" int arguments (");
            AbstractC6454oy.h(i6, sb2, ") and ", " object arguments (", sb5);
            AbstractC6454oy.i(sb5, sb4, ").");
            throw null;
        }
    }

    public final void b(AbstractC0220Cc1 abstractC0220Cc1, VO vo, AbstractC0324Dc1 abstractC0324Dc1, AbstractC0324Dc1 abstractC0324Dc12) {
        C4511hC c4511hC = this.b;
        c4511hC.getClass();
        C8657xm1 c8657xm1 = C8657xm1.c;
        C2906an1 c2906an1 = c4511hC.c;
        c2906an1.i(c8657xm1);
        AbstractC6067nP2.b(c2906an1, 0, abstractC0220Cc1);
        AbstractC6067nP2.b(c2906an1, 1, vo);
        AbstractC6067nP2.b(c2906an1, 3, abstractC0324Dc12);
        AbstractC6067nP2.b(c2906an1, 2, abstractC0324Dc1);
        int i = c2906an1.i;
        int i2 = c8657xm1.a;
        int c = C2906an1.c(c2906an1, i2);
        int i3 = c8657xm1.b;
        if (i == c && c2906an1.j == C2906an1.c(c2906an1, i3)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            if (((1 << i5) & c2906an1.i) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(c8657xm1.b(i5));
                i4++;
            }
        }
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            if (((1 << i7) & c2906an1.j) != 0) {
                if (i4 > 0) {
                    sb3.append(", ");
                }
                sb3.append(c8657xm1.c(i7));
                i6++;
            }
        }
        String sb4 = sb3.toString();
        StringBuilder sb5 = new StringBuilder("Error while pushing ");
        sb5.append(c8657xm1);
        sb5.append(". Not all arguments were provided. Missing ");
        sb5.append(i4);
        sb5.append(" int arguments (");
        AbstractC6454oy.h(i6, sb2, ") and ", " object arguments (", sb5);
        AbstractC6454oy.i(sb5, sb4, ").");
        throw null;
    }

    public final void c(C0203By0 c0203By0, C3245c9 c3245c9) {
        f();
        C4511hC c4511hC = this.b;
        c4511hC.getClass();
        C9157zm1 c9157zm1 = C9157zm1.c;
        C2906an1 c2906an1 = c4511hC.c;
        c2906an1.i(c9157zm1);
        AbstractC6067nP2.b(c2906an1, 0, c0203By0);
        AbstractC6067nP2.b(c2906an1, 1, c3245c9);
        int i = c2906an1.i;
        int i2 = c9157zm1.a;
        int c = C2906an1.c(c2906an1, i2);
        int i3 = c9157zm1.b;
        if (i == c && c2906an1.j == C2906an1.c(c2906an1, i3)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            if (((1 << i5) & c2906an1.i) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(c9157zm1.b(i5));
                i4++;
            }
        }
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            if (((1 << i7) & c2906an1.j) != 0) {
                if (i4 > 0) {
                    sb3.append(", ");
                }
                sb3.append(c9157zm1.c(i7));
                i6++;
            }
        }
        String sb4 = sb3.toString();
        StringBuilder sb5 = new StringBuilder("Error while pushing ");
        sb5.append(c9157zm1);
        sb5.append(". Not all arguments were provided. Missing ");
        sb5.append(i4);
        sb5.append(" int arguments (");
        AbstractC6454oy.h(i6, sb2, ") and ", " object arguments (", sb5);
        AbstractC6454oy.i(sb5, sb4, ").");
        throw null;
    }

    public final void d(C4511hC c4511hC, C0203By0 c0203By0) {
        C4511hC c4511hC2 = this.b;
        c4511hC2.getClass();
        if (c4511hC.c.g()) {
            C8157vm1 c8157vm1 = C8157vm1.c;
            C2906an1 c2906an1 = c4511hC2.c;
            c2906an1.i(c8157vm1);
            AbstractC6067nP2.b(c2906an1, 0, c4511hC);
            AbstractC6067nP2.b(c2906an1, 1, c0203By0);
            int i = c2906an1.i;
            int i2 = c8157vm1.a;
            int c = C2906an1.c(c2906an1, i2);
            int i3 = c8157vm1.b;
            if (i == c && c2906an1.j == C2906an1.c(c2906an1, i3)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                if (((1 << i5) & c2906an1.i) != 0) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c8157vm1.b(i5));
                    i4++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                if (((1 << i7) & c2906an1.j) != 0) {
                    if (i4 > 0) {
                        sb3.append(", ");
                    }
                    sb3.append(c8157vm1.c(i7));
                    i6++;
                }
            }
            String sb4 = sb3.toString();
            StringBuilder sb5 = new StringBuilder("Error while pushing ");
            sb5.append(c8157vm1);
            sb5.append(". Not all arguments were provided. Missing ");
            sb5.append(i4);
            sb5.append(" int arguments (");
            AbstractC6454oy.h(i6, sb2, ") and ", " object arguments (", sb5);
            AbstractC6454oy.i(sb5, sb4, ").");
            throw null;
        }
    }

    public final void e() {
        g();
        C6522pE1 c6522pE1 = this.h;
        if (!(!c6522pE1.N.isEmpty())) {
            this.g++;
        } else {
            c6522pE1.N.remove(r0.size() - 1);
        }
    }

    public final void f() {
        int i = this.g;
        int i2 = 0;
        int i3 = 1;
        if (i > 0) {
            C4511hC c4511hC = this.b;
            c4511hC.getClass();
            C2443Xm1 c2443Xm1 = C2443Xm1.c;
            C2906an1 c2906an1 = c4511hC.c;
            c2906an1.i(c2443Xm1);
            AbstractC6067nP2.a(c2906an1, 0, i);
            int i4 = c2906an1.i;
            int i5 = c2443Xm1.a;
            int c = C2906an1.c(c2906an1, i5);
            int i6 = c2443Xm1.b;
            if (i4 != c || c2906an1.j != C2906an1.c(c2906an1, i6)) {
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                while (i7 < i5) {
                    if (((i3 << i7) & c2906an1.i) != 0) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c2443Xm1.b(i7));
                        i2++;
                    }
                    i7++;
                    i3 = 1;
                }
                String sb2 = sb.toString();
                StringBuilder sb3 = new StringBuilder();
                int i8 = 0;
                int i9 = 0;
                while (i8 < i6) {
                    int i10 = i6;
                    if (((1 << i8) & c2906an1.j) != 0) {
                        if (i2 > 0) {
                            sb3.append(", ");
                        }
                        sb3.append(c2443Xm1.c(i8));
                        i9++;
                    }
                    i8++;
                    i6 = i10;
                }
                String sb4 = sb3.toString();
                StringBuilder sb5 = new StringBuilder("Error while pushing ");
                sb5.append(c2443Xm1);
                sb5.append(". Not all arguments were provided. Missing ");
                sb5.append(i2);
                sb5.append(" int arguments (");
                AbstractC6454oy.h(i9, sb2, ") and ", " object arguments (", sb5);
                AbstractC6454oy.i(sb5, sb4, ").");
                throw null;
            }
            this.g = 0;
        }
        C6522pE1 c6522pE1 = this.h;
        if (!c6522pE1.N.isEmpty()) {
            C4511hC c4511hC2 = this.b;
            ArrayList arrayList = c6522pE1.N;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i11 = 0; i11 < size; i11++) {
                objArr[i11] = arrayList.get(i11);
            }
            c4511hC2.getClass();
            if (!(size == 0)) {
                C0052Am1 c0052Am1 = C0052Am1.c;
                C2906an1 c2906an12 = c4511hC2.c;
                c2906an12.i(c0052Am1);
                AbstractC6067nP2.b(c2906an12, 0, objArr);
                int i12 = c2906an12.i;
                int i13 = c0052Am1.a;
                int c2 = C2906an1.c(c2906an12, i13);
                int i14 = c0052Am1.b;
                if (i12 != c2 || c2906an12.j != C2906an1.c(c2906an12, i14)) {
                    StringBuilder sb6 = new StringBuilder();
                    int i15 = 0;
                    for (int i16 = 0; i16 < i13; i16++) {
                        if (((1 << i16) & c2906an12.i) != 0) {
                            if (i15 > 0) {
                                sb6.append(", ");
                            }
                            sb6.append(c0052Am1.b(i16));
                            i15++;
                        }
                    }
                    String sb7 = sb6.toString();
                    StringBuilder sb8 = new StringBuilder();
                    int i17 = 0;
                    for (int i18 = 0; i18 < i14; i18++) {
                        if (((1 << i18) & c2906an12.j) != 0) {
                            if (i15 > 0) {
                                sb8.append(", ");
                            }
                            sb8.append(c0052Am1.c(i18));
                            i17++;
                        }
                    }
                    String sb9 = sb8.toString();
                    StringBuilder sb10 = new StringBuilder("Error while pushing ");
                    sb10.append(c0052Am1);
                    sb10.append(". Not all arguments were provided. Missing ");
                    sb10.append(i15);
                    sb10.append(" int arguments (");
                    AbstractC6454oy.h(i17, sb7, ") and ", " object arguments (", sb10);
                    AbstractC6454oy.i(sb10, sb9, ").");
                    throw null;
                }
            }
            arrayList.clear();
        }
    }

    public final void g() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            int i3 = 1;
            if (i2 >= 0) {
                f();
                C4511hC c4511hC = this.b;
                c4511hC.getClass();
                C1403Nm1 c1403Nm1 = C1403Nm1.c;
                C2906an1 c2906an1 = c4511hC.c;
                c2906an1.i(c1403Nm1);
                AbstractC6067nP2.a(c2906an1, 0, i2);
                AbstractC6067nP2.a(c2906an1, 1, i);
                int i4 = c2906an1.i;
                int i5 = c1403Nm1.a;
                int c = C2906an1.c(c2906an1, i5);
                int i6 = c1403Nm1.b;
                if (i4 != c || c2906an1.j != C2906an1.c(c2906an1, i6)) {
                    StringBuilder sb = new StringBuilder();
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < i5) {
                        if (((i3 << i7) & c2906an1.i) != 0) {
                            if (i8 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c1403Nm1.b(i7));
                            i8++;
                        }
                        i7++;
                        i3 = 1;
                    }
                    String sb2 = sb.toString();
                    StringBuilder sb3 = new StringBuilder();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < i6) {
                        int i11 = i6;
                        if (((1 << i9) & c2906an1.j) != 0) {
                            if (i8 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(c1403Nm1.c(i9));
                            i10++;
                        }
                        i9++;
                        i6 = i11;
                    }
                    String sb4 = sb3.toString();
                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                    sb5.append(c1403Nm1);
                    sb5.append(". Not all arguments were provided. Missing ");
                    sb5.append(i8);
                    sb5.append(" int arguments (");
                    AbstractC6454oy.h(i10, sb2, ") and ", " object arguments (", sb5);
                    AbstractC6454oy.i(sb5, sb4, ").");
                    throw null;
                }
                this.i = -1;
            } else {
                int i12 = this.k;
                int i13 = this.j;
                f();
                C4511hC c4511hC2 = this.b;
                c4511hC2.getClass();
                C1092Km1 c1092Km1 = C1092Km1.c;
                C2906an1 c2906an12 = c4511hC2.c;
                c2906an12.i(c1092Km1);
                AbstractC6067nP2.a(c2906an12, 1, i12);
                AbstractC6067nP2.a(c2906an12, 0, i13);
                AbstractC6067nP2.a(c2906an12, 2, i);
                int i14 = c2906an12.i;
                int i15 = c1092Km1.a;
                int c2 = C2906an1.c(c2906an12, i15);
                int i16 = c1092Km1.b;
                if (i14 != c2 || c2906an12.j != C2906an1.c(c2906an12, i16)) {
                    StringBuilder sb6 = new StringBuilder();
                    int i17 = 0;
                    for (int i18 = 0; i18 < i15; i18++) {
                        if (((1 << i18) & c2906an12.i) != 0) {
                            if (i17 > 0) {
                                sb6.append(", ");
                            }
                            sb6.append(c1092Km1.b(i18));
                            i17++;
                        }
                    }
                    String sb7 = sb6.toString();
                    StringBuilder sb8 = new StringBuilder();
                    int i19 = 0;
                    for (int i20 = 0; i20 < i16; i20++) {
                        if (((1 << i20) & c2906an12.j) != 0) {
                            if (i17 > 0) {
                                sb8.append(", ");
                            }
                            sb8.append(c1092Km1.c(i20));
                            i19++;
                        }
                    }
                    String sb9 = sb8.toString();
                    StringBuilder sb10 = new StringBuilder("Error while pushing ");
                    sb10.append(c1092Km1);
                    sb10.append(". Not all arguments were provided. Missing ");
                    sb10.append(i17);
                    sb10.append(" int arguments (");
                    AbstractC6454oy.h(i19, sb7, ") and ", " object arguments (", sb10);
                    AbstractC6454oy.i(sb10, sb9, ").");
                    throw null;
                }
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void h(boolean z) {
        TO to = this.a;
        int i = z ? to.F.i : to.F.g;
        int i2 = i - this.f;
        if (!(i2 >= 0)) {
            ZE2.c("Tried to seek backward");
            throw null;
        }
        if (i2 > 0) {
            C4511hC c4511hC = this.b;
            c4511hC.getClass();
            C7657tm1 c7657tm1 = C7657tm1.c;
            C2906an1 c2906an1 = c4511hC.c;
            c2906an1.i(c7657tm1);
            AbstractC6067nP2.a(c2906an1, 0, i2);
            int i3 = c2906an1.i;
            int i4 = c7657tm1.a;
            int c = C2906an1.c(c2906an1, i4);
            int i5 = c7657tm1.b;
            if (i3 == c && c2906an1.j == C2906an1.c(c2906an1, i5)) {
                this.f = i;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                if (((1 << i7) & c2906an1.i) != 0) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c7657tm1.b(i7));
                    i6++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                if (((1 << i9) & c2906an1.j) != 0) {
                    if (i6 > 0) {
                        sb3.append(", ");
                    }
                    sb3.append(c7657tm1.c(i9));
                    i8++;
                }
            }
            String sb4 = sb3.toString();
            StringBuilder sb5 = new StringBuilder("Error while pushing ");
            sb5.append(c7657tm1);
            sb5.append(". Not all arguments were provided. Missing ");
            sb5.append(i6);
            sb5.append(" int arguments (");
            AbstractC6454oy.h(i8, sb2, ") and ", " object arguments (", sb5);
            AbstractC6454oy.i(sb5, sb4, ").");
            throw null;
        }
    }

    public final void i(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                ZE2.c("Invalid remove index " + i);
                throw null;
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            g();
            this.i = i;
            this.l = i2;
        }
    }
}
