package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: me2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5877me2 {
    public final List a;
    public final Map b;

    public C5877me2(ArrayList arrayList, HashMap hashMap) {
        this.a = arrayList;
        this.b = hashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5877me2)) {
            return false;
        }
        C5877me2 c5877me2 = (C5877me2) obj;
        return TX2.b(this.a, c5877me2.a) && TX2.b(this.b, c5877me2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Plan(pushes=" + this.a + ", known=" + this.b + ")";
    }
}
