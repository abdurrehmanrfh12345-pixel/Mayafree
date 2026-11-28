package defpackage;

import java.util.List;

/* renamed from: mb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5865mb2 {
    public final String a;
    public final String b;
    public final List c;
    public final boolean d;
    public final boolean e;
    public final Long f;
    public final EnumC3257cC g;
    public final Long h;

    public C5865mb2(String str, String str2, List list, boolean z, boolean z2, Long l, EnumC3257cC enumC3257cC, Long l2, int i) {
        z = (i & 8) != 0 ? false : z;
        z2 = (i & 16) != 0 ? false : z2;
        l = (i & 32) != 0 ? null : l;
        enumC3257cC = (i & 64) != 0 ? null : enumC3257cC;
        l2 = (i & 128) != 0 ? null : l2;
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = z;
        this.e = z2;
        this.f = l;
        this.g = enumC3257cC;
        this.h = l2;
    }

    public final String a() {
        return this.a;
    }

    public final List b() {
        return this.c;
    }

    public final boolean c() {
        return this.e;
    }

    public final String d() {
        if (this.c.isEmpty()) {
            return "";
        }
        if (this.a == null) {
            return AbstractC1564Pa2.p0(400, SK.R(this.c, "; ", null, null, null, 62));
        }
        return AbstractC1564Pa2.p0(400, AbstractC5894mj.n(new StringBuilder(), this.b, " ne kiya (pehle: ", SK.R(this.c, "; ", null, null, null, 62), ")"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5865mb2)) {
            return false;
        }
        C5865mb2 c5865mb2 = (C5865mb2) obj;
        return TX2.b(this.a, c5865mb2.a) && TX2.b(this.b, c5865mb2.b) && TX2.b(this.c, c5865mb2.c) && this.d == c5865mb2.d && this.e == c5865mb2.e && TX2.b(this.f, c5865mb2.f) && this.g == c5865mb2.g && TX2.b(this.h, c5865mb2.h);
    }

    public final int hashCode() {
        String str = this.a;
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC8232w42.d(this.c, AbstractC2628Zg2.i((str == null ? 0 : str.hashCode()) * 31, this.b, 31), 31), 31, this.d), 31, this.e);
        Long l = this.f;
        int hashCode = (h + (l == null ? 0 : l.hashCode())) * 31;
        EnumC3257cC enumC3257cC = this.g;
        int hashCode2 = (hashCode + (enumC3257cC == null ? 0 : enumC3257cC.hashCode())) * 31;
        Long l2 = this.h;
        return hashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "StreamResult(text=" + this.a + ", provider=" + this.b + ", trouble=" + this.c + ", transient=" + this.d + ", truncated=" + this.e + ", rateLimitedAllMs=" + this.f + ", fault=" + this.g + ", resetAtMs=" + this.h + ")";
    }
}
