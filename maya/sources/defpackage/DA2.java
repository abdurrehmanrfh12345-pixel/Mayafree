package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class DA2 {
    public final boolean a;
    public final List b;

    public DA2(ArrayList arrayList, boolean z) {
        this.a = z;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DA2)) {
            return false;
        }
        DA2 da2 = (DA2) obj;
        return this.a == da2.a && TX2.b(this.b, da2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Alert(stranger=" + this.a + ", names=" + this.b + ")";
    }
}
