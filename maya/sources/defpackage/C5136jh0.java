package defpackage;

/* renamed from: jh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5136jh0 extends AbstractC5387kh0 {
    public final Long f;

    public C5136jh0(Long l) {
        super(EnumC3257cC.R);
        this.f = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5136jh0) && TX2.b(this.f, ((C5136jh0) obj).f);
    }

    public final int hashCode() {
        Long l = this.f;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        return "UnknownQuota(retryMs=" + this.f + ")";
    }
}
