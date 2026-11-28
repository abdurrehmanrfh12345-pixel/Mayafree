package defpackage;

/* loaded from: classes.dex */
public final class DK1 {
    public final String a;
    public final boolean b;

    public DK1(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DK1)) {
            return false;
        }
        DK1 dk1 = (DK1) obj;
        return TX2.b(this.a, dk1.a) && this.b == dk1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Accepted(text=" + this.a + ", table=" + this.b + ")";
    }
}
