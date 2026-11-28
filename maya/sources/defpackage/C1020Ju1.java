package defpackage;

import java.util.List;

/* renamed from: Ju1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1020Ju1 {
    public final C1227Lu1 a;
    public final List b;

    public C1020Ju1(C1227Lu1 c1227Lu1, List list) {
        this.a = c1227Lu1;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1020Ju1)) {
            return false;
        }
        C1020Ju1 c1020Ju1 = (C1020Ju1) obj;
        return TX2.b(this.a, c1020Ju1.a) && TX2.b(this.b, c1020Ju1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Recipient(who=" + this.a + ", photos=" + this.b + ")";
    }
}
