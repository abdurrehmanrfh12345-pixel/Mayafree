package defpackage;

import java.util.List;
import java.util.Map;

/* renamed from: Vg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2210Vg0 {
    public final List a;
    public final List b;
    public final Map c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C2210Vg0() {
        this(r0, r0, I30.N);
        H30 h30 = H30.N;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2210Vg0)) {
            return false;
        }
        C2210Vg0 c2210Vg0 = (C2210Vg0) obj;
        return TX2.b(this.a, c2210Vg0.a) && TX2.b(this.b, c2210Vg0.b) && TX2.b(this.c, c2210Vg0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Remote(chain=" + this.a + ", quick=" + this.b + ", retired=" + this.c + ")";
    }

    public C2210Vg0(List list, List list2, Map map) {
        this.a = list;
        this.b = list2;
        this.c = map;
    }
}
