package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: pJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6540pJ {
    public final List a;
    public final List b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final CI g;
    public final String h;

    public C6540pJ(List list, List list2, String str, String str2, int i, String str3, CI ci, String str4) {
        this.a = list;
        this.b = list2;
        this.c = str;
        this.d = str2;
        this.e = i;
        this.f = str3;
        this.g = ci;
        this.h = str4;
    }

    public static C6540pJ a(C6540pJ c6540pJ, ArrayList arrayList, ArrayList arrayList2, String str, String str2, int i, String str3, CI ci, String str4, int i2) {
        List list = (i2 & 1) != 0 ? c6540pJ.a : arrayList;
        List list2 = (i2 & 2) != 0 ? c6540pJ.b : arrayList2;
        String str5 = (i2 & 4) != 0 ? c6540pJ.c : str;
        String str6 = (i2 & 8) != 0 ? c6540pJ.d : str2;
        int i3 = (i2 & 16) != 0 ? c6540pJ.e : i;
        String str7 = (i2 & 32) != 0 ? c6540pJ.f : str3;
        CI ci2 = (i2 & 64) != 0 ? c6540pJ.g : ci;
        String str8 = (i2 & 128) != 0 ? c6540pJ.h : str4;
        c6540pJ.getClass();
        return new C6540pJ(list, list2, str5, str6, i3, str7, ci2, str8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6540pJ)) {
            return false;
        }
        C6540pJ c6540pJ = (C6540pJ) obj;
        return TX2.b(this.a, c6540pJ.a) && TX2.b(this.b, c6540pJ.b) && TX2.b(this.c, c6540pJ.c) && TX2.b(this.d, c6540pJ.d) && this.e == c6540pJ.e && TX2.b(this.f, c6540pJ.f) && TX2.b(this.g, c6540pJ.g) && TX2.b(this.h, c6540pJ.h);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(IB0.d(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31), 31), this.f, 31);
        CI ci = this.g;
        return this.h.hashCode() + ((i + (ci == null ? 0 : ci.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(notes=");
        sb.append(this.a);
        sb.append(", events=");
        sb.append(this.b);
        sb.append(", resumeHint=");
        sb.append(this.c);
        sb.append(", lastRequest=");
        sb.append(this.d);
        sb.append(", runs=");
        sb.append(this.e);
        sb.append(", pendingAsk=");
        sb.append(this.f);
        sb.append(", plan=");
        sb.append(this.g);
        sb.append(", stoppedBy=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }
}
