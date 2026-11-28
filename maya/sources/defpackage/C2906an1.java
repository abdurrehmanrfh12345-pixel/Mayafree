package defpackage;

import java.util.Arrays;

/* renamed from: an1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2906an1 extends AbstractC6817qP2 {
    public int d;
    public int f;
    public int h;
    public int i;
    public int j;
    public AbstractC2651Zm1[] c = new AbstractC2651Zm1[16];
    public int[] e = new int[16];
    public Object[] g = new Object[16];

    public static final int c(C2906an1 c2906an1, int i) {
        c2906an1.getClass();
        if (i == 0) {
            return 0;
        }
        return (-1) >>> (32 - i);
    }

    public final void d() {
        this.d = 0;
        this.f = 0;
        Arrays.fill(this.g, 0, this.h, (Object) null);
        this.h = 0;
    }

    public final void e(InterfaceC1693Qh interfaceC1693Qh, C6721q12 c6721q12, XO xo) {
        int i;
        int i2;
        if (g()) {
            NK nk = new NK(this);
            do {
                C2906an1 c2906an1 = (C2906an1) nk.e;
                c2906an1.c[nk.b].a(nk, interfaceC1693Qh, c6721q12, xo);
                int i3 = nk.b;
                i = c2906an1.d;
                if (i3 >= i) {
                    break;
                }
                AbstractC2651Zm1 abstractC2651Zm1 = c2906an1.c[i3];
                nk.c += abstractC2651Zm1.a;
                nk.d += abstractC2651Zm1.b;
                i2 = i3 + 1;
                nk.b = i2;
            } while (i2 < i);
        }
        d();
    }

    public final boolean f() {
        return this.d == 0;
    }

    public final boolean g() {
        return this.d != 0;
    }

    public final void h(AbstractC2651Zm1 abstractC2651Zm1) {
        int i = abstractC2651Zm1.a;
        int i2 = abstractC2651Zm1.b;
        if (i == 0 && i2 == 0) {
            i(abstractC2651Zm1);
            return;
        }
        BT2.f("Cannot push " + abstractC2651Zm1 + " without arguments because it expects " + i + " ints and " + i2 + " objects.");
        throw null;
    }

    public final void i(AbstractC2651Zm1 abstractC2651Zm1) {
        this.i = 0;
        this.j = 0;
        int i = this.d;
        AbstractC2651Zm1[] abstractC2651Zm1Arr = this.c;
        if (i == abstractC2651Zm1Arr.length) {
            this.c = (AbstractC2651Zm1[]) Arrays.copyOf(abstractC2651Zm1Arr, i + (i > 1024 ? 1024 : i));
        }
        int i2 = this.f + abstractC2651Zm1.a;
        int[] iArr = this.e;
        int length = iArr.length;
        if (i2 > length) {
            int i3 = length + (length > 1024 ? 1024 : length);
            if (i3 >= i2) {
                i2 = i3;
            }
            this.e = Arrays.copyOf(iArr, i2);
        }
        int i4 = this.h;
        int i5 = abstractC2651Zm1.b;
        int i6 = i4 + i5;
        Object[] objArr = this.g;
        int length2 = objArr.length;
        if (i6 > length2) {
            int i7 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i7 >= i6) {
                i6 = i7;
            }
            this.g = Arrays.copyOf(objArr, i6);
        }
        AbstractC2651Zm1[] abstractC2651Zm1Arr2 = this.c;
        int i8 = this.d;
        this.d = i8 + 1;
        abstractC2651Zm1Arr2[i8] = abstractC2651Zm1;
        this.f += abstractC2651Zm1.a;
        this.h += i5;
    }
}
