package defpackage;

import java.util.List;

/* renamed from: i50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4735i50 {
    public final List a;
    public final int b;

    public C4735i50(int i, List list) {
        this.a = list;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4735i50)) {
            return false;
        }
        C4735i50 c4735i50 = (C4735i50) obj;
        return TX2.b(this.a, c4735i50.a) && this.b == c4735i50.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Plan(evict=" + this.a + ", unconsumed=" + this.b + ")";
    }
}
