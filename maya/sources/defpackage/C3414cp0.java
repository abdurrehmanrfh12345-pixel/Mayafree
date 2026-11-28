package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: cp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3414cp0 {
    public final C1945Ss b;
    public boolean d;
    public int h;
    public int i;
    public final boolean a = true;
    public int c = Reader.READ_DONE;
    public int e = 4096;
    public C0571Fm0[] f = new C0571Fm0[8];
    public int g = 7;

    public C3414cp0(C1945Ss c1945Ss) {
        this.b = c1945Ss;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.f.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.g;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.f[length].c;
                i -= i4;
                this.i -= i4;
                this.h--;
                i3++;
                length--;
            }
            C0571Fm0[] c0571Fm0Arr = this.f;
            int i5 = i2 + 1;
            System.arraycopy(c0571Fm0Arr, i5, c0571Fm0Arr, i5 + i3, this.h);
            C0571Fm0[] c0571Fm0Arr2 = this.f;
            int i6 = this.g + 1;
            Arrays.fill(c0571Fm0Arr2, i6, i6 + i3, (Object) null);
            this.g += i3;
        }
    }

    public final void b(C0571Fm0 c0571Fm0) {
        int i = this.e;
        int i2 = c0571Fm0.c;
        if (i2 > i) {
            AbstractC6140ni.t(this.f, null);
            this.g = this.f.length - 1;
            this.h = 0;
            this.i = 0;
            return;
        }
        a((this.i + i2) - i);
        int i3 = this.h + 1;
        C0571Fm0[] c0571Fm0Arr = this.f;
        if (i3 > c0571Fm0Arr.length) {
            C0571Fm0[] c0571Fm0Arr2 = new C0571Fm0[c0571Fm0Arr.length * 2];
            System.arraycopy(c0571Fm0Arr, 0, c0571Fm0Arr2, c0571Fm0Arr.length, c0571Fm0Arr.length);
            this.g = this.f.length - 1;
            this.f = c0571Fm0Arr2;
        }
        int i4 = this.g;
        this.g = i4 - 1;
        this.f[i4] = c0571Fm0;
        this.h++;
        this.i += i2;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [Ss, java.lang.Object] */
    public final void c(C2677Zt c2677Zt) {
        boolean z = this.a;
        C1945Ss c1945Ss = this.b;
        if (z) {
            int[] iArr = AbstractC1107Kq0.a;
            int d = c2677Zt.d();
            long j = 0;
            for (int i = 0; i < d; i++) {
                byte i2 = c2677Zt.i(i);
                byte[] bArr = AbstractC1013Js2.a;
                j += AbstractC1107Kq0.b[i2 & 255];
            }
            if (((int) ((j + 7) >> 3)) < c2677Zt.d()) {
                ?? obj = new Object();
                int[] iArr2 = AbstractC1107Kq0.a;
                int d2 = c2677Zt.d();
                long j2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < d2; i4++) {
                    byte i5 = c2677Zt.i(i4);
                    byte[] bArr2 = AbstractC1013Js2.a;
                    int i6 = i5 & 255;
                    int i7 = AbstractC1107Kq0.a[i6];
                    byte b = AbstractC1107Kq0.b[i6];
                    j2 = (j2 << b) | i7;
                    i3 += b;
                    while (i3 >= 8) {
                        i3 -= 8;
                        obj.f0((int) (j2 >> i3));
                    }
                }
                if (i3 > 0) {
                    obj.f0((int) ((255 >>> i3) | (j2 << (8 - i3))));
                }
                C2677Zt o = obj.o(obj.O);
                e(o.d(), 127, 128);
                c1945Ss.getClass();
                o.q(c1945Ss, o.d());
                return;
            }
        }
        e(c2677Zt.d(), 127, 0);
        c1945Ss.getClass();
        c2677Zt.q(c1945Ss, c2677Zt.d());
    }

    public final void d(ArrayList arrayList) {
        int i;
        int i2;
        if (this.d) {
            int i3 = this.c;
            if (i3 < this.e) {
                e(i3, 31, 32);
            }
            this.d = false;
            this.c = Reader.READ_DONE;
            e(this.e, 31, 32);
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            C0571Fm0 c0571Fm0 = (C0571Fm0) arrayList.get(i4);
            C2677Zt o = c0571Fm0.a.o();
            Integer num = (Integer) AbstractC3664dp0.b.get(o);
            C2677Zt c2677Zt = c0571Fm0.b;
            if (num != null) {
                int intValue = num.intValue();
                i2 = intValue + 1;
                if (2 <= i2 && i2 < 8) {
                    C0571Fm0[] c0571Fm0Arr = AbstractC3664dp0.a;
                    if (TX2.b(c0571Fm0Arr[intValue].b, c2677Zt)) {
                        i = i2;
                    } else if (TX2.b(c0571Fm0Arr[i2].b, c2677Zt)) {
                        i2 = intValue + 2;
                        i = i2;
                    }
                }
                i = i2;
                i2 = -1;
            } else {
                i = -1;
                i2 = -1;
            }
            if (i2 == -1) {
                int i5 = this.g + 1;
                int length = this.f.length;
                while (true) {
                    if (i5 >= length) {
                        break;
                    }
                    if (TX2.b(this.f[i5].a, o)) {
                        if (TX2.b(this.f[i5].b, c2677Zt)) {
                            i2 = AbstractC3664dp0.a.length + (i5 - this.g);
                            break;
                        } else if (i == -1) {
                            i = (i5 - this.g) + AbstractC3664dp0.a.length;
                        }
                    }
                    i5++;
                }
            }
            if (i2 != -1) {
                e(i2, 127, 128);
            } else if (i == -1) {
                this.b.f0(64);
                c(o);
                c(c2677Zt);
                b(c0571Fm0);
            } else {
                C2677Zt c2677Zt2 = C0571Fm0.d;
                o.getClass();
                if (!o.k(0, c2677Zt2, c2677Zt2.d()) || TX2.b(C0571Fm0.i, o)) {
                    e(i, 63, 64);
                    c(c2677Zt);
                    b(c0571Fm0);
                } else {
                    e(i, 15, 0);
                    c(c2677Zt);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        C1945Ss c1945Ss = this.b;
        if (i < i2) {
            c1945Ss.f0(i | i3);
            return;
        }
        c1945Ss.f0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            c1945Ss.f0(128 | (i4 & 127));
            i4 >>>= 7;
        }
        c1945Ss.f0(i4);
    }
}
