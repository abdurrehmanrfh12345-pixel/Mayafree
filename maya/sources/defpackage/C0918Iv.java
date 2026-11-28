package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: Iv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0918Iv extends AbstractC4100fY2 {
    public final String a;
    public final String b;
    public final boolean c;
    public final C6192nv d;
    public final long e;
    public final long f;
    public final boolean g;
    public final boolean h;
    public final int i;
    public final long j;
    public final String k;

    public C0918Iv(String str, String str2, boolean z, C6192nv c6192nv, long j, long j2, boolean z2, boolean z3, int i, long j3, String str3) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = c6192nv;
        this.e = j;
        this.f = j2;
        this.g = z2;
        this.h = z3;
        this.i = i;
        this.j = j3;
        this.k = str3;
    }

    public static C0918Iv b(C0918Iv c0918Iv, String str, boolean z, C6192nv c6192nv, long j, boolean z2, boolean z3, int i, long j2, String str2, int i2) {
        String str3 = c0918Iv.a;
        String str4 = (i2 & 2) != 0 ? c0918Iv.b : str;
        boolean z4 = (i2 & 4) != 0 ? c0918Iv.c : z;
        C6192nv c6192nv2 = (i2 & 8) != 0 ? c0918Iv.d : c6192nv;
        long j3 = c0918Iv.e;
        long j4 = (i2 & 32) != 0 ? c0918Iv.f : j;
        boolean z5 = (i2 & 64) != 0 ? c0918Iv.g : z2;
        boolean z6 = (i2 & 128) != 0 ? c0918Iv.h : z3;
        int i3 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c0918Iv.i : i;
        long j5 = (i2 & 512) != 0 ? c0918Iv.j : j2;
        String str5 = (i2 & 1024) != 0 ? c0918Iv.k : str2;
        c0918Iv.getClass();
        return new C0918Iv(str3, str4, z4, c6192nv2, j3, j4, z5, z6, i3, j5, str5);
    }

    public final String c() {
        return TX2.b(this.b, "duet") ? "duet" : this.c ? "caller" : "callee";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0918Iv)) {
            return false;
        }
        C0918Iv c0918Iv = (C0918Iv) obj;
        return TX2.b(this.a, c0918Iv.a) && TX2.b(this.b, c0918Iv.b) && this.c == c0918Iv.c && TX2.b(this.d, c0918Iv.d) && this.e == c0918Iv.e && this.f == c0918Iv.f && this.g == c0918Iv.g && this.h == c0918Iv.h && this.i == c0918Iv.i && this.j == c0918Iv.j && TX2.b(this.k, c0918Iv.k);
    }

    public final int hashCode() {
        int b = YK1.b(this.j, IB0.d(this.i, AbstractC2628Zg2.h(AbstractC2628Zg2.h(YK1.b(this.f, YK1.b(this.e, (this.d.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31, this.c)) * 31, 31), 31), 31, this.g), 31, this.h), 31), 31);
        String str = this.k;
        return b + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connected(callId=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", initiator=");
        sb.append(this.c);
        sb.append(", peer=");
        sb.append(this.d);
        sb.append(", since=");
        sb.append(this.e);
        sb.append(", lastPeerAt=");
        sb.append(this.f);
        sb.append(", peerMuted=");
        sb.append(this.g);
        sb.append(", peerSameRoom=");
        sb.append(this.h);
        sb.append(", hbSeq=");
        sb.append(this.i);
        sb.append(", lastHbAt=");
        sb.append(this.j);
        sb.append(", pendingMode=");
        return AbstractC6454oy.g(sb, this.k, ")");
    }

    public /* synthetic */ C0918Iv(String str, String str2, boolean z, C6192nv c6192nv, long j, long j2) {
        this(str, str2, z, c6192nv, j, j2, false, false, 0, 0L, null);
    }
}
