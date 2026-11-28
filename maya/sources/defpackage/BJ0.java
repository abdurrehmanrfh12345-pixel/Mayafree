package defpackage;

/* loaded from: classes.dex */
public final class BJ0 extends CJ0 {
    public final C9083zU a;

    public BJ0(C9083zU c9083zU) {
        this.a = c9083zU;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || BJ0.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((BJ0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (BJ0.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.a + '}';
    }
}
