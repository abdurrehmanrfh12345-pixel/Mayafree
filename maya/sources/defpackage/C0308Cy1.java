package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: Cy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0308Cy1 {
    public final C5756mA1 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C0308Cy1() {
        this(null, r4, r4, r4, I30.N);
        H30 h30 = H30.N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    public static C0308Cy1 a(C0308Cy1 c0308Cy1, C5756mA1 c5756mA1, List list, ArrayList arrayList, ArrayList arrayList2, Map map, int i) {
        if ((i & 1) != 0) {
            c5756mA1 = c0308Cy1.a;
        }
        C5756mA1 c5756mA12 = c5756mA1;
        if ((i & 2) != 0) {
            list = c0308Cy1.b;
        }
        List list2 = list;
        ArrayList arrayList3 = arrayList;
        if ((i & 4) != 0) {
            arrayList3 = c0308Cy1.c;
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = arrayList2;
        if ((i & 8) != 0) {
            arrayList5 = c0308Cy1.d;
        }
        ArrayList arrayList6 = arrayList5;
        if ((i & 16) != 0) {
            map = c0308Cy1.e;
        }
        c0308Cy1.getClass();
        return new C0308Cy1(c5756mA12, list2, arrayList4, arrayList6, map);
    }

    public final C4628hf0 b(String str) {
        Object obj;
        Iterator it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C4628hf0) obj).a, str)) {
                break;
            }
        }
        return (C4628hf0) obj;
    }

    public final boolean c(String str) {
        List list = this.d;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (TX2.b(((C5756mA1) it.next()).a, str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(String str) {
        List list = this.b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (TX2.b(((C4628hf0) it.next()).a, str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0308Cy1)) {
            return false;
        }
        C0308Cy1 c0308Cy1 = (C0308Cy1) obj;
        return TX2.b(this.a, c0308Cy1.a) && TX2.b(this.b, c0308Cy1.b) && TX2.b(this.c, c0308Cy1.c) && TX2.b(this.d, c0308Cy1.d) && TX2.b(this.e, c0308Cy1.e);
    }

    public final int hashCode() {
        C5756mA1 c5756mA1 = this.a;
        return this.e.hashCode() + AbstractC8232w42.d(this.d, AbstractC8232w42.d(this.c, AbstractC8232w42.d(this.b, (c5756mA1 == null ? 0 : c5756mA1.hashCode()) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "PlayData(me=" + this.a + ", friends=" + this.b + ", requests=" + this.c + ", blocked=" + this.d + ", threads=" + this.e + ")";
    }

    public C0308Cy1(C5756mA1 c5756mA1, List list, List list2, List list3, Map map) {
        this.a = c5756mA1;
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = map;
    }
}
