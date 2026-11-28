package defpackage;

import java.util.Set;

/* renamed from: Ug0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2106Ug0 {
    public final Set a;
    public final String b;

    public C2106Ug0(String str, Set set) {
        this.a = set;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2106Ug0)) {
            return false;
        }
        C2106Ug0 c2106Ug0 = (C2106Ug0) obj;
        return TX2.b(this.a, c2106Ug0.a) && TX2.b(this.b, c2106Ug0.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ListPage(models=" + this.a + ", nextPageToken=" + this.b + ")";
    }
}
