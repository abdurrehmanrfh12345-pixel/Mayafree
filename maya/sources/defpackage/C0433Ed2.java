package defpackage;

import android.graphics.Shader;
import android.graphics.SweepGradient;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Ed2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0433Ed2 extends AbstractC4099fY1 {
    public final long c;
    public final List d;
    public final List e;

    public C0433Ed2(long j, List list, ArrayList arrayList) {
        this.c = j;
        this.d = list;
        this.e = arrayList;
    }

    @Override // defpackage.AbstractC4099fY1
    public final Shader b(long j) {
        long a;
        long j2 = this.c;
        if (HO2.g(j2)) {
            a = KZ2.f(j);
        } else {
            a = HO2.a(C7891ui1.e(j2) == Float.POSITIVE_INFINITY ? C5716m02.d(j) : C7891ui1.e(j2), C7891ui1.f(j2) == Float.POSITIVE_INFINITY ? C5716m02.b(j) : C7891ui1.f(j2));
        }
        List list = this.d;
        List list2 = this.e;
        YS2.m(list, list2);
        return new SweepGradient(C7891ui1.e(a), C7891ui1.f(a), YS2.h(list), YS2.i(list2, list));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0433Ed2)) {
            return false;
        }
        C0433Ed2 c0433Ed2 = (C0433Ed2) obj;
        return C7891ui1.c(this.c, c0433Ed2.c) && TX2.b(this.d, c0433Ed2.d) && TX2.b(this.e, c0433Ed2.e);
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.d, Long.hashCode(this.c) * 31, 31);
        List list = this.e;
        return d + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str;
        long j = this.c;
        if (HO2.f(j)) {
            str = "center=" + ((Object) C7891ui1.k(j)) + ", ";
        } else {
            str = "";
        }
        StringBuilder g = AbstractC8232w42.g("SweepGradient(", str, "colors=");
        g.append(this.d);
        g.append(", stops=");
        g.append(this.e);
        g.append(')');
        return g.toString();
    }
}
