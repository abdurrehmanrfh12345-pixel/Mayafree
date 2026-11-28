package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* renamed from: fY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4099fY1 extends AbstractC1321Ms {
    public Shader a;
    public long b = 9205357640488583168L;

    @Override // defpackage.AbstractC1321Ms
    public final void a(float f, long j, C8861yb c8861yb) {
        Shader shader = this.a;
        if (shader == null || !C5716m02.a(this.b, j)) {
            if (C5716m02.e(j)) {
                shader = null;
                this.a = null;
                this.b = 9205357640488583168L;
            } else {
                shader = b(j);
                this.a = shader;
                this.b = j;
            }
        }
        long b = AbstractC5216k03.b(((Paint) c8861yb.O).getColor());
        long j2 = ZK.b;
        if (!ZK.c(b, j2)) {
            c8861yb.l(j2);
        }
        if (!TX2.b((Shader) c8861yb.P, shader)) {
            c8861yb.p(shader);
        }
        if (((Paint) c8861yb.O).getAlpha() / 255.0f == f) {
            return;
        }
        c8861yb.j(f);
    }

    public abstract Shader b(long j);
}
