package defpackage;

import android.graphics.Shader;

/* loaded from: classes.dex */
public final class L62 extends AbstractC1321Ms {
    public final long a;

    public L62(long j) {
        this.a = j;
    }

    @Override // defpackage.AbstractC1321Ms
    public final void a(float f, long j, C8861yb c8861yb) {
        c8861yb.j(1.0f);
        long j2 = this.a;
        if (f != 1.0f) {
            j2 = ZK.b(ZK.d(j2) * f, j2);
        }
        c8861yb.l(j2);
        if (((Shader) c8861yb.P) != null) {
            c8861yb.p(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L62) {
            return ZK.c(this.a, ((L62) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) ZK.i(this.a)) + ')';
    }
}
