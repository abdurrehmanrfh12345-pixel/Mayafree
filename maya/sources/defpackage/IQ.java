package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class IQ {
    public static final IQ i = new IQ(1, false, false, false, false, -1, -1, M30.N);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final Set h;

    public IQ(int i2, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        this.a = i2;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j;
        this.g = j2;
        this.h = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !IQ.class.equals(obj.getClass())) {
            return false;
        }
        IQ iq = (IQ) obj;
        if (this.b == iq.b && this.c == iq.c && this.d == iq.d && this.e == iq.e && this.f == iq.f && this.g == iq.g && this.a == iq.a) {
            return TX2.b(this.h, iq.h);
        }
        return false;
    }

    public final int hashCode() {
        int C = ((((((((AbstractC8195vw.C(this.a) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (C + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return this.h.hashCode() + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + AT0.s(this.a) + ", requiresCharging=" + this.b + ", requiresDeviceIdle=" + this.c + ", requiresBatteryNotLow=" + this.d + ", requiresStorageNotLow=" + this.e + ", contentTriggerUpdateDelayMillis=" + this.f + ", contentTriggerMaxDelayMillis=" + this.g + ", contentUriTriggers=" + this.h + ", }";
    }

    public IQ(IQ iq) {
        this.b = iq.b;
        this.c = iq.c;
        this.a = iq.a;
        this.d = iq.d;
        this.e = iq.e;
        this.h = iq.h;
        this.f = iq.f;
        this.g = iq.g;
    }
}
