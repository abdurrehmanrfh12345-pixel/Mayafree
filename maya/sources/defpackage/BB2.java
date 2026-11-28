package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class BB2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final int h;

    public BB2(String str, String str2, String str3, String str4, String str5, List list, List list2, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = list;
        this.g = list2;
        this.h = i;
    }

    public final ArrayList a(C3507dB2 c3507dB2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f) {
            if (((C3507dB2) obj).b()) {
                arrayList.add(obj);
            }
        }
        int i = c3507dB2.t;
        if (i < 0) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C3507dB2) next).t == i) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public final String b() {
        Set set = AbstractC4510hB2.a;
        return AbstractC4510hB2.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BB2)) {
            return false;
        }
        BB2 bb2 = (BB2) obj;
        return TX2.b(this.a, bb2.a) && TX2.b(this.b, bb2.b) && TX2.b(this.c, bb2.c) && TX2.b(this.d, bb2.d) && TX2.b(this.e, bb2.e) && TX2.b(this.f, bb2.f) && TX2.b(this.g, bb2.g) && this.h == bb2.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + AbstractC8232w42.d(this.g, AbstractC8232w42.d(this.f, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebSnapshot(url=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", page=");
        sb.append(this.c);
        sb.append(", ready=");
        sb.append(this.d);
        sb.append(", text=");
        sb.append(this.e);
        sb.append(", elements=");
        sb.append(this.f);
        sb.append(", forms=");
        sb.append(this.g);
        sb.append(", frames=");
        return AbstractC5894mj.m(sb, this.h, ")");
    }
}
