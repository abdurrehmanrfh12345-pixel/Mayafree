package defpackage;

/* renamed from: hh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4636hh0 extends AbstractC5387kh0 {
    public final boolean f;
    public final long g;

    public C4636hh0(long j, boolean z) {
        super(EnumC3257cC.T);
        this.f = z;
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4636hh0)) {
            return false;
        }
        C4636hh0 c4636hh0 = (C4636hh0) obj;
        return this.f == c4636hh0.f && this.g == c4636hh0.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + (Boolean.hashCode(this.f) * 31);
    }

    public final String toString() {
        return "Slow(firstByte=" + this.f + ", afterMs=" + this.g + ")";
    }
}
