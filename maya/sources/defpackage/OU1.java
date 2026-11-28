package defpackage;

/* loaded from: classes.dex */
public final class OU1 {
    public final String a;
    public final float b;

    public OU1(String str, float f) {
        this.a = str;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OU1)) {
            return false;
        }
        OU1 ou1 = (OU1) obj;
        return TX2.b(this.a, ou1.a) && Float.compare(this.b, ou1.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Hit(key=" + this.a + ", score=" + this.b + ")";
    }
}
