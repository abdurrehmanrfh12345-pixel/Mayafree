package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class W7 {
    public final int a;
    public final String b;
    public final Map c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public W7(int i, String str, Map map) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.a = i;
        this.b = str;
        this.c = map;
        List list = T7.a;
        boolean z5 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CharSequence charSequence = (CharSequence) this.c.get((String) it.next());
                if (!(!(charSequence == null || charSequence.length() == 0))) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        this.d = z;
        List list2 = T7.b;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                CharSequence charSequence2 = (CharSequence) this.c.get((String) it2.next());
                if (!(!(charSequence2 == null || charSequence2.length() == 0))) {
                    z2 = false;
                    break;
                }
            }
        }
        z2 = true;
        this.e = z2;
        List list3 = T7.c;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                CharSequence charSequence3 = (CharSequence) this.c.get((String) it3.next());
                if (!(!(charSequence3 == null || charSequence3.length() == 0))) {
                    z3 = false;
                    break;
                }
            }
        }
        z3 = true;
        this.f = z3;
        List list4 = T7.d;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                CharSequence charSequence4 = (CharSequence) this.c.get((String) it4.next());
                if (!(!(charSequence4 == null || charSequence4.length() == 0))) {
                    z4 = false;
                    break;
                }
            }
        }
        z4 = true;
        this.g = z4;
        List list5 = T7.e;
        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
            Iterator it5 = list5.iterator();
            while (it5.hasNext()) {
                CharSequence charSequence5 = (CharSequence) this.c.get((String) it5.next());
                if (!(!(charSequence5 == null || charSequence5.length() == 0))) {
                    break;
                }
            }
        }
        z5 = true;
        this.h = z5;
    }

    public final String a(String str, C1727Qp1... c1727Qp1Arr) {
        C1727Qp1 c1727Qp1;
        String substring;
        String b = b(str);
        if (c1727Qp1Arr.length == 0) {
            return b;
        }
        StringBuilder sb = new StringBuilder(b.length() + 64);
        int i = 0;
        while (true) {
            if (i >= b.length()) {
                break;
            }
            int L = AbstractC1564Pa2.L(b, "<<", i, false, 4);
            if (L < 0) {
                sb.append((CharSequence) b, i, b.length());
                break;
            }
            int i2 = L + 2;
            int L2 = AbstractC1564Pa2.L(b, ">>", i2, false, 4);
            if (L2 < 0) {
                sb.append((CharSequence) b, i, b.length());
                break;
            }
            sb.append((CharSequence) b, i, L);
            String substring2 = b.substring(i2, L2);
            int length = c1727Qp1Arr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    c1727Qp1 = null;
                    break;
                }
                c1727Qp1 = c1727Qp1Arr[i3];
                if (TX2.b(c1727Qp1.N, substring2)) {
                    break;
                }
                i3++;
            }
            if (c1727Qp1 == null || (substring = (String) c1727Qp1.O) == null) {
                substring = b.substring(L, L2 + 2);
            }
            sb.append(substring);
            i = L2 + 2;
        }
        return sb.toString();
    }

    public final String b(String str) {
        String str2 = (String) this.c.get(str);
        if (str2 != null) {
            return str2;
        }
        throw new IllegalStateException(AbstractC1815Rl1.g("agentic rule '", str, "' is not loaded"));
    }

    public final String toString() {
        return "AgenticRules(v" + this.a + "/" + this.b + ", " + this.c.size() + " entries)";
    }
}
