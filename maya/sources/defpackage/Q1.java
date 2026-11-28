package defpackage;

/* loaded from: classes.dex */
public final class Q1 {
    public final boolean a;
    public final int b;

    public Q1(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q1)) {
            return false;
        }
        Q1 q1 = (Q1) obj;
        return this.a == q1.a && this.b == q1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ForgotResult(sent=" + this.a + ", expiresInSec=" + this.b + ")";
    }
}
