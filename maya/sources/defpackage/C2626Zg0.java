package defpackage;

/* renamed from: Zg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2626Zg0 extends AbstractC5387kh0 {
    public final Long f;

    public C2626Zg0(Long l) {
        super(EnumC3257cC.O);
        this.f = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2626Zg0) && TX2.b(this.f, ((C2626Zg0) obj).f);
    }

    public final int hashCode() {
        Long l = this.f;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        return "DayQuota(limit=" + this.f + ")";
    }
}
