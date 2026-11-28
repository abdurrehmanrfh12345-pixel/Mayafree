package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* renamed from: qR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6823qR0 {
    public final int a;
    public final String b;
    public final DR c;
    public final EnumC7821uR d;
    public final String e;
    public final int f;
    public final String g;
    public final String h;
    public final long i;
    public final int j;
    public final int k;
    public final String l;
    public final List m;
    public final int n;
    public final String o;

    public C6823qR0(int i, String str, DR dr, EnumC7821uR enumC7821uR, String str2, int i2, String str3, String str4, long j, int i3, int i4, String str5, List list, int i5, String str6, int i6) {
        DR dr2 = (i6 & 4) != 0 ? DR.Q : dr;
        EnumC7821uR enumC7821uR2 = (i6 & 8) != 0 ? EnumC7821uR.Q : enumC7821uR;
        String str7 = (i6 & 16) != 0 ? "" : str2;
        int i7 = (i6 & 32) != 0 ? 0 : i2;
        String str8 = (i6 & 64) != 0 ? "" : str3;
        String str9 = (i6 & 128) != 0 ? "" : str4;
        long j2 = (i6 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0L : j;
        int i8 = (i6 & 512) != 0 ? 30 : i3;
        int i9 = (i6 & 1024) != 0 ? 6 : i4;
        String str10 = (i6 & 2048) != 0 ? "" : str5;
        List list2 = (i6 & 4096) != 0 ? H30.N : list;
        int i10 = (i6 & 8192) != 0 ? 0 : i5;
        String str11 = (i6 & 16384) == 0 ? str6 : "";
        this.a = i;
        this.b = str;
        this.c = dr2;
        this.d = enumC7821uR2;
        this.e = str7;
        this.f = i7;
        this.g = str8;
        this.h = str9;
        this.i = j2;
        this.j = i8;
        this.k = i9;
        this.l = str10;
        this.m = list2;
        this.n = i10;
        this.o = str11;
    }

    public final String a() {
        String str;
        int i = this.a;
        int C = AbstractC8195vw.C(i);
        String str2 = this.b;
        if (C != 4) {
            str = C != 5 ? C != 10 ? C != 11 ? AbstractC3830eU.j(AbstractC3637di0.e(i), ": ", str2) : "Trend ideas" : "Competitor research: ".concat(AbstractC1564Pa2.p0(50, SK.R(this.m, ", ", null, null, null, 62))) : AbstractC5894mj.m(new StringBuilder(), this.f, " din ka content calendar");
        } else {
            if (AbstractC2396Xa2.p(str2)) {
                str2 = AbstractC1564Pa2.p0(40, this.h);
            }
            str = "Repurpose: " + ((Object) str2);
        }
        return AbstractC1564Pa2.p0(90, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6823qR0)) {
            return false;
        }
        C6823qR0 c6823qR0 = (C6823qR0) obj;
        return this.a == c6823qR0.a && TX2.b(this.b, c6823qR0.b) && this.c == c6823qR0.c && this.d == c6823qR0.d && TX2.b(this.e, c6823qR0.e) && this.f == c6823qR0.f && TX2.b(this.g, c6823qR0.g) && TX2.b(this.h, c6823qR0.h) && this.i == c6823qR0.i && this.j == c6823qR0.j && this.k == c6823qR0.k && TX2.b(this.l, c6823qR0.l) && TX2.b(this.m, c6823qR0.m) && this.n == c6823qR0.n && TX2.b(this.o, c6823qR0.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + IB0.d(this.n, AbstractC8232w42.d(this.m, AbstractC2628Zg2.i(IB0.d(this.k, IB0.d(this.j, YK1.b(this.i, AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.f, AbstractC2628Zg2.i((this.d.hashCode() + ((this.c.hashCode() + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31)) * 31)) * 31, this.e, 31), 31), this.g, 31), this.h, 31), 31), 31), 31), this.l, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MarketingJob(kind=");
        sb.append(AbstractC3637di0.s(this.a));
        sb.append(", topic=");
        sb.append(this.b);
        sb.append(", platform=");
        sb.append(this.c);
        sb.append(", contentKind=");
        sb.append(this.d);
        sb.append(", pillar=");
        sb.append(this.e);
        sb.append(", days=");
        sb.append(this.f);
        sb.append(", budget=");
        sb.append(this.g);
        sb.append(", source=");
        sb.append(this.h);
        sb.append(", itemId=");
        sb.append(this.i);
        sb.append(", reelSeconds=");
        sb.append(this.j);
        sb.append(", slideCount=");
        sb.append(this.k);
        sb.append(", location=");
        sb.append(this.l);
        sb.append(", targets=");
        sb.append(this.m);
        sb.append(", rating=");
        sb.append(this.n);
        sb.append(", tone=");
        return AbstractC6454oy.g(sb, this.o, ")");
    }
}
