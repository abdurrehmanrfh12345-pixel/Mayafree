package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class IA0 extends KA0 {
    public static final HA0 Y = new HA0();
    public static final CA0 Z = new CA0("closed");
    public final ArrayList V;
    public String W;
    public AbstractC8504xA0 X;

    public IA0() {
        super(Y);
        this.V = new ArrayList();
        this.X = C9004zA0.N;
    }

    @Override // defpackage.KA0
    public final KA0 D() {
        g0(C9004zA0.N);
        return this;
    }

    @Override // defpackage.KA0
    public final void J(long j) {
        g0(new CA0(Long.valueOf(j)));
    }

    @Override // defpackage.KA0
    public final void P(Boolean bool) {
        if (bool == null) {
            g0(C9004zA0.N);
        } else {
            g0(new CA0(bool));
        }
    }

    @Override // defpackage.KA0
    public final void R(Number number) {
        if (number == null) {
            g0(C9004zA0.N);
            return;
        }
        if (!this.R) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        g0(new CA0(number));
    }

    @Override // defpackage.KA0
    public final void V(String str) {
        if (str == null) {
            g0(C9004zA0.N);
        } else {
            g0(new CA0(str));
        }
    }

    @Override // defpackage.KA0
    public final void W(boolean z) {
        g0(new CA0(Boolean.valueOf(z)));
    }

    @Override // defpackage.KA0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.V;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(Z);
    }

    @Override // defpackage.KA0
    public final void d() {
        C7254sA0 c7254sA0 = new C7254sA0();
        g0(c7254sA0);
        this.V.add(c7254sA0);
    }

    public final AbstractC8504xA0 f0() {
        return (AbstractC8504xA0) AbstractC6454oy.d(this.V, 1);
    }

    @Override // defpackage.KA0, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.KA0
    public final void g() {
        AA0 aa0 = new AA0();
        g0(aa0);
        this.V.add(aa0);
    }

    public final void g0(AbstractC8504xA0 abstractC8504xA0) {
        if (this.W != null) {
            if (!(abstractC8504xA0 instanceof C9004zA0) || this.T) {
                ((AA0) f0()).m(this.W, abstractC8504xA0);
            }
            this.W = null;
            return;
        }
        if (this.V.isEmpty()) {
            this.X = abstractC8504xA0;
            return;
        }
        AbstractC8504xA0 f0 = f0();
        if (!(f0 instanceof C7254sA0)) {
            throw new IllegalStateException();
        }
        ((C7254sA0) f0).m(abstractC8504xA0);
    }

    @Override // defpackage.KA0
    public final void w() {
        ArrayList arrayList = this.V;
        if (arrayList.isEmpty() || this.W != null) {
            throw new IllegalStateException();
        }
        if (!(f0() instanceof C7254sA0)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // defpackage.KA0
    public final void y() {
        ArrayList arrayList = this.V;
        if (arrayList.isEmpty() || this.W != null) {
            throw new IllegalStateException();
        }
        if (!(f0() instanceof AA0)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // defpackage.KA0
    public final void z(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.V.isEmpty() || this.W != null) {
            throw new IllegalStateException();
        }
        if (!(f0() instanceof AA0)) {
            throw new IllegalStateException();
        }
        this.W = str;
    }
}
