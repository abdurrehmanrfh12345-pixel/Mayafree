package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class NU1 {
    public final String a;
    public final List b;

    public NU1(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NU1)) {
            return false;
        }
        NU1 nu1 = (NU1) obj;
        return TX2.b(this.a, nu1.a) && TX2.b(this.b, nu1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Doc(key=" + this.a + ", texts=" + this.b + ")";
    }
}
