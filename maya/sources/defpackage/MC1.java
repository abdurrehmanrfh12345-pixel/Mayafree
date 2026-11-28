package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MC1 {
    public final C1476Oe2 a;
    public final Rect b;
    public final int c;
    public final int d;
    public final Matrix e;
    public final WJ1 f;
    public final String g;
    public final ArrayList h = new ArrayList();
    public final InterfaceFutureC8790yJ0 i;

    public MC1(C4707hz c4707hz, C1476Oe2 c1476Oe2, Rect rect, int i, int i2, Matrix matrix, WJ1 wj1, C2477Xv c2477Xv) {
        this.a = c1476Oe2;
        this.d = i2;
        this.c = i;
        this.b = rect;
        this.e = matrix;
        this.f = wj1;
        this.g = String.valueOf(c4707hz.hashCode());
        List<C8457wz> list = c4707hz.a;
        Objects.requireNonNull(list);
        for (C8457wz c8457wz : list) {
            ArrayList arrayList = this.h;
            c8457wz.getClass();
            arrayList.add(0);
        }
        this.i = c2477Xv;
    }
}
