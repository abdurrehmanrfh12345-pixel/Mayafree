package defpackage;

import java.util.List;

/* renamed from: vz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8210vz2 {
    public final List a;
    public final List b;

    public C8210vz2(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8210vz2)) {
            return false;
        }
        C8210vz2 c8210vz2 = (C8210vz2) obj;
        return TX2.b(this.a, c8210vz2.a) && TX2.b(this.b, c8210vz2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Facts(today=" + this.a + ", yesterday=" + this.b + ")";
    }
}
