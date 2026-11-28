package defpackage;

import java.util.Set;

/* renamed from: Xe0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2410Xe0 {
    public final String a;
    public final Double b;
    public final Double c;
    public final Double d;
    public final int e;
    public final Set f;
    public final Set g;
    public final Set h;
    public final String i;
    public final boolean j;
    public final Double k;
    public final Double l;

    public C2410Xe0(String str, Double d, Double d2, Double d3, int i, Set set, Set set2, Set set3, String str2, boolean z, Double d4, Double d5) {
        this.a = str;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = i;
        this.f = set;
        this.g = set2;
        this.h = set3;
        this.i = str2;
        this.j = z;
        this.k = d4;
        this.l = d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2410Xe0)) {
            return false;
        }
        C2410Xe0 c2410Xe0 = (C2410Xe0) obj;
        return TX2.b(this.a, c2410Xe0.a) && TX2.b(this.b, c2410Xe0.b) && TX2.b(this.c, c2410Xe0.c) && TX2.b(this.d, c2410Xe0.d) && this.e == c2410Xe0.e && TX2.b(this.f, c2410Xe0.f) && TX2.b(this.g, c2410Xe0.g) && TX2.b(this.h, c2410Xe0.h) && TX2.b(this.i, c2410Xe0.i) && this.j == c2410Xe0.j && TX2.b(this.k, c2410Xe0.k) && TX2.b(this.l, c2410Xe0.l);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int hashCode3 = (hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.d;
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.i((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + IB0.d(this.e, (hashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31, 31)) * 31)) * 31)) * 31, this.i, 31), 31, this.j);
        Double d4 = this.k;
        int hashCode4 = (h + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.l;
        return hashCode4 + (d5 != null ? d5.hashCode() : 0);
    }

    public final String toString() {
        return "Entry(id=" + this.a + ", promptPrice=" + this.b + ", completionPrice=" + this.c + ", requestPrice=" + this.d + ", context=" + this.e + ", inputs=" + this.f + ", outputs=" + this.g + ", params=" + this.h + ", expires=" + this.i + ", mustReason=" + this.j + ", intelligence=" + this.k + ", agentic=" + this.l + ")";
    }
}
