package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Map;

/* loaded from: classes.dex */
public final class XP {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final long g;
    public final long h;
    public final Map i;

    public XP(String str, String str2, String str3, long j, String str4, String str5, long j2, long j3, Map map) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = str4;
        this.f = str5;
        this.g = j2;
        this.h = j3;
        this.i = map;
    }

    public static XP a(XP xp, String str, String str2, long j, long j2, Map map, int i) {
        String str3 = xp.a;
        String str4 = (i & 2) != 0 ? xp.b : str;
        String str5 = (i & 4) != 0 ? xp.c : str2;
        long j3 = (i & 8) != 0 ? xp.d : j;
        String str6 = xp.e;
        String str7 = xp.f;
        long j4 = xp.g;
        long j5 = (i & 128) != 0 ? xp.h : j2;
        Map map2 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? xp.i : map;
        xp.getClass();
        return new XP(str3, str4, str5, j3, str6, str7, j4, j5, map2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XP)) {
            return false;
        }
        XP xp = (XP) obj;
        return TX2.b(this.a, xp.a) && TX2.b(this.b, xp.b) && TX2.b(this.c, xp.c) && this.d == xp.d && TX2.b(this.e, xp.e) && TX2.b(this.f, xp.f) && this.g == xp.g && this.h == xp.h && TX2.b(this.i, xp.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + YK1.b(this.h, YK1.b(this.g, AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), this.e, 31), this.f, 31), 31), 31);
    }

    public final String toString() {
        return "ConnectorRecord(id=" + this.a + ", accessToken=" + this.b + ", refreshToken=" + this.c + ", expiresAtMs=" + this.d + ", accountLabel=" + this.e + ", scopes=" + this.f + ", linkedAtMs=" + this.g + ", lastUsedAtMs=" + this.h + ", extras=" + this.i + ")";
    }
}
