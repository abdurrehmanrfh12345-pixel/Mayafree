package androidx.compose.foundation.lazy.layout;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC8232w42;
import defpackage.C0640Gd1;
import defpackage.C1056Kd1;
import defpackage.C2769aF0;
import defpackage.C3270cF0;
import defpackage.C3874ef;
import defpackage.C8356wZ2;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC4273gF0;
import defpackage.InterfaceC4775iF0;
import defpackage.InterfaceC5024jF0;
import defpackage.SK;
import defpackage.TX2;
import defpackage.VN1;
import defpackage.XK;
import defpackage.XN1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class a {
    public final C0640Gd1 a;
    public InterfaceC4273gF0 b;
    public final C1056Kd1 c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final InterfaceC0216Cb1 i;

    public a() {
        long[] jArr = VN1.a;
        this.a = new C0640Gd1();
        int i = XN1.a;
        this.c = new C1056Kd1();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new AbstractC0840Ib1(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement
            public final a b;

            {
                this.b = this;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && TX2.b(this.b, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).b);
            }

            public final int hashCode() {
                return this.b.hashCode();
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, aF0] */
            @Override // defpackage.AbstractC0840Ib1
            public final AbstractC0112Bb1 m() {
                ?? abstractC0112Bb1 = new AbstractC0112Bb1();
                abstractC0112Bb1.a0 = this.b;
                return abstractC0112Bb1;
            }

            @Override // defpackage.AbstractC0840Ib1
            public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
                C2769aF0 c2769aF0 = (C2769aF0) abstractC0112Bb1;
                a aVar = c2769aF0.a0;
                a aVar2 = this.b;
                if (TX2.b(aVar, aVar2) || !c2769aF0.N.Z) {
                    return;
                }
                c2769aF0.a0.e();
                aVar2.getClass();
                c2769aF0.a0 = aVar2;
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.b + ')';
            }
        };
    }

    public static int f(int[] iArr, InterfaceC4775iF0 interfaceC4775iF0) {
        int g = interfaceC4775iF0.g();
        int e = interfaceC4775iF0.e() + g;
        int i = 0;
        while (g < e) {
            int c = interfaceC4775iF0.c() + iArr[g];
            iArr[g] = c;
            i = Math.max(i, c);
            g++;
        }
        return i;
    }

    public final void a(int i, Object obj) {
        AbstractC8232w42.l(this.a.e(obj));
    }

    public final long b() {
        ArrayList arrayList = this.h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        AbstractC8232w42.l(arrayList.get(0));
        throw null;
    }

    public final void c(int i, int i2, ArrayList arrayList, C3874ef c3874ef, InterfaceC5024jF0 interfaceC5024jF0, boolean z, int i3, boolean z2, int i4, int i5) {
        C1056Kd1 c1056Kd1;
        ArrayList arrayList2;
        long[] jArr;
        long[] jArr2;
        InterfaceC4273gF0 interfaceC4273gF0 = this.b;
        this.b = c3874ef;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            InterfaceC4775iF0 interfaceC4775iF0 = (InterfaceC4775iF0) arrayList.get(i6);
            int b = interfaceC4775iF0.b();
            for (int i7 = 0; i7 < b; i7++) {
                interfaceC4775iF0.f(i7);
            }
        }
        C0640Gd1 c0640Gd1 = this.a;
        if (c0640Gd1.e == 0) {
            e();
            return;
        }
        InterfaceC4775iF0 interfaceC4775iF02 = (InterfaceC4775iF0) SK.M(arrayList);
        if (interfaceC4775iF02 != null) {
            interfaceC4775iF02.getIndex();
        }
        boolean z3 = z || !z2;
        Object[] objArr = c0640Gd1.b;
        long[] jArr3 = c0640Gd1.a;
        int length = jArr3.length - 2;
        C1056Kd1 c1056Kd12 = this.c;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j = jArr3[i8];
                c1056Kd1 = c1056Kd12;
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j & 255) < 128) {
                            jArr2 = jArr3;
                            c1056Kd1.a(objArr[(i8 << 3) + i10]);
                        } else {
                            jArr2 = jArr3;
                        }
                        j >>= 8;
                        i10++;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i8 == length) {
                    break;
                }
                i8++;
                c1056Kd12 = c1056Kd1;
                jArr3 = jArr;
            }
        } else {
            c1056Kd1 = c1056Kd12;
        }
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            InterfaceC4775iF0 interfaceC4775iF03 = (InterfaceC4775iF0) arrayList.get(i11);
            c1056Kd1.j(interfaceC4775iF03.getKey());
            int b2 = interfaceC4775iF03.b();
            for (int i12 = 0; i12 < b2; i12++) {
                interfaceC4775iF03.f(i12);
            }
            d(interfaceC4775iF03.getKey());
        }
        int[] iArr = new int[i3];
        for (int i13 = 0; i13 < i3; i13++) {
            iArr[i13] = 0;
        }
        ArrayList arrayList3 = this.e;
        ArrayList arrayList4 = this.d;
        if (z3 && interfaceC4273gF0 != null) {
            if (!arrayList4.isEmpty()) {
                if (arrayList4.size() > 1) {
                    XK.v(arrayList4, new C3270cF0(interfaceC4273gF0, 2));
                }
                if (arrayList4.size() > 0) {
                    InterfaceC4775iF0 interfaceC4775iF04 = (InterfaceC4775iF0) arrayList4.get(0);
                    f(iArr, interfaceC4775iF04);
                    AbstractC8232w42.l(c0640Gd1.e(interfaceC4775iF04.getKey()));
                    interfaceC4775iF04.d(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, i3, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    XK.v(arrayList3, new C3270cF0(interfaceC4273gF0, 0));
                }
                if (arrayList3.size() > 0) {
                    InterfaceC4775iF0 interfaceC4775iF05 = (InterfaceC4775iF0) arrayList3.get(0);
                    f(iArr, interfaceC4775iF05);
                    AbstractC8232w42.l(c0640Gd1.e(interfaceC4775iF05.getKey()));
                    interfaceC4775iF05.d(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, i3, 0);
            }
        }
        Object[] objArr2 = c1056Kd1.b;
        long[] jArr4 = c1056Kd1.a;
        int length2 = jArr4.length - 2;
        ArrayList arrayList5 = this.g;
        ArrayList arrayList6 = this.f;
        if (length2 >= 0) {
            int i14 = length2;
            int i15 = 0;
            while (true) {
                long j2 = jArr4[i15];
                arrayList2 = arrayList3;
                long[] jArr5 = jArr4;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8;
                    int i17 = 8 - ((~(i15 - i14)) >>> 31);
                    long j3 = j2;
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j3 & 255) < 128) {
                            Object obj = objArr2[(i15 << 3) + i18];
                            AbstractC8232w42.l(c0640Gd1.e(obj));
                            c3874ef.a(obj);
                            throw null;
                        }
                        j3 >>= i16;
                        i18++;
                        i16 = 8;
                    }
                    if (i17 != i16) {
                        break;
                    }
                }
                int i19 = i14;
                if (i15 == i19) {
                    break;
                }
                i15++;
                i14 = i19;
                arrayList3 = arrayList2;
                jArr4 = jArr5;
            }
        } else {
            arrayList2 = arrayList3;
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 1) {
                XK.v(arrayList6, new C3270cF0(c3874ef, 3));
            }
            if (arrayList6.size() > 0) {
                InterfaceC4775iF0 interfaceC4775iF06 = (InterfaceC4775iF0) arrayList6.get(0);
                AbstractC8232w42.l(c0640Gd1.e(interfaceC4775iF06.getKey()));
                f(iArr, interfaceC4775iF06);
                if (!z) {
                    throw null;
                }
                ((InterfaceC4775iF0) SK.K(arrayList)).d(0);
                throw null;
            }
            Arrays.fill(iArr, 0, i3, 0);
        }
        if (!arrayList5.isEmpty()) {
            if (arrayList5.size() > 1) {
                XK.v(arrayList5, new C3270cF0(c3874ef, 1));
            }
            if (arrayList5.size() > 0) {
                InterfaceC4775iF0 interfaceC4775iF07 = (InterfaceC4775iF0) arrayList5.get(0);
                AbstractC8232w42.l(c0640Gd1.e(interfaceC4775iF07.getKey()));
                f(iArr, interfaceC4775iF07);
                if (!z) {
                    throw null;
                }
                ((InterfaceC4775iF0) SK.S(arrayList)).d(0);
                throw null;
            }
        }
        Collections.reverse(arrayList6);
        arrayList.addAll(0, arrayList6);
        arrayList.addAll(arrayList5);
        arrayList4.clear();
        arrayList2.clear();
        arrayList6.clear();
        arrayList5.clear();
        c1056Kd1.b();
    }

    public final void d(Object obj) {
    }

    public final void e() {
        C0640Gd1 c0640Gd1 = this.a;
        if (c0640Gd1.e != 0) {
            Object[] objArr = c0640Gd1.c;
            long[] jArr = c0640Gd1.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                AbstractC8232w42.l(objArr[(i << 3) + i3]);
                                throw null;
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            c0640Gd1.a();
        }
        this.b = C8356wZ2.U;
    }
}
