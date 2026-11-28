package defpackage;

/* renamed from: bh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3132bh0 extends AbstractC5387kh0 {
    public final Long f;
    public final Long g;

    public C3132bh0(Long l, Long l2) {
        super(EnumC3257cC.P);
        this.f = l;
        this.g = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3132bh0)) {
            return false;
        }
        C3132bh0 c3132bh0 = (C3132bh0) obj;
        return TX2.b(this.f, c3132bh0.f) && TX2.b(this.g, c3132bh0.g);
    }

    public final int hashCode() {
        Long l = this.f;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.g;
        return hashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "MinuteQuota(retryMs=" + this.f + ", limit=" + this.g + ")";
    }
}
