package defpackage;

/* loaded from: classes.dex */
public final class NA2 extends OA2 {
    public final BB2 a;
    public final C3507dB2 b;

    public NA2(C3507dB2 c3507dB2, BB2 bb2) {
        this.a = bb2;
        this.b = c3507dB2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NA2)) {
            return false;
        }
        NA2 na2 = (NA2) obj;
        return TX2.b(this.a, na2.a) && TX2.b(this.b, na2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(snap=" + this.a + ", el=" + this.b + ")";
    }
}
