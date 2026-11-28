package defpackage;

import java.util.List;

/* renamed from: Ks, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1114Ks {
    public final List a;
    public final int b;

    public C1114Ks(int i, List list) {
        this.a = list;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1114Ks)) {
            return false;
        }
        C1114Ks c1114Ks = (C1114Ks) obj;
        return TX2.b(this.a, c1114Ks.a) && this.b == c1114Ks.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Session(tabs=" + this.a + ", active=" + this.b + ")";
    }
}
