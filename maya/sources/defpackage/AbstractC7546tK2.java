package defpackage;

import java.util.Map;
import java.util.Set;

/* renamed from: tK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7546tK2 {
    public transient XJ2 N;
    public transient TJ2 O;

    public final Map a() {
        TJ2 tj2 = this.O;
        if (tj2 != null) {
            return tj2;
        }
        C8046vK2 c8046vK2 = (C8046vK2) this;
        TJ2 tj22 = new TJ2(c8046vK2, c8046vK2.P);
        this.O = tj22;
        return tj22;
    }

    public final Set b() {
        XJ2 xj2 = this.N;
        if (xj2 != null) {
            return xj2;
        }
        C8046vK2 c8046vK2 = (C8046vK2) this;
        XJ2 xj22 = new XJ2(c8046vK2, (UK2) c8046vK2.P);
        this.N = xj22;
        return xj22;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7546tK2) {
            return a().equals(((AbstractC7546tK2) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
