package defpackage;

/* renamed from: wM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8303wM1 {
    public float a = 0.0f;
    public boolean b = true;
    public AbstractC2127Ul1 c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8303wM1)) {
            return false;
        }
        C8303wM1 c8303wM1 = (C8303wM1) obj;
        return Float.compare(this.a, c8303wM1.a) == 0 && this.b == c8303wM1.b && TX2.b(this.c, c8303wM1.c) && TX2.b(null, null);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(Float.hashCode(this.a) * 31, 31, this.b);
        AbstractC2127Ul1 abstractC2127Ul1 = this.c;
        return (h + (abstractC2127Ul1 == null ? 0 : abstractC2127Ul1.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ", flowLayoutData=null)";
    }
}
