package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class VC0 {
    public final long a;
    public final long b;
    public final Map c;
    public final Double d;
    public final Double e;
    public final Double f;
    public final Double g;
    public final List h;
    public final List i;

    public VC0(long j, long j2, LinkedHashMap linkedHashMap, Double d, Double d2, Double d3, Double d4, List list, ArrayList arrayList) {
        this.a = j;
        this.b = j2;
        this.c = linkedHashMap;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = d4;
        this.h = list;
        this.i = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VC0)) {
            return false;
        }
        VC0 vc0 = (VC0) obj;
        return this.a == vc0.a && this.b == vc0.b && TX2.b(this.c, vc0.c) && TX2.b(this.d, vc0.d) && TX2.b(this.e, vc0.e) && TX2.b(this.f, vc0.f) && TX2.b(this.g, vc0.g) && TX2.b(this.h, vc0.h) && TX2.b(this.i, vc0.i);
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + YK1.b(this.b, Long.hashCode(this.a) * 31, 31)) * 31;
        Double d = this.d;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.e;
        int hashCode3 = (hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f;
        int hashCode4 = (hashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.g;
        return this.i.hashCode() + AbstractC8232w42.d(this.h, (hashCode4 + (d4 != null ? d4.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Summary(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", totals=");
        sb.append(this.c);
        sb.append(", cpl=");
        sb.append(this.d);
        sb.append(", cpa=");
        sb.append(this.e);
        sb.append(", conversionRate=");
        sb.append(this.f);
        sb.append(", leadRate=");
        sb.append(this.g);
        sb.append(", sources=");
        sb.append(this.h);
        sb.append(", straddling=");
        return AbstractC5894mj.o(sb, this.i, ")");
    }
}
