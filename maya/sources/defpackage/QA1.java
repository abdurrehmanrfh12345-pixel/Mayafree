package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class QA1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final List i;
    public final long j;
    public final long k;

    public QA1(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QA1)) {
            return false;
        }
        QA1 qa1 = (QA1) obj;
        return NA1.a(this.a, qa1.a) && this.b == qa1.b && C7891ui1.c(this.c, qa1.c) && C7891ui1.c(this.d, qa1.d) && this.e == qa1.e && Float.compare(this.f, qa1.f) == 0 && AbstractC5333kT2.j(this.g, qa1.g) && this.h == qa1.h && TX2.b(this.i, qa1.i) && C7891ui1.c(this.j, qa1.j) && C7891ui1.c(this.k, qa1.k);
    }

    public final int hashCode() {
        return Long.hashCode(this.k) + YK1.b(this.j, AbstractC8232w42.d(this.i, AbstractC2628Zg2.h(IB0.d(this.g, AbstractC3830eU.g(this.f, AbstractC2628Zg2.h(YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31), 31), 31, this.h), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) NA1.b(this.a));
        sb.append(", uptime=");
        sb.append(this.b);
        sb.append(", positionOnScreen=");
        sb.append((Object) C7891ui1.k(this.c));
        sb.append(", position=");
        sb.append((Object) C7891ui1.k(this.d));
        sb.append(", down=");
        sb.append(this.e);
        sb.append(", pressure=");
        sb.append(this.f);
        sb.append(", type=");
        int i = this.g;
        sb.append((Object) (i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", activeHover=");
        sb.append(this.h);
        sb.append(", historical=");
        sb.append(this.i);
        sb.append(", scrollDelta=");
        sb.append((Object) C7891ui1.k(this.j));
        sb.append(", originalEventPosition=");
        sb.append((Object) C7891ui1.k(this.k));
        sb.append(')');
        return sb.toString();
    }
}
