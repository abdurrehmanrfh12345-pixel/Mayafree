package defpackage;

import java.util.List;

/* renamed from: dj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3641dj0 {
    public final List a;
    public final boolean b;

    public C3641dj0(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3641dj0)) {
            return false;
        }
        C3641dj0 c3641dj0 = (C3641dj0) obj;
        return TX2.b(this.a, c3641dj0.a) && this.b == c3641dj0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Tracked(paths=" + this.a + ", complete=" + this.b + ")";
    }
}
