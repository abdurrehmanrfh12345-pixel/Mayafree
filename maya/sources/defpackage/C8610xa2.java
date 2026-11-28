package defpackage;

import java.util.List;

/* renamed from: xa2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8610xa2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final List f;
    public final String g;
    public final String h;

    public C8610xa2(String str, String str2, String str3, String str4, long j, List list, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = list;
        this.g = str5;
        this.h = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8610xa2)) {
            return false;
        }
        C8610xa2 c8610xa2 = (C8610xa2) obj;
        return TX2.b(this.a, c8610xa2.a) && TX2.b(this.b, c8610xa2.b) && TX2.b(this.c, c8610xa2.c) && TX2.b(this.d, c8610xa2.d) && this.e == c8610xa2.e && TX2.b(this.f, c8610xa2.f) && TX2.b(this.g, c8610xa2.g) && TX2.b(this.h, c8610xa2.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC2628Zg2.i(AbstractC8232w42.d(this.f, YK1.b(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoredPerson(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", role=");
        sb.append(this.c);
        sb.append(", model=");
        sb.append(this.d);
        sb.append(", createdAt=");
        sb.append(this.e);
        sb.append(", prints=");
        sb.append(this.f);
        sb.append(", contactName=");
        sb.append(this.g);
        sb.append(", phone=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }
}
