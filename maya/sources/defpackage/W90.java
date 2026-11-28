package defpackage;

/* loaded from: classes.dex */
public final class W90 {
    public final String a;
    public final int b;

    public W90(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W90)) {
            return false;
        }
        W90 w90 = (W90) obj;
        return TX2.b(this.a, w90.a) && this.b == w90.b;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Choice(title=" + this.a + ", from=" + AbstractC3830eU.p(this.b) + ")";
    }
}
