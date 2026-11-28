package defpackage;

import java.util.List;

/* renamed from: lb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5615lb2 {
    public final String a;
    public final String b;
    public final List c;
    public final boolean d;
    public final EnumC3257cC e;
    public final Long f;

    public /* synthetic */ C5615lb2(String str, String str2, List list, EnumC3257cC enumC3257cC, int i) {
        this(str, str2, list, false, (i & 16) != 0 ? null : enumC3257cC, null);
    }

    public final boolean a() {
        return this.a != null;
    }

    public final Long b() {
        return this.f;
    }

    public final String c() {
        if (this.c.isEmpty()) {
            return "";
        }
        if (this.a == null) {
            return AbstractC1564Pa2.p0(400, SK.R(this.c, "; ", null, null, null, 62));
        }
        return AbstractC1564Pa2.p0(400, AbstractC5894mj.n(new StringBuilder(), this.b, " ne kiya (pehle fail: ", SK.R(this.c, "; ", null, null, null, 62), ")"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5615lb2)) {
            return false;
        }
        C5615lb2 c5615lb2 = (C5615lb2) obj;
        return TX2.b(this.a, c5615lb2.a) && TX2.b(this.b, c5615lb2.b) && TX2.b(this.c, c5615lb2.c) && this.d == c5615lb2.d && this.e == c5615lb2.e && TX2.b(this.f, c5615lb2.f);
    }

    public final int hashCode() {
        String str = this.a;
        int h = AbstractC2628Zg2.h(AbstractC8232w42.d(this.c, AbstractC2628Zg2.i((str == null ? 0 : str.hashCode()) * 31, this.b, 31), 31), 31, this.d);
        EnumC3257cC enumC3257cC = this.e;
        int hashCode = (h + (enumC3257cC == null ? 0 : enumC3257cC.hashCode())) * 31;
        Long l = this.f;
        return hashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "Detailed(text=" + this.a + ", provider=" + this.b + ", trouble=" + this.c + ", transient=" + this.d + ", fault=" + this.e + ", resetAtMs=" + this.f + ")";
    }

    public C5615lb2(String str, String str2, List list, boolean z, EnumC3257cC enumC3257cC, Long l) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = z;
        this.e = enumC3257cC;
        this.f = l;
    }
}
