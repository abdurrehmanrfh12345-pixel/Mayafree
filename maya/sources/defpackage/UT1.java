package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class UT1 {
    public final C3855ea0 a;
    public final C0272Cp1 b;
    public final List c;
    public final C5249k82 d;
    public final String e;

    public UT1(C3855ea0 c3855ea0, C0272Cp1 c0272Cp1, List list, C5249k82 c5249k82, String str) {
        this.a = c3855ea0;
        this.b = c0272Cp1;
        this.c = list;
        this.d = c5249k82;
        this.e = str;
    }

    public final int a() {
        List list = this.c;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C3358cb0) it.next()).a == 1 && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        return i;
    }

    public final int b() {
        List list = this.c;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C3358cb0) it.next()).a == 3 && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        return i;
    }

    public final int c() {
        List list = this.c;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C3358cb0) it.next()).a == 2 && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UT1)) {
            return false;
        }
        UT1 ut1 = (UT1) obj;
        return TX2.b(this.a, ut1.a) && TX2.b(this.b, ut1.b) && TX2.b(this.c, ut1.c) && TX2.b(this.d, ut1.d) && TX2.b(this.e, ut1.e);
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        C5249k82 c5249k82 = this.d;
        return this.e.hashCode() + ((d + (c5249k82 == null ? 0 : c5249k82.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeoReport(fetch=");
        sb.append(this.a);
        sb.append(", page=");
        sb.append(this.b);
        sb.append(", findings=");
        sb.append(this.c);
        sb.append(", speed=");
        sb.append(this.d);
        sb.append(", measuredOn=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
