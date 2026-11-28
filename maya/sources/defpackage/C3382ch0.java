package defpackage;

/* renamed from: ch0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3382ch0 extends AbstractC5387kh0 {
    public final int f;
    public final boolean g;

    public C3382ch0(int i, boolean z) {
        super(EnumC3257cC.W);
        this.f = i;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3382ch0)) {
            return false;
        }
        C3382ch0 c3382ch0 = (C3382ch0) obj;
        return this.f == c3382ch0.f && this.g == c3382ch0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + (Integer.hashCode(this.f) * 31);
    }

    public final String toString() {
        return "ModelGone(status=" + this.f + ", notOnTier=" + this.g + ")";
    }
}
