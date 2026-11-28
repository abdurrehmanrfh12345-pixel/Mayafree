package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: Fz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0622Fz {
    public final ArrayList a;

    public C0622Fz(int i) {
        this.a = new ArrayList(i);
    }

    public void a(String str, String str2) {
        NT2.b(str);
        NT2.c(str2, str);
        ArrayList arrayList = this.a;
        arrayList.add(str);
        arrayList.add(AbstractC1564Pa2.s0(str2).toString());
    }

    public void b(String str, String... strArr) {
        for (String str2 : strArr) {
            this.a.add(new ZB(str, str2));
        }
    }

    public void c(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z = obj instanceof Object[];
        ArrayList arrayList = this.a;
        if (z) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            if (!(obj instanceof Iterator)) {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
    }

    public C0675Gm0 d() {
        return new C0675Gm0((String[]) this.a.toArray(new String[0]));
    }

    public void e() {
        this.a.add(C6174nq1.c);
    }

    public void f(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new C6424oq1(f, f2, f3, f4, f5, f6));
    }

    public void g(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new C8423wq1(f, f2, f3, f4, f5, f6));
    }

    public void h(float f) {
        this.a.add(new C6674pq1(f));
    }

    public void i(float f) {
        this.a.add(new C8673xq1(f));
    }

    public void j(float f, float f2) {
        this.a.add(new C6924qq1(f, f2));
    }

    public void k(float f, float f2) {
        this.a.add(new C8923yq1(f, f2));
    }

    public void l(float f, float f2) {
        this.a.add(new C7173rq1(f, f2));
    }

    public void m(float f, float f2, float f3, float f4) {
        this.a.add(new C7673tq1(f, f2, f3, f4));
    }

    public void n(float f, float f2, float f3, float f4) {
        this.a.add(new C0172Bq1(f, f2, f3, f4));
    }

    public void o(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public void p(String str, String str2) {
        NT2.b(str);
        NT2.c(str2, str);
        o(str);
        ArrayList arrayList = this.a;
        arrayList.add(str);
        arrayList.add(AbstractC1564Pa2.s0(str2).toString());
    }

    public void q(float f) {
        this.a.add(new C0484Eq1(f));
    }

    public void r(float f) {
        this.a.add(new C0380Dq1(f));
    }

    public C0622Fz(int i, boolean z) {
        switch (i) {
            case 1:
                this.a = new ArrayList();
                return;
            case 2:
                this.a = new ArrayList(20);
                return;
            case 3:
                this.a = new ArrayList(32);
                return;
            default:
                this.a = new ArrayList();
                return;
        }
    }
}
