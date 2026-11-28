package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: yO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8811yO1 {
    public final long a;
    public final EnumC8561xO1 b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final String i;
    public final long j;
    public final long k;
    public final long l;
    public final boolean m;
    public final boolean n;
    public final boolean o;

    public C8811yO1(long j, EnumC8561xO1 enumC8561xO1, String str, long j2, long j3, long j4, long j5, int i, String str2, long j6, long j7, long j8, boolean z, boolean z2, boolean z3) {
        this.a = j;
        this.b = enumC8561xO1;
        this.c = str;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = i;
        this.i = str2;
        this.j = j6;
        this.k = j7;
        this.l = j8;
        this.m = z;
        this.n = z2;
        this.o = z3;
    }

    public static C8811yO1 a(C8811yO1 c8811yO1, long j, long j2, long j3, int i, String str, long j4, long j5, long j6, boolean z, boolean z2, int i2) {
        long j7 = (i2 & 1) != 0 ? c8811yO1.a : j;
        EnumC8561xO1 enumC8561xO1 = c8811yO1.b;
        String str2 = c8811yO1.c;
        long j8 = (i2 & 8) != 0 ? c8811yO1.d : j2;
        long j9 = c8811yO1.e;
        long j10 = c8811yO1.f;
        long j11 = (i2 & 64) != 0 ? c8811yO1.g : j3;
        int i3 = (i2 & 128) != 0 ? c8811yO1.h : i;
        String str3 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c8811yO1.i : str;
        long j12 = (i2 & 512) != 0 ? c8811yO1.j : j4;
        long j13 = (i2 & 1024) != 0 ? c8811yO1.k : j5;
        long j14 = (i2 & 2048) != 0 ? c8811yO1.l : j6;
        boolean z3 = (i2 & 4096) != 0 ? c8811yO1.m : z;
        boolean z4 = c8811yO1.n;
        boolean z5 = (i2 & 16384) != 0 ? c8811yO1.o : z2;
        c8811yO1.getClass();
        return new C8811yO1(j7, enumC8561xO1, str2, j8, j9, j10, j11, i3, str3, j12, j13, j14, z3, z4, z5);
    }

    public final boolean b() {
        return this.e > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8811yO1)) {
            return false;
        }
        C8811yO1 c8811yO1 = (C8811yO1) obj;
        return this.a == c8811yO1.a && this.b == c8811yO1.b && TX2.b(this.c, c8811yO1.c) && this.d == c8811yO1.d && this.e == c8811yO1.e && this.f == c8811yO1.f && this.g == c8811yO1.g && this.h == c8811yO1.h && TX2.b(this.i, c8811yO1.i) && this.j == c8811yO1.j && this.k == c8811yO1.k && this.l == c8811yO1.l && this.m == c8811yO1.m && this.n == c8811yO1.n && this.o == c8811yO1.o;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.o) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(YK1.b(this.l, YK1.b(this.k, YK1.b(this.j, AbstractC2628Zg2.i(IB0.d(this.h, YK1.b(this.g, YK1.b(this.f, YK1.b(this.e, YK1.b(this.d, AbstractC2628Zg2.i((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, this.c, 31), 31), 31), 31), 31), 31), this.i, 31), 31), 31), 31), 31, this.m), 31, this.n);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScheduledTask(id=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", dueAt=");
        sb.append(this.d);
        sb.append(", repeatMinutes=");
        sb.append(this.e);
        sb.append(", createdAt=");
        sb.append(this.f);
        sb.append(", lastRunAt=");
        sb.append(this.g);
        sb.append(", runs=");
        sb.append(this.h);
        sb.append(", lastOutcome=");
        sb.append(this.i);
        sb.append(", owedAt=");
        sb.append(this.j);
        sb.append(", startedAt=");
        sb.append(this.k);
        sb.append(", deferredAt=");
        sb.append(this.l);
        sb.append(", active=");
        sb.append(this.m);
        sb.append(", ownerProof=");
        sb.append(this.n);
        sb.append(", unlockConsent=");
        return YK1.c(sb, this.o, ")");
    }

    public /* synthetic */ C8811yO1(long j, EnumC8561xO1 enumC8561xO1, String str, long j2, long j3, long j4, boolean z, int i) {
        this(j, enumC8561xO1, str, j2, (i & 16) != 0 ? 0L : j3, j4, 0L, 0, "", 0L, 0L, 0L, true, (i & 8192) != 0 ? false : z, false);
    }
}
