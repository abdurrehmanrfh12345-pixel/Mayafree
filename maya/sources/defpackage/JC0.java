package defpackage;

/* loaded from: classes.dex */
public final class JC0 extends LC0 {
    public final XC0 a;

    public JC0(XC0 xc0) {
        this.a = xc0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JC0) && this.a == ((JC0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Metric(metric=" + this.a + ")";
    }
}
