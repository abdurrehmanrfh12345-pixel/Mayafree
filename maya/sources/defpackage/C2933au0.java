package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: au0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2933au0 {
    public final List a;
    public final List b;
    public final List c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C2933au0() {
        this(r0, r0, r0);
        H30 h30 = H30.N;
    }

    public static C2933au0 a(C2933au0 c2933au0, ArrayList arrayList) {
        List list = c2933au0.a;
        List list2 = c2933au0.c;
        c2933au0.getClass();
        return new C2933au0(list, arrayList, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2933au0)) {
            return false;
        }
        C2933au0 c2933au0 = (C2933au0) obj;
        return TX2.b(this.a, c2933au0.a) && TX2.b(this.b, c2933au0.b) && TX2.b(this.c, c2933au0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(rows=");
        sb.append(this.a);
        sb.append(", pending=");
        sb.append(this.b);
        sb.append(", savedRelay=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }

    public C2933au0(List list, List list2, List list3) {
        this.a = list;
        this.b = list2;
        this.c = list3;
    }
}
