package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: wi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8389wi {
    public final int a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;

    public C8389wi(int i, long j, long j2, int i2, int i3, long j3, long j4, long j5, long j6) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = i2;
        this.e = i3;
        this.f = j3;
        this.g = j4;
        this.h = j5;
        this.i = j6;
    }

    public static C8389wi a(C8389wi c8389wi, int i, long j, long j2, int i2, int i3, long j3, long j4, long j5, long j6, int i4) {
        return new C8389wi((i4 & 1) != 0 ? c8389wi.a : i, (i4 & 2) != 0 ? c8389wi.b : j, (i4 & 4) != 0 ? c8389wi.c : j2, (i4 & 8) != 0 ? c8389wi.d : i2, (i4 & 16) != 0 ? c8389wi.e : i3, (i4 & 32) != 0 ? c8389wi.f : j3, (i4 & 64) != 0 ? c8389wi.g : j4, (i4 & 128) != 0 ? c8389wi.h : j5, (i4 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c8389wi.i : j6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8389wi)) {
            return false;
        }
        C8389wi c8389wi = (C8389wi) obj;
        return this.a == c8389wi.a && this.b == c8389wi.b && this.c == c8389wi.c && this.d == c8389wi.d && this.e == c8389wi.e && this.f == c8389wi.f && this.g == c8389wi.g && this.h == c8389wi.h && this.i == c8389wi.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + YK1.b(this.h, YK1.b(this.g, YK1.b(this.f, IB0.d(this.e, IB0.d(this.d, YK1.b(this.c, YK1.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(blocked=");
        sb.append(this.a);
        sb.append(", lastBlockedAt=");
        sb.append(this.b);
        sb.append(", noticeAt=");
        sb.append(this.c);
        sb.append(", notices=");
        sb.append(this.d);
        sb.append(", dismissals=");
        sb.append(this.e);
        sb.append(", tappedAt=");
        sb.append(this.f);
        sb.append(", cardTracedAt=");
        sb.append(this.g);
        sb.append(", becameDefaultAt=");
        sb.append(this.h);
        sb.append(", declinedAt=");
        return AbstractC5894mj.h(this.i, ")", sb);
    }
}
