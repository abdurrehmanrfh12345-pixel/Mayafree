package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class GA0 extends DA0 {
    public static final FA0 g0 = new FA0();
    public static final Object h0 = new Object();
    public Object[] c0;
    public int d0;
    public String[] e0;
    public int[] f0;

    public final void A0(Object obj) {
        int i = this.d0;
        Object[] objArr = this.c0;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.c0 = Arrays.copyOf(objArr, i2);
            this.f0 = Arrays.copyOf(this.f0, i2);
            this.e0 = (String[]) Arrays.copyOf(this.e0, i2);
        }
        Object[] objArr2 = this.c0;
        int i3 = this.d0;
        this.d0 = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // defpackage.DA0
    public final String D() {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.d0;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.c0;
            Object obj = objArr[i];
            if (obj instanceof C7254sA0) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    sb.append('[');
                    sb.append(this.f0[i]);
                    sb.append(']');
                }
            } else if ((obj instanceof AA0) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append('.');
                String str = this.e0[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    @Override // defpackage.DA0
    public final boolean G() {
        EA0 s0 = s0();
        return (s0 == EA0.Q || s0 == EA0.O) ? false : true;
    }

    @Override // defpackage.DA0
    public final boolean P() {
        w0(EA0.U);
        boolean e = ((CA0) z0()).e();
        int i = this.d0;
        if (i > 0) {
            int[] iArr = this.f0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return e;
    }

    @Override // defpackage.DA0
    public final int R() {
        EA0 s0 = s0();
        EA0 ea0 = EA0.T;
        if (s0 != ea0 && s0 != EA0.S) {
            throw new IllegalStateException("Expected " + ea0 + " but was " + s0 + x0());
        }
        CA0 ca0 = (CA0) y0();
        int intValue = ca0.N instanceof Number ? ca0.k().intValue() : Integer.parseInt(ca0.l());
        z0();
        int i = this.d0;
        if (i > 0) {
            int[] iArr = this.f0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return intValue;
    }

    @Override // defpackage.DA0
    public final String V() {
        w0(EA0.R);
        Map.Entry entry = (Map.Entry) ((Iterator) y0()).next();
        String str = (String) entry.getKey();
        this.e0[this.d0 - 1] = str;
        A0(entry.getValue());
        return str;
    }

    @Override // defpackage.DA0
    public final void c() {
        w0(EA0.N);
        A0(((C7254sA0) y0()).N.iterator());
        this.f0[this.d0 - 1] = 0;
    }

    @Override // defpackage.DA0
    public final void c0() {
        w0(EA0.V);
        z0();
        int i = this.d0;
        if (i > 0) {
            int[] iArr = this.f0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // defpackage.DA0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c0 = new Object[]{h0};
        this.d0 = 1;
    }

    @Override // defpackage.DA0
    public final void d() {
        w0(EA0.P);
        A0(((C3537dJ0) ((AA0) y0()).N.entrySet()).iterator());
    }

    @Override // defpackage.DA0
    public final String g0() {
        EA0 s0 = s0();
        EA0 ea0 = EA0.S;
        if (s0 != ea0 && s0 != EA0.T) {
            throw new IllegalStateException("Expected " + ea0 + " but was " + s0 + x0());
        }
        String l = ((CA0) z0()).l();
        int i = this.d0;
        if (i > 0) {
            int[] iArr = this.f0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return l;
    }

    @Override // defpackage.DA0
    public final EA0 s0() {
        if (this.d0 == 0) {
            return EA0.W;
        }
        Object y0 = y0();
        if (y0 instanceof Iterator) {
            boolean z = this.c0[this.d0 - 2] instanceof AA0;
            Iterator it = (Iterator) y0;
            if (!it.hasNext()) {
                return z ? EA0.Q : EA0.O;
            }
            if (z) {
                return EA0.R;
            }
            A0(it.next());
            return s0();
        }
        if (y0 instanceof AA0) {
            return EA0.P;
        }
        if (y0 instanceof C7254sA0) {
            return EA0.N;
        }
        if (!(y0 instanceof CA0)) {
            if (y0 instanceof C9004zA0) {
                return EA0.V;
            }
            if (y0 == h0) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        Serializable serializable = ((CA0) y0).N;
        if (serializable instanceof String) {
            return EA0.S;
        }
        if (serializable instanceof Boolean) {
            return EA0.U;
        }
        if (serializable instanceof Number) {
            return EA0.T;
        }
        throw new AssertionError();
    }

    @Override // defpackage.DA0
    public final String toString() {
        return GA0.class.getSimpleName() + x0();
    }

    @Override // defpackage.DA0
    public final void w() {
        w0(EA0.O);
        z0();
        z0();
        int i = this.d0;
        if (i > 0) {
            int[] iArr = this.f0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public final void w0(EA0 ea0) {
        if (s0() == ea0) {
            return;
        }
        throw new IllegalStateException("Expected " + ea0 + " but was " + s0() + x0());
    }

    public final String x0() {
        return " at path " + D();
    }

    @Override // defpackage.DA0
    public final void y() {
        w0(EA0.Q);
        z0();
        z0();
        int i = this.d0;
        if (i > 0) {
            int[] iArr = this.f0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public final Object y0() {
        return this.c0[this.d0 - 1];
    }

    public final Object z0() {
        Object[] objArr = this.c0;
        int i = this.d0 - 1;
        this.d0 = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }
}
