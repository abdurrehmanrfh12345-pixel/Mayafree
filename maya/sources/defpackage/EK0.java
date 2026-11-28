package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class EK0 {
    public final String a;
    public final String b;
    public final int c;
    public final List d;
    public final int e;
    public final boolean f;
    public final String g;
    public final List h;
    public final int i;

    public EK0(String str, String str2, int i, ArrayList arrayList, int i2, boolean z, String str3, ArrayList arrayList2, int i3) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = arrayList;
        this.e = i2;
        this.f = z;
        this.g = str3;
        this.h = arrayList2;
        this.i = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EK0)) {
            return false;
        }
        EK0 ek0 = (EK0) obj;
        return TX2.b(this.a, ek0.a) && TX2.b(this.b, ek0.b) && this.c == ek0.c && TX2.b(this.d, ek0.d) && this.e == ek0.e && this.f == ek0.f && TX2.b(this.g, ek0.g) && TX2.b(this.h, ek0.h) && this.i == ek0.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + AbstractC8232w42.d(this.h, AbstractC2628Zg2.i(AbstractC2628Zg2.h(IB0.d(this.e, AbstractC8232w42.d(this.d, IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31), 31), 31, this.f), this.g, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("View(room=");
        sb.append(this.a);
        sb.append(", game=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", seats=");
        sb.append(this.d);
        sb.append(", seated=");
        sb.append(this.e);
        sb.append(", iAmHost=");
        sb.append(this.f);
        sb.append(", hostName=");
        sb.append(this.g);
        sb.append(", invites=");
        sb.append(this.h);
        sb.append(", free=");
        return AbstractC5894mj.m(sb, this.i, ")");
    }
}
