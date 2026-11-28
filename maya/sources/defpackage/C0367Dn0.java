package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Dn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0367Dn0 {
    public final String a;
    public final List b;

    public C0367Dn0(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0367Dn0)) {
            return false;
        }
        C0367Dn0 c0367Dn0 = (C0367Dn0) obj;
        return TX2.b(this.a, c0367Dn0.a) && TX2.b(this.b, c0367Dn0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ambiguous(phrase=" + this.a + ", labels=" + this.b + ")";
    }
}
