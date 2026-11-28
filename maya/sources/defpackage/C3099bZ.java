package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: bZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3099bZ {
    public final List a;
    public final List b;

    public C3099bZ(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3099bZ)) {
            return false;
        }
        C3099bZ c3099bZ = (C3099bZ) obj;
        return TX2.b(this.a, c3099bZ.a) && TX2.b(this.b, c3099bZ.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Change(added=" + this.a + ", removed=" + this.b + ")";
    }
}
