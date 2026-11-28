package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class EC2 extends GC2 {
    public final List a;
    public final boolean b;

    public EC2(ArrayList arrayList, boolean z) {
        this.a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EC2)) {
            return false;
        }
        EC2 ec2 = (EC2) obj;
        return TX2.b(this.a, ec2.a) && this.b == ec2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Preview(targets=" + this.a + ", everyone=" + this.b + ")";
    }
}
