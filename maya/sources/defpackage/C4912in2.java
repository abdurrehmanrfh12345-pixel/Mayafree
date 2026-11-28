package defpackage;

import java.util.List;

/* renamed from: in2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4912in2 {
    public final List a;
    public final List b;
    public final int c;
    public final int d;
    public final boolean e;

    public C4912in2(List list, List list2, int i, int i2, boolean z) {
        this.a = list;
        this.b = list2;
        this.c = i;
        this.d = i2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4912in2)) {
            return false;
        }
        C4912in2 c4912in2 = (C4912in2) obj;
        return TX2.b(this.a, c4912in2.a) && TX2.b(this.b, c4912in2.b) && this.c == c4912in2.c && this.d == c4912in2.d && this.e == c4912in2.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + IB0.d(this.d, IB0.d(this.c, AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shot(photos=");
        sb.append(this.a);
        sb.append(", names=");
        sb.append(this.b);
        sb.append(", unknown=");
        sb.append(this.c);
        sb.append(", ownerHits=");
        sb.append(this.d);
        sb.append(", ownerStoodDown=");
        return YK1.c(sb, this.e, ")");
    }
}
