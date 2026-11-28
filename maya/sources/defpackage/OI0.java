package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class OI0 extends AbstractC4099fY1 {
    public final List c;
    public final List d;
    public final long e;
    public final long f;
    public final int g;

    public OI0(List list, ArrayList arrayList, long j, long j2, int i) {
        this.c = list;
        this.d = arrayList;
        this.e = j;
        this.f = j2;
        this.g = i;
    }

    @Override // defpackage.AbstractC4099fY1
    public final Shader b(long j) {
        long j2 = this.e;
        float d = C7891ui1.e(j2) == Float.POSITIVE_INFINITY ? C5716m02.d(j) : C7891ui1.e(j2);
        float b = C7891ui1.f(j2) == Float.POSITIVE_INFINITY ? C5716m02.b(j) : C7891ui1.f(j2);
        long j3 = this.f;
        float d2 = C7891ui1.e(j3) == Float.POSITIVE_INFINITY ? C5716m02.d(j) : C7891ui1.e(j3);
        float b2 = C7891ui1.f(j3) == Float.POSITIVE_INFINITY ? C5716m02.b(j) : C7891ui1.f(j3);
        long a = HO2.a(d, b);
        long a2 = HO2.a(d2, b2);
        List list = this.c;
        List list2 = this.d;
        YS2.m(list, list2);
        return new LinearGradient(C7891ui1.e(a), C7891ui1.f(a), C7891ui1.e(a2), C7891ui1.f(a2), YS2.h(list), YS2.i(list2, list), AbstractC3579dT2.f(this.g));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OI0)) {
            return false;
        }
        OI0 oi0 = (OI0) obj;
        return TX2.b(this.c, oi0.c) && TX2.b(this.d, oi0.d) && C7891ui1.c(this.e, oi0.e) && C7891ui1.c(this.f, oi0.f) && AbstractC5567lP2.b(this.g, oi0.g);
    }

    public final int hashCode() {
        int hashCode = this.c.hashCode() * 31;
        List list = this.d;
        return Integer.hashCode(this.g) + YK1.b(this.f, YK1.b(this.e, (hashCode + (list != null ? list.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        long j = this.e;
        String str2 = "";
        if (HO2.e(j)) {
            str = "start=" + ((Object) C7891ui1.k(j)) + ", ";
        } else {
            str = "";
        }
        long j2 = this.f;
        if (HO2.e(j2)) {
            str2 = "end=" + ((Object) C7891ui1.k(j2)) + ", ";
        }
        return "LinearGradient(colors=" + this.c + ", stops=" + this.d + ", " + str + str2 + "tileMode=" + ((Object) AbstractC5567lP2.d(this.g)) + ')';
    }
}
