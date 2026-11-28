package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: Iv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0920Iv1 {
    public final String a;
    public final String b;
    public final List c;
    public final G40 d;
    public final InterfaceC7669tp1 e;
    public final Set f;
    public final long g;

    public C0920Iv1(String str, String str2, ArrayList arrayList, G40 g40, InterfaceC7669tp1 interfaceC7669tp1) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = g40;
        this.e = interfaceC7669tp1;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0816Hv1 c0816Hv1 = (C0816Hv1) it.next();
            List list = AbstractC6670pp1.a;
            String str3 = c0816Hv1.a;
            String str4 = null;
            str3 = AbstractC2396Xa2.u(str3, "voice/", false) ? str3 : null;
            if (str3 != null) {
                String X = AbstractC1564Pa2.X("voice/", str3);
                if (X.length() > 0) {
                    str4 = X;
                }
            }
            if (str4 != null) {
                arrayList2.add(str4);
            }
        }
        this.f = SK.t0(arrayList2);
        Iterator it2 = this.c.iterator();
        long j = 0;
        while (it2.hasNext()) {
            j += ((C0816Hv1) it2.next()).c;
        }
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0920Iv1)) {
            return false;
        }
        C0920Iv1 c0920Iv1 = (C0920Iv1) obj;
        return TX2.b(this.a, c0920Iv1.a) && TX2.b(this.b, c0920Iv1.b) && TX2.b(this.c, c0920Iv1.c) && TX2.b(this.d, c0920Iv1.d) && TX2.b(this.e, c0920Iv1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + AbstractC8232w42.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31)) * 31);
    }

    public final String toString() {
        return "PlainBundle(id=" + this.a + ", label=" + this.b + ", files=" + this.c + ", engine=" + this.d + ", tone=" + this.e + ")";
    }
}
