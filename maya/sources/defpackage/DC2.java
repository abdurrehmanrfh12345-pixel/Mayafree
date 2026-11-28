package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class DC2 extends GC2 {
    public final List a;
    public final boolean b;

    public DC2(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DC2)) {
            return false;
        }
        DC2 dc2 = (DC2) obj;
        return TX2.b(this.a, dc2.a) && this.b == dc2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Deleted(targets=" + this.a + ", everyone=" + this.b + ")";
    }
}
