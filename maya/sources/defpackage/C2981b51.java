package defpackage;

import java.util.List;

/* renamed from: b51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2981b51 {
    public final String a;
    public final List b;

    public C2981b51(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2981b51)) {
            return false;
        }
        C2981b51 c2981b51 = (C2981b51) obj;
        return TX2.b(this.a, c2981b51.a) && TX2.b(this.b, c2981b51.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Option(key=" + this.a + ", names=" + this.b + ")";
    }
}
