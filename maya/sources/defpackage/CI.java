package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class CI {
    public static final List e = TK.m("continue", "resume", "carry on", "keep going", "aage badha", "aage badho", "wahi se", "wahin se", "jaha chhoda", "jahan chhoda", "adhura", "poora karo", "phir se chalu", "dobara chalu", "chalu karo", "shuru karo", "restart");
    public final String a;
    public final List b;
    public final long c;
    public final int d;

    public CI(int i, long j, String str, List list) {
        this.a = str;
        this.b = list;
        this.c = j;
        this.d = i;
    }

    public static CI b(CI ci, ArrayList arrayList) {
        String str = ci.a;
        long j = ci.c;
        int i = ci.d;
        ci.getClass();
        return new CI(i, j, str, arrayList);
    }

    public final int a() {
        Iterator it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = ((C4446gw1) it.next()).f;
            if (i2 <= 0) {
                i2 = 6;
            }
            i += i2;
        }
        return i;
    }

    public final int c() {
        List list = this.b;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C4446gw1) it.next()).d == EnumC3944ew1.P && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        return i;
    }

    public final C4446gw1 d() {
        Object obj;
        Object obj2;
        List list = this.b;
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((C4446gw1) obj2).d == EnumC3944ew1.O) {
                break;
            }
        }
        C4446gw1 c4446gw1 = (C4446gw1) obj2;
        if (c4446gw1 != null) {
            return c4446gw1;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((C4446gw1) next).d == EnumC3944ew1.N) {
                obj = next;
                break;
            }
        }
        return (C4446gw1) obj;
    }

    public final List e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CI)) {
            return false;
        }
        CI ci = (CI) obj;
        return TX2.b(this.a, ci.a) && TX2.b(this.b, ci.b) && this.c == ci.c && this.d == ci.d;
    }

    public final boolean f() {
        List list = this.b;
        if (!list.isEmpty()) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EnumC3944ew1 enumC3944ew1 = ((C4446gw1) it.next()).d;
                if (enumC3944ew1 != EnumC3944ew1.N && enumC3944ew1 != EnumC3944ew1.O) {
                }
            }
            return true;
        }
        return false;
    }

    public final CI g(int i, String str) {
        EnumC3944ew1 enumC3944ew1 = EnumC3944ew1.P;
        List<C4446gw1> list = this.b;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        for (C4446gw1 c4446gw1 : list) {
            if (c4446gw1.a == i) {
                c4446gw1 = C4446gw1.a(c4446gw1, 0, enumC3944ew1, AbstractC2396Xa2.p(str) ? c4446gw1.e : str, 39);
            }
            arrayList.add(c4446gw1);
        }
        return b(this, arrayList);
    }

    public final String h() {
        return SK.R(this.b, "\n", null, null, EG.Y, 30);
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + YK1.b(this.c, AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "CodePlan(forRequest=" + this.a + ", steps=" + this.b + ", createdAt=" + this.c + ", revision=" + this.d + ")";
    }
}
