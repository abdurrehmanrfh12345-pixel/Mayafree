package defpackage;

import android.view.Surface;

/* renamed from: Ql, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1709Ql {
    public final int a;
    public final Surface b;

    public C1709Ql(int i, Surface surface) {
        this.a = i;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.b = surface;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1709Ql)) {
            return false;
        }
        C1709Ql c1709Ql = (C1709Ql) obj;
        return this.a == c1709Ql.a && this.b.equals(c1709Ql.b);
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "Result{resultCode=" + this.a + ", surface=" + this.b + "}";
    }
}
