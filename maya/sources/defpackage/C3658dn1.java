package defpackage;

import java.util.Map;

/* renamed from: dn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3658dn1 {
    public final long a;
    public final String b;
    public final String c;
    public final Boolean d;
    public final Long e;
    public final Map f;

    public C3658dn1(long j, String str, String str2, Boolean bool, Long l, Map map) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = bool;
        this.e = l;
        this.f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3658dn1)) {
            return false;
        }
        C3658dn1 c3658dn1 = (C3658dn1) obj;
        return this.a == c3658dn1.a && TX2.b(this.b, c3658dn1.b) && TX2.b(this.c, c3658dn1.c) && TX2.b(this.d, c3658dn1.d) && TX2.b(this.e, c3658dn1.e) && TX2.b(this.f, c3658dn1.f);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
        Boolean bool = this.d;
        int hashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.e;
        return this.f.hashCode() + ((hashCode + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "OpsEvent(ts=" + this.a + ", kind=" + this.b + ", tag=" + this.c + ", ok=" + this.d + ", durMs=" + this.e + ", data=" + this.f + ")";
    }

    public /* synthetic */ C3658dn1(long j, String str, String str2, Boolean bool, Map map, int i) {
        this(j, str, str2, (i & 8) != 0 ? null : bool, (Long) null, map);
    }
}
