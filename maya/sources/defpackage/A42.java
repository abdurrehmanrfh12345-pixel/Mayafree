package defpackage;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class A42 {
    public final int a;
    public final List b;
    public final int c;
    public final int d;
    public final Integer e;
    public final C5229k32 f;
    public final Set g;

    public A42(int i, List list, int i2, int i3, Integer num, C5229k32 c5229k32, Set set) {
        int i4;
        this.a = i;
        this.b = list;
        this.c = i2;
        this.d = i3;
        this.e = num;
        this.f = c5229k32;
        this.g = set;
        if (2 > i || i >= 5) {
            throw new IllegalArgumentException(AbstractC4244g8.j("players ", i).toString());
        }
        if (list.size() == i) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int intValue = ((Number) it.next()).intValue();
                    if (intValue >= 0 && intValue < 101) {
                    }
                }
            }
            int i5 = this.a;
            int i6 = this.c;
            if (i6 < 0 || i6 >= i5 || (i4 = this.d) < 0 || i4 >= 3) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Set set2 = this.g;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                return;
            }
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                int intValue2 = ((Number) it2.next()).intValue();
                if (intValue2 < 0 || intValue2 >= this.a) {
                    throw new IllegalArgumentException(("left " + this.g).toString());
                }
            }
            return;
        }
        throw new IllegalArgumentException(("pos " + this.b).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    public static A42 a(A42 a42, ArrayList arrayList, int i, int i2, Integer num, LinkedHashSet linkedHashSet, int i3) {
        int i4 = a42.a;
        ArrayList arrayList2 = arrayList;
        if ((i3 & 2) != 0) {
            arrayList2 = a42.b;
        }
        ArrayList arrayList3 = arrayList2;
        if ((i3 & 4) != 0) {
            i = a42.c;
        }
        int i5 = i;
        if ((i3 & 8) != 0) {
            i2 = a42.d;
        }
        int i6 = i2;
        if ((i3 & 16) != 0) {
            num = a42.e;
        }
        Integer num2 = num;
        C5229k32 c5229k32 = a42.f;
        LinkedHashSet linkedHashSet2 = linkedHashSet;
        if ((i3 & 64) != 0) {
            linkedHashSet2 = a42.g;
        }
        a42.getClass();
        return new A42(i4, arrayList3, i5, i6, num2, c5229k32, linkedHashSet2);
    }

    public final boolean b() {
        return this.e != null;
    }

    public final String c() {
        this.f.getClass();
        String R = SK.R(this.b, ",", null, null, null, 62);
        Object obj = this.e;
        if (obj == null) {
            obj = "-";
        }
        StringBuilder sb = new StringBuilder("snakes|v1|board=classic|n=");
        AbstractC8195vw.t(this.a, "|pos=", R, "|turn=", sb);
        sb.append(this.c);
        sb.append("|sixes=");
        sb.append(this.d);
        sb.append("|winner=");
        sb.append(obj);
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(sb.toString().getBytes(GC.a));
        StringBuilder sb2 = new StringBuilder(16);
        int i = 0;
        while (i < 8) {
            byte b = digest[i];
            sb2.append("0123456789abcdef".charAt((b & 255) >> 4));
            i = AbstractC5894mj.c("0123456789abcdef", b & 15, sb2, i, 1);
        }
        return sb2.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2 = 1;
        int i3 = this.a;
        if (1 <= i3) {
            while (true) {
                int i4 = (i + i2) % i3;
                if (this.g.contains(Integer.valueOf(i4)) && i4 != i) {
                    if (i2 == i3) {
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
        }
        return i;
    }

    public final A42 e(int i) {
        if (i >= 0 && i < this.a) {
            Integer valueOf = Integer.valueOf(i);
            Set set = this.g;
            if (!set.contains(valueOf)) {
                A42 a = a(this, null, 0, 0, null, AbstractC7835uU1.g(set, Integer.valueOf(i)), 63);
                return this.c == i ? a(a, null, a.d(i), 0, null, null, 115) : a;
            }
        }
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A42)) {
            return false;
        }
        A42 a42 = (A42) obj;
        return this.a == a42.a && TX2.b(this.b, a42.b) && this.c == a42.c && this.d == a42.d && TX2.b(this.e, a42.e) && TX2.b(this.f, a42.f) && TX2.b(this.g, a42.g);
    }

    public final int hashCode() {
        int d = IB0.d(this.d, IB0.d(this.c, AbstractC8232w42.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
        Integer num = this.e;
        return this.g.hashCode() + ((this.f.hashCode() + ((d + (num == null ? 0 : num.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "SnakesState(players=" + this.a + ", pos=" + this.b + ", turn=" + this.c + ", sixes=" + this.d + ", winner=" + this.e + ", board=" + this.f + ", left=" + this.g + ")";
    }
}
