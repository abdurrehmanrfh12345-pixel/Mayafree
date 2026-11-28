package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class FI {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final List l;
    public final List m;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ FI(long j, long j2, String str, String str2, String str3) {
        this(str, str2, str3, "web", "index.html", j, j2, "", "", "", "", r15, r15);
        H30 h30 = H30.N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    public static FI a(FI fi, String str, String str2, String str3, long j, String str4, String str5, String str6, String str7, List list, ArrayList arrayList, int i) {
        String str8 = fi.a;
        String str9 = (i & 2) != 0 ? fi.b : str;
        String str10 = fi.c;
        String str11 = (i & 8) != 0 ? fi.d : str2;
        String str12 = (i & 16) != 0 ? fi.e : str3;
        long j2 = fi.f;
        long j3 = (i & 64) != 0 ? fi.g : j;
        String str13 = (i & 128) != 0 ? fi.h : str4;
        String str14 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? fi.i : str5;
        String str15 = (i & 512) != 0 ? fi.j : str6;
        String str16 = (i & 1024) != 0 ? fi.k : str7;
        List list2 = (i & 2048) != 0 ? fi.l : list;
        ArrayList arrayList2 = (i & 4096) != 0 ? fi.m : arrayList;
        fi.getClass();
        return new FI(str8, str9, str10, str11, str12, j2, j3, str13, str14, str15, str16, list2, arrayList2);
    }

    public final String b() {
        return this.a;
    }

    public final boolean c() {
        return TX2.b(this.d, "web");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FI)) {
            return false;
        }
        FI fi = (FI) obj;
        return TX2.b(this.a, fi.a) && TX2.b(this.b, fi.b) && TX2.b(this.c, fi.c) && TX2.b(this.d, fi.d) && TX2.b(this.e, fi.e) && this.f == fi.f && this.g == fi.g && TX2.b(this.h, fi.h) && TX2.b(this.i, fi.i) && TX2.b(this.j, fi.j) && TX2.b(this.k, fi.k) && TX2.b(this.l, fi.l) && TX2.b(this.m, fi.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + AbstractC8232w42.d(this.l, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.g, YK1.b(this.f, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31), 31), this.h, 31), this.i, 31), this.j, 31), this.k, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CodeProject(slug=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", brief=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(this.d);
        sb.append(", entry=");
        sb.append(this.e);
        sb.append(", createdAt=");
        sb.append(this.f);
        sb.append(", updatedAt=");
        sb.append(this.g);
        sb.append(", githubRepo=");
        sb.append(this.h);
        sb.append(", githubUrl=");
        sb.append(this.i);
        sb.append(", siteName=");
        sb.append(this.j);
        sb.append(", siteUrl=");
        sb.append(this.k);
        sb.append(", revisions=");
        sb.append(this.l);
        sb.append(", feedback=");
        return AbstractC5894mj.o(sb, this.m, ")");
    }

    public FI(String str, String str2, String str3, String str4, String str5, long j, long j2, String str6, String str7, String str8, String str9, List list, List list2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = j;
        this.g = j2;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = list;
        this.m = list2;
    }
}
