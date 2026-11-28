package defpackage;

/* loaded from: classes.dex */
public final class HS {
    public final boolean a;
    public final String b;

    public HS(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HS)) {
            return false;
        }
        HS hs = (HS) obj;
        return this.a == hs.a && TX2.b(this.b, hs.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Turn(fromUser=" + this.a + ", text=" + this.b + ")";
    }
}
