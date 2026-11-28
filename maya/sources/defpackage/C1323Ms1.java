package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Ms1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1323Ms1 {
    public final List a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final C6622pd1 e;
    public final C0021Ae2 f;

    public C1323Ms1(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
        if (!(i >= 0)) {
            BT2.f("Invalid start index");
            throw null;
        }
        this.d = new ArrayList();
        C6622pd1 c6622pd1 = new C6622pd1();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            CB0 cb0 = (CB0) this.a.get(i3);
            int i4 = cb0.c;
            int i5 = cb0.d;
            c6622pd1.i(i4, new C3394ck0(i3, i2, i5));
            i2 += i5;
        }
        this.e = c6622pd1;
        this.f = new C0021Ae2(new C7450sx0(this, 23));
    }

    public final boolean a(int i, int i2) {
        int i3;
        C6622pd1 c6622pd1 = this.e;
        C3394ck0 c3394ck0 = (C3394ck0) c6622pd1.f(i);
        if (c3394ck0 == null) {
            return false;
        }
        int i4 = c3394ck0.b;
        int i5 = i2 - c3394ck0.c;
        c3394ck0.c = i2;
        if (i5 == 0) {
            return true;
        }
        Object[] objArr = c6622pd1.c;
        long[] jArr = c6622pd1.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i6 = 0;
        while (true) {
            long j = jArr[i6];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j) < 128) {
                        C3394ck0 c3394ck02 = (C3394ck0) objArr[(i6 << 3) + i8];
                        if (c3394ck02.b >= i4 && !c3394ck02.equals(c3394ck0) && (i3 = c3394ck02.b + i5) >= 0) {
                            c3394ck02.b = i3;
                        }
                    }
                    j >>= 8;
                }
                if (i7 != 8) {
                    return true;
                }
            }
            if (i6 == length) {
                return true;
            }
            i6++;
        }
    }
}
