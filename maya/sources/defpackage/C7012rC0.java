package defpackage;

import java.util.Arrays;

/* renamed from: rC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7012rC0 implements S10 {
    public final C8155vm a;

    public C7012rC0(C8155vm c8155vm) {
        this.a = c8155vm;
    }

    @Override // defpackage.S10, defpackage.InterfaceC6370od
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final C1017Jt2 a(C0897Ip2 c0897Ip2) {
        int[] iArr;
        Object[] objArr;
        int[] iArr2;
        Object[] objArr2;
        int i;
        C8155vm c8155vm = this.a;
        C6372od1 c6372od1 = new C6372od1(((C6622pd1) c8155vm.b).e + 2);
        C6622pd1 c6622pd1 = (C6622pd1) c8155vm.b;
        C6622pd1 c6622pd12 = new C6622pd1(c6622pd1.e);
        int[] iArr3 = c6622pd1.b;
        Object[] objArr3 = c6622pd1.c;
        long[] jArr = c6622pd1.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr3[i6];
                            C6763qC0 c6763qC0 = (C6763qC0) objArr3[i6];
                            c6372od1.a(i7);
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            c6622pd12.i(i7, new C0913It2((AbstractC7869ud) c0897Ip2.a.l(c6763qC0.a), c6763qC0.b, c6763qC0.c));
                            i = 8;
                        } else {
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                        iArr3 = iArr2;
                        objArr3 = objArr2;
                    }
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    iArr = iArr3;
                    objArr = objArr3;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                iArr3 = iArr;
                objArr3 = objArr;
            }
        }
        if (!c6622pd1.b(0)) {
            int i8 = c6372od1.b;
            if (i8 < 0) {
                throw new IndexOutOfBoundsException("Index 0 must be in 0.." + c6372od1.b);
            }
            c6372od1.b(i8 + 1);
            int[] iArr4 = c6372od1.a;
            int i9 = c6372od1.b;
            if (i9 != 0) {
                AbstractC6140ni.g(1, 0, i9, iArr4, iArr4);
            }
            iArr4[0] = 0;
            c6372od1.b++;
        }
        if (!c6622pd1.b(c8155vm.a)) {
            c6372od1.a(c8155vm.a);
        }
        int i10 = c6372od1.b;
        if (i10 != 0) {
            Arrays.sort(c6372od1.a, 0, i10);
        }
        return new C1017Jt2(c6372od1, c6622pd12, c8155vm.a, AbstractC5473l20.d);
    }
}
