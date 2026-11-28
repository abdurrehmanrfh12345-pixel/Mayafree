package defpackage;

import java.util.List;

/* renamed from: qm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6906qm {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final List j;
    public final int k;
    public final int l;

    public C6906qm(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, List list, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = list;
        this.k = i;
        this.l = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6906qm)) {
            return false;
        }
        C6906qm c6906qm = (C6906qm) obj;
        return TX2.b(this.a, c6906qm.a) && TX2.b(this.b, c6906qm.b) && TX2.b(this.c, c6906qm.c) && TX2.b(this.d, c6906qm.d) && TX2.b(this.e, c6906qm.e) && TX2.b(this.f, c6906qm.f) && this.g == c6906qm.g && this.h == c6906qm.h && this.i == c6906qm.i && TX2.b(this.j, c6906qm.j) && this.k == c6906qm.k && this.l == c6906qm.l;
    }

    public final int hashCode() {
        return Integer.hashCode(this.l) + IB0.d(this.k, AbstractC8232w42.d(this.j, AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), 31, this.g), 31, this.h), 31, this.i), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AvatarCharacter(key=");
        sb.append(this.a);
        sb.append(", persona=");
        sb.append(this.b);
        sb.append(", label=");
        sb.append(this.c);
        sb.append(", description=");
        sb.append(this.d);
        sb.append(", appearance=");
        sb.append(this.e);
        sb.append(", minTier=");
        sb.append(this.f);
        sb.append(", adult=");
        sb.append(this.g);
        sb.append(", wallpaperOnly=");
        sb.append(this.h);
        sb.append(", scene=");
        sb.append(this.i);
        sb.append(", variants=");
        sb.append(this.j);
        sb.append(", sizeMb=");
        sb.append(this.k);
        sb.append(", order=");
        return AbstractC5894mj.m(sb, this.l, ")");
    }

    public /* synthetic */ C6906qm(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, int i, int i2, int i3) {
        this(str, str2, str3, str4, str5, str6, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? false : z2, false, H30.N, i, i2);
    }
}
