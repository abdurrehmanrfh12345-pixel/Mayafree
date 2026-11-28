package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public final class AD0 {
    public static final byte[] h = "HASIHD01".getBytes(GC.b);
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float[] e;
    public final float f;
    public final C2026Tm0 g;

    public AD0(int i, int i2, float f, float f2, float[] fArr, float f3) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = fArr;
        this.f = f3;
        this.g = new C2026Tm0(f, i2, f2, 14591);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String format = String.format(locale, "%.4f", Arrays.copyOf(new Object[]{Float.valueOf(this.c)}, 1));
        String format2 = String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(this.d)}, 1));
        StringBuilder sb = new StringBuilder("head v2 run=");
        AbstractC8195vw.t(this.b, " bar=", format, " hi=", sb);
        sb.append(format2);
        return sb.toString();
    }
}
