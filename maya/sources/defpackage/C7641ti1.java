package defpackage;

import java.util.List;

/* renamed from: ti1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7641ti1 {
    public final String a;
    public final List b;

    public C7641ti1(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7641ti1)) {
            return false;
        }
        C7641ti1 c7641ti1 = (C7641ti1) obj;
        return TX2.b(this.a, c7641ti1.a) && TX2.b(this.b, c7641ti1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(title=" + this.a + ", bullets=" + this.b + ")";
    }
}
