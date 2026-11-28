package defpackage;

import java.util.List;

/* renamed from: nr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6176nr implements I61 {
    public final P8 a;
    public final boolean b;

    public C6176nr(P8 p8, boolean z) {
        this.a = p8;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6176nr)) {
            return false;
        }
        C6176nr c6176nr = (C6176nr) obj;
        return TX2.b(this.a, c6176nr.a) && this.b == c6176nr.b;
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, SG1] */
    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        int k;
        int j2;
        AbstractC8693xv1 b;
        boolean isEmpty = list.isEmpty();
        I30 i30 = I30.N;
        if (isEmpty) {
            return k61.o(JQ.k(j), JQ.j(j), i30, C2908ao.U);
        }
        long b2 = this.b ? j : JQ.b(j, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            F61 f61 = (F61) list.get(0);
            Object i = f61.i();
            C2041Tq c2041Tq = i instanceof C2041Tq ? (C2041Tq) i : null;
            if (c2041Tq != null ? c2041Tq.b0 : false) {
                k = JQ.k(j);
                j2 = JQ.j(j);
                int k2 = JQ.k(j);
                int j3 = JQ.j(j);
                if (!(k2 >= 0 && j3 >= 0)) {
                    DX2.b("width(" + k2 + ") and height(" + j3 + ") must be >= 0");
                    throw null;
                }
                b = f61.b(I03.j(k2, k2, j3, j3));
            } else {
                b = f61.b(b2);
                k = Math.max(JQ.k(j), b.N);
                j2 = Math.max(JQ.j(j), b.O);
            }
            int i2 = k;
            int i3 = j2;
            return k61.o(i2, i3, i30, new C5676lr(b, f61, k61, i2, i3, this));
        }
        AbstractC8693xv1[] abstractC8693xv1Arr = new AbstractC8693xv1[list.size()];
        ?? obj = new Object();
        obj.N = JQ.k(j);
        ?? obj2 = new Object();
        obj2.N = JQ.j(j);
        int size = list.size();
        boolean z = false;
        for (int i4 = 0; i4 < size; i4++) {
            F61 f612 = (F61) list.get(i4);
            Object i5 = f612.i();
            C2041Tq c2041Tq2 = i5 instanceof C2041Tq ? (C2041Tq) i5 : null;
            if (c2041Tq2 != null ? c2041Tq2.b0 : false) {
                z = true;
            } else {
                AbstractC8693xv1 b3 = f612.b(b2);
                abstractC8693xv1Arr[i4] = b3;
                obj.N = Math.max(obj.N, b3.N);
                obj2.N = Math.max(obj2.N, b3.O);
            }
        }
        if (z) {
            int i6 = obj.N;
            int i7 = i6 != Integer.MAX_VALUE ? i6 : 0;
            int i8 = obj2.N;
            long a = I03.a(i7, i6, i8 != Integer.MAX_VALUE ? i8 : 0, i8);
            int size2 = list.size();
            for (int i9 = 0; i9 < size2; i9++) {
                F61 f613 = (F61) list.get(i9);
                Object i10 = f613.i();
                C2041Tq c2041Tq3 = i10 instanceof C2041Tq ? (C2041Tq) i10 : null;
                if (c2041Tq3 != null ? c2041Tq3.b0 : false) {
                    abstractC8693xv1Arr[i9] = f613.b(a);
                }
            }
        }
        return k61.o(obj.N, obj2.N, i30, new C5926mr(abstractC8693xv1Arr, list, k61, obj, obj2, this, 0));
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ')';
    }
}
