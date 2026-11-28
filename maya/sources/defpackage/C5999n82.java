package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: n82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5999n82 extends AbstractC6998r82 {
    public final List a;
    public final List b;

    public C5999n82(ArrayList arrayList, List list) {
        this.a = list;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5999n82)) {
            return false;
        }
        C5999n82 c5999n82 = (C5999n82) obj;
        return TX2.b(this.a, c5999n82.a) && TX2.b(this.b, c5999n82.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ambiguous(candidates=" + this.a + ", sans=" + this.b + ")";
    }
}
