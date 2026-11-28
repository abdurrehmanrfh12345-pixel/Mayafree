package defpackage;

import java.util.List;

/* renamed from: Ni0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1386Ni0 {
    public final List a;
    public final List b;
    public final List c;
    public final boolean d;

    public C1386Ni0(List list, List list2, List list3, boolean z) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = z;
    }

    public final int a() {
        return this.c.size() + this.b.size() + this.a.size();
    }

    public final boolean b() {
        return this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1386Ni0)) {
            return false;
        }
        C1386Ni0 c1386Ni0 = (C1386Ni0) obj;
        return TX2.b(this.a, c1386Ni0.a) && TX2.b(this.b, c1386Ni0.b) && TX2.b(this.c, c1386Ni0.c) && this.d == c1386Ni0.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC8232w42.d(this.c, AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Changes(added=" + this.a + ", modified=" + this.b + ", deleted=" + this.c + ", tooManyFiles=" + this.d + ")";
    }
}
