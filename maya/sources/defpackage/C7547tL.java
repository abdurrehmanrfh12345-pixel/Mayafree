package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* renamed from: tL, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7547tL implements I61, InterfaceC8053vM1 {
    public final InterfaceC2629Zh a;
    public final O8 b;

    public C7547tL(InterfaceC2629Zh interfaceC2629Zh, O8 o8) {
        this.a = interfaceC2629Zh;
        this.b = o8;
    }

    @Override // defpackage.I61
    public final int a(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        int T = interfaceC5459kz0.T(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            F61 f61 = (F61) list.get(i4);
            float f2 = TX2.f(TX2.e(f61));
            int e = f61.e(i);
            if (f2 == 0.0f) {
                i3 += e;
            } else if (f2 > 0.0f) {
                f += f2;
                i2 = Math.max(i2, Math.round(e / f2));
            }
        }
        return ((list.size() - 1) * T) + Math.round(i2 * f) + i3;
    }

    @Override // defpackage.I61
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        int T = interfaceC5459kz0.T(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * T, i);
        int size = list.size();
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            F61 f61 = (F61) list.get(i3);
            float f2 = TX2.f(TX2.e(f61));
            if (f2 == 0.0f) {
                int min2 = Math.min(f61.e(Reader.READ_DONE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i2 = Math.max(i2, f61.d0(min2));
            } else if (f2 > 0.0f) {
                f += f2;
            }
        }
        int round = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - min, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            F61 f612 = (F61) list.get(i4);
            float f3 = TX2.f(TX2.e(f612));
            if (f3 > 0.0f) {
                i2 = Math.max(i2, f612.d0(round != Integer.MAX_VALUE ? Math.round(round * f3) : Integer.MAX_VALUE));
            }
        }
        return i2;
    }

    @Override // defpackage.InterfaceC8053vM1
    public final void c(int i, int[] iArr, int[] iArr2, K61 k61) {
        this.a.d(k61, i, iArr, iArr2);
    }

    @Override // defpackage.InterfaceC8053vM1
    public final long d(int i, int i2, int i3, boolean z) {
        return AbstractC7047rL.b(i, i2, i3, z);
    }

    @Override // defpackage.InterfaceC8053vM1
    public final int e(AbstractC8693xv1 abstractC8693xv1) {
        return abstractC8693xv1.N;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7547tL)) {
            return false;
        }
        C7547tL c7547tL = (C7547tL) obj;
        return TX2.b(this.a, c7547tL.a) && TX2.b(this.b, c7547tL.b);
    }

    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        return UX2.c(this, JQ.j(j), JQ.k(j), JQ.h(j), JQ.i(j), k61.T(this.a.b()), k61, list, new AbstractC8693xv1[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.I61
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        int T = interfaceC5459kz0.T(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            F61 f61 = (F61) list.get(i4);
            float f2 = TX2.f(TX2.e(f61));
            int i0 = f61.i0(i);
            if (f2 == 0.0f) {
                i3 += i0;
            } else if (f2 > 0.0f) {
                f += f2;
                i2 = Math.max(i2, Math.round(i0 / f2));
            }
        }
        return ((list.size() - 1) * T) + Math.round(i2 * f) + i3;
    }

    @Override // defpackage.InterfaceC8053vM1
    public final int h(AbstractC8693xv1 abstractC8693xv1) {
        return abstractC8693xv1.O;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.I61
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        int T = interfaceC5459kz0.T(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * T, i);
        int size = list.size();
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            F61 f61 = (F61) list.get(i3);
            float f2 = TX2.f(TX2.e(f61));
            if (f2 == 0.0f) {
                int min2 = Math.min(f61.e(Reader.READ_DONE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i2 = Math.max(i2, f61.X(min2));
            } else if (f2 > 0.0f) {
                f += f2;
            }
        }
        int round = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - min, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            F61 f612 = (F61) list.get(i4);
            float f3 = TX2.f(TX2.e(f612));
            if (f3 > 0.0f) {
                i2 = Math.max(i2, f612.X(round != Integer.MAX_VALUE ? Math.round(round * f3) : Integer.MAX_VALUE));
            }
        }
        return i2;
    }

    @Override // defpackage.InterfaceC8053vM1
    public final J61 j(AbstractC8693xv1[] abstractC8693xv1Arr, K61 k61, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return k61.o(i2, i, I30.N, new C7297sL(abstractC8693xv1Arr, this, i2, k61, iArr));
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ')';
    }
}
