package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class K72 {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final Set f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ K72(Set set, Set set2, int i) {
        this(r0 != 0 ? r1 : set, r1, (i & 4) != 0 ? r1 : set2);
        int i2 = i & 1;
        M30 m30 = M30.N;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K72)) {
            return false;
        }
        K72 k72 = (K72) obj;
        return TX2.b(this.a, k72.a) && TX2.b(this.b, k72.b) && TX2.b(this.c, k72.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Names(on=" + this.a + ", off=" + this.b + ", plain=" + this.c + ")";
    }

    public K72(Set set, Set set2, Set set3) {
        this.a = set;
        this.b = set2;
        this.c = set3;
        Set set4 = set;
        ArrayList arrayList = new ArrayList(UK.t(set4, 10));
        Iterator it = set4.iterator();
        while (it.hasNext()) {
            arrayList.add(N72.b((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        this.d = SK.t0(arrayList2);
        Set set5 = this.b;
        ArrayList arrayList3 = new ArrayList(UK.t(set5, 10));
        Iterator it3 = set5.iterator();
        while (it3.hasNext()) {
            arrayList3.add(N72.b((String) it3.next()));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (((String) next2).length() > 0) {
                arrayList4.add(next2);
            }
        }
        this.e = SK.t0(arrayList4);
        Set set6 = this.c;
        ArrayList arrayList5 = new ArrayList(UK.t(set6, 10));
        Iterator it5 = set6.iterator();
        while (it5.hasNext()) {
            arrayList5.add(N72.b((String) it5.next()));
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            Object next3 = it6.next();
            if (((String) next3).length() > 0) {
                arrayList6.add(next3);
            }
        }
        this.f = SK.t0(arrayList6);
    }
}
