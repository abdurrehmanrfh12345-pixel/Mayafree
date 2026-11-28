package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* renamed from: z12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8970z12 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;
    public final int j;
    public final boolean k;
    public final String l;
    public final List m;
    public final Boolean n;
    public final long o;

    public /* synthetic */ C8970z12(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i, boolean z2, String str9, ArrayList arrayList, int i2) {
        this(str, str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, str6, (i2 & 64) != 0 ? "esp32" : str7, str8, (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? false : z, i, (i2 & 1024) != 0 ? false : z2, (i2 & 2048) != 0 ? "" : str9, arrayList, null, 0L);
    }

    public static C8970z12 a(C8970z12 c8970z12, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, boolean z2, String str7, List list, Boolean bool, long j, int i2) {
        String str8 = c8970z12.a;
        String str9 = (i2 & 2) != 0 ? c8970z12.b : str;
        String str10 = (i2 & 4) != 0 ? c8970z12.c : str2;
        String str11 = (i2 & 8) != 0 ? c8970z12.d : str3;
        String str12 = (i2 & 16) != 0 ? c8970z12.e : str4;
        String str13 = (i2 & 32) != 0 ? c8970z12.f : str5;
        String str14 = c8970z12.g;
        String str15 = (i2 & 128) != 0 ? c8970z12.h : str6;
        boolean z3 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c8970z12.i : z;
        int i3 = (i2 & 512) != 0 ? c8970z12.j : i;
        boolean z4 = (i2 & 1024) != 0 ? c8970z12.k : z2;
        String str16 = (i2 & 2048) != 0 ? c8970z12.l : str7;
        List list2 = (i2 & 4096) != 0 ? c8970z12.m : list;
        Boolean bool2 = (i2 & 8192) != 0 ? c8970z12.n : bool;
        long j2 = (i2 & 16384) != 0 ? c8970z12.o : j;
        c8970z12.getClass();
        return new C8970z12(str8, str9, str10, str11, str12, str13, str14, str15, z3, i3, z4, str16, list2, bool2, j2);
    }

    public final String b() {
        String str = this.c;
        if (AbstractC2396Xa2.p(str)) {
            str = this.b;
        }
        return AbstractC2396Xa2.p(str) ? this.a : str;
    }

    public final boolean c() {
        return (AbstractC2396Xa2.p(this.h) ^ true) && !this.i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c2, code lost:
    
        if (r1 != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d() {
        int[] iArr;
        int i;
        boolean z = true;
        boolean z2 = !AbstractC2396Xa2.p(this.h);
        if (this.i) {
            return 2;
        }
        if (z2) {
            return 1;
        }
        int i2 = this.j;
        if (i2 < 3) {
            if (1 > i2 || i2 >= 3) {
                List<String> d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.X("V", AbstractC1564Pa2.X("v", AbstractC1564Pa2.s0(this.f).toString())), new char[]{'.'}, 0, 6);
                ArrayList arrayList = new ArrayList(UK.t(d0, 10));
                for (String str : d0) {
                    int length = str.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            break;
                        }
                        if (!Character.isDigit(str.charAt(i3))) {
                            str = str.substring(0, i3);
                            break;
                        }
                        i3++;
                    }
                    arrayList.add(AbstractC2292Wa2.k(10, str));
                }
                if (arrayList.isEmpty() || arrayList.get(0) == null) {
                    iArr = null;
                } else {
                    iArr = new int[3];
                    for (int i4 = 0; i4 < 3; i4++) {
                        Integer num = (Integer) SK.N(i4, arrayList);
                        iArr[i4] = num != null ? num.intValue() : 0;
                    }
                }
                if (iArr != null) {
                    int[] iArr2 = {1, 5, 0};
                    int i5 = 0;
                    while (true) {
                        if (i5 >= 3) {
                            i = 0;
                            break;
                        }
                        int i6 = iArr[i5];
                        int i7 = iArr2[i5];
                        if (i6 != i7) {
                            i = TX2.c(i6, i7);
                            break;
                        }
                        i5++;
                    }
                    z = i >= 0;
                }
            }
            return 4;
        }
        return 3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8970z12)) {
            return false;
        }
        C8970z12 c8970z12 = (C8970z12) obj;
        return TX2.b(this.a, c8970z12.a) && TX2.b(this.b, c8970z12.b) && TX2.b(this.c, c8970z12.c) && TX2.b(this.d, c8970z12.d) && TX2.b(this.e, c8970z12.e) && TX2.b(this.f, c8970z12.f) && TX2.b(this.g, c8970z12.g) && TX2.b(this.h, c8970z12.h) && this.i == c8970z12.i && this.j == c8970z12.j && this.k == c8970z12.k && TX2.b(this.l, c8970z12.l) && TX2.b(this.m, c8970z12.m) && TX2.b(this.n, c8970z12.n) && this.o == c8970z12.o;
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.m, AbstractC2628Zg2.i(AbstractC2628Zg2.h(IB0.d(this.j, AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), 31, this.i), 31), 31, this.k), this.l, 31), 31);
        Boolean bool = this.n;
        return Long.hashCode(this.o) + ((d + (bool == null ? 0 : bool.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmartDevice(deviceId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", customName=");
        sb.append(this.c);
        sb.append(", room=");
        sb.append(this.d);
        sb.append(", lastKnownIp=");
        sb.append(this.e);
        sb.append(", firmware=");
        sb.append(this.f);
        sb.append(", model=");
        sb.append(this.g);
        sb.append(", accessKey=");
        sb.append(this.h);
        sb.append(", keyRefused=");
        sb.append(this.i);
        sb.append(", protocol=");
        sb.append(this.j);
        sb.append(", passwordDefault=");
        sb.append(this.k);
        sb.append(", bleAddress=");
        sb.append(this.l);
        sb.append(", channels=");
        sb.append(this.m);
        sb.append(", genuine=");
        sb.append(this.n);
        sb.append(", genuineCheckedAt=");
        return AbstractC5894mj.h(this.o, ")", sb);
    }

    public C8970z12(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i, boolean z2, String str9, List list, Boolean bool, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = z;
        this.j = i;
        this.k = z2;
        this.l = str9;
        this.m = list;
        this.n = bool;
        this.o = j;
    }
}
