package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: jt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5186jt2 {
    public final UC1 a;
    public final List b;
    public final List c;
    public final List d;
    public final ED1 e;
    public final long f;

    public C5186jt2(UC1 uc1, List list, List list2, List list3, ED1 ed1, long j) {
        this.a = uc1;
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = ed1;
        this.f = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List] */
    public static C5186jt2 a(C5186jt2 c5186jt2, UC1 uc1, ArrayList arrayList, ArrayList arrayList2, List list, ED1 ed1, int i) {
        if ((i & 1) != 0) {
            uc1 = c5186jt2.a;
        }
        UC1 uc12 = uc1;
        ArrayList arrayList3 = arrayList;
        if ((i & 2) != 0) {
            arrayList3 = c5186jt2.b;
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = arrayList2;
        if ((i & 4) != 0) {
            arrayList5 = c5186jt2.c;
        }
        ArrayList arrayList6 = arrayList5;
        if ((i & 8) != 0) {
            list = c5186jt2.d;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            ed1 = c5186jt2.e;
        }
        return new C5186jt2(uc12, arrayList4, arrayList6, list2, ed1, c5186jt2.f);
    }

    public final boolean b() {
        return this.a.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty() && this.d.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5186jt2)) {
            return false;
        }
        C5186jt2 c5186jt2 = (C5186jt2) obj;
        return TX2.b(this.a, c5186jt2.a) && TX2.b(this.b, c5186jt2.b) && TX2.b(this.c, c5186jt2.c) && TX2.b(this.d, c5186jt2.d) && TX2.b(this.e, c5186jt2.e) && this.f == c5186jt2.f;
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.d, AbstractC8232w42.d(this.c, AbstractC8232w42.d(this.b, this.a.a.hashCode() * 31, 31), 31), 31);
        ED1 ed1 = this.e;
        return Long.hashCode(this.f) + ((d + (ed1 == null ? 0 : ed1.hashCode())) * 31);
    }

    public final String toString() {
        return "V3State(card=" + this.a + ", docs=" + this.b + ", chunks=" + this.c + ", episodes=" + this.d + ", epoch=" + this.e + ", reconciledAt=" + this.f + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C5186jt2() {
        this(r1, r4, r4, r4, null, 0L);
        UC1 uc1 = new UC1();
        H30 h30 = H30.N;
    }
}
