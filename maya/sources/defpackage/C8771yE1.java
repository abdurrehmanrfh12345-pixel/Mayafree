package defpackage;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* renamed from: yE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8771yE1 extends AbstractC4099fY1 {
    public final List c;
    public final List d;
    public final long e;
    public final float f;
    public final int g;

    public C8771yE1(List list, ArrayList arrayList, long j, float f, int i) {
        this.c = list;
        this.d = arrayList;
        this.e = j;
        this.f = f;
        this.g = i;
    }

    @Override // defpackage.AbstractC4099fY1
    public final Shader b(long j) {
        float d;
        float b;
        long j2 = this.e;
        if (HO2.g(j2)) {
            long f = KZ2.f(j);
            d = C7891ui1.e(f);
            b = C7891ui1.f(f);
        } else {
            d = C7891ui1.e(j2) == Float.POSITIVE_INFINITY ? C5716m02.d(j) : C7891ui1.e(j2);
            b = C7891ui1.f(j2) == Float.POSITIVE_INFINITY ? C5716m02.b(j) : C7891ui1.f(j2);
        }
        long a = HO2.a(d, b);
        float f2 = this.f;
        if (f2 == Float.POSITIVE_INFINITY) {
            f2 = C5716m02.c(j) / 2;
        }
        List list = this.c;
        List list2 = this.d;
        YS2.m(list, list2);
        return new RadialGradient(C7891ui1.e(a), C7891ui1.f(a), f2, YS2.h(list), YS2.i(list2, list), AbstractC3579dT2.f(this.g));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8771yE1)) {
            return false;
        }
        C8771yE1 c8771yE1 = (C8771yE1) obj;
        return TX2.b(this.c, c8771yE1.c) && TX2.b(this.d, c8771yE1.d) && C7891ui1.c(this.e, c8771yE1.e) && this.f == c8771yE1.f && AbstractC5567lP2.b(this.g, c8771yE1.g);
    }

    public final int hashCode() {
        int hashCode = this.c.hashCode() * 31;
        List list = this.d;
        return Integer.hashCode(this.g) + AbstractC3830eU.g(this.f, YK1.b(this.e, (hashCode + (list != null ? list.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        long j = this.e;
        String str2 = "";
        if (HO2.f(j)) {
            str = "center=" + ((Object) C7891ui1.k(j)) + ", ";
        } else {
            str = "";
        }
        float f = this.f;
        if (!Float.isInfinite(f) && !Float.isNaN(f)) {
            str2 = "radius=" + f + ", ";
        }
        return "RadialGradient(colors=" + this.c + ", stops=" + this.d + ", " + str + str2 + "tileMode=" + ((Object) AbstractC5567lP2.d(this.g)) + ')';
    }
}
