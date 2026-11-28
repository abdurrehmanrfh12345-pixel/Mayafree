package defpackage;

import java.util.Set;

/* renamed from: rm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7158rm2 {
    public final String a;
    public final String b;
    public final String c;
    public final Set d;

    public C7158rm2(String str, String str2, String str3, Set set) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7158rm2)) {
            return false;
        }
        C7158rm2 c7158rm2 = (C7158rm2) obj;
        return TX2.b(this.a, c7158rm2.a) && TX2.b(this.b, c7158rm2.b) && TX2.b(this.c, c7158rm2.c) && TX2.b(this.d, c7158rm2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "Entry(name=" + this.a + ", description=" + this.b + ", params=" + this.c + ", tokens=" + this.d + ")";
    }
}
