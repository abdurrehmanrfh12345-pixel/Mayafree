package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: Gu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0709Gu2 implements InterfaceC2296Wb2 {
    public static final Size T = new Size(1280, 720);
    public static final Range U = new Range(1, 60);
    public final String N;
    public final int O;
    public final C2645Zl P;
    public final Size Q;
    public final V10 R;
    public final Range S;

    public C0709Gu2(String str, int i, C2645Zl c2645Zl, Size size, V10 v10, Range range) {
        this.N = str;
        this.O = i;
        this.P = c2645Zl;
        this.Q = size;
        this.R = v10;
        this.S = range;
    }

    @Override // defpackage.InterfaceC2296Wb2
    public final Object get() {
        Integer num;
        Range range = C5373kd2.o;
        Range range2 = this.S;
        int intValue = !Objects.equals(range2, range) ? ((Integer) U.clamp((Integer) range2.getUpper())).intValue() : 30;
        Integer valueOf = Integer.valueOf(intValue);
        boolean equals = Objects.equals(range2, range);
        Object obj = range2;
        if (!equals) {
            obj = "<UNSPECIFIED>";
        }
        String.format("Default resolved frame rate: %dfps. [Expected operating range: %s]", valueOf, obj);
        Range range3 = this.P.c;
        V10 v10 = this.R;
        int i = v10.b;
        Size size = this.Q;
        int width = size.getWidth();
        Size size2 = T;
        int c = AbstractC0605Fu2.c(14000000, i, 8, intValue, 30, width, size2.getWidth(), size.getHeight(), size2.getHeight(), range3);
        HashMap hashMap = Y10.c;
        String str = this.N;
        Map map = (Map) hashMap.get(str);
        int intValue2 = (map == null || (num = (Integer) map.get(v10)) == null) ? -1 : num.intValue();
        C2437Xl a = AbstractC0605Fu2.a(intValue2, str);
        C2229Vl d = C2333Wl.d();
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        d.a = str;
        int i2 = this.O;
        if (i2 == 0) {
            throw new NullPointerException("Null inputTimebase");
        }
        d.c = i2;
        d.d = size;
        d.i = Integer.valueOf(c);
        d.g = Integer.valueOf(intValue);
        d.b = Integer.valueOf(intValue2);
        d.f = a;
        return d.a();
    }
}
