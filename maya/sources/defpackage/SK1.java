package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class SK1 implements Serializable {
    public final Object N;

    public static final Throwable a(Object obj) {
        if (obj instanceof RK1) {
            return ((RK1) obj).N;
        }
        return null;
    }

    public static final boolean b(Serializable serializable) {
        return serializable instanceof RK1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SK1) {
            return TX2.b(this.N, ((SK1) obj).N);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.N;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.N;
        if (obj instanceof RK1) {
            return ((RK1) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
