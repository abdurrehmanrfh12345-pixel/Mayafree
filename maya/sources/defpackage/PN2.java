package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes.dex */
public abstract class PN2 {
    public static final VG a = new VG(null, null, null);
    public static VG b;

    public static final void a(InterfaceC2712a10 interfaceC2712a10, long j, long j2, long j3, float f) {
        InterfaceC2489Xy t = interfaceC2712a10.F().t();
        Paint paint = (Paint) OS2.a().O;
        paint.setAntiAlias(true);
        paint.setColor(AbstractC5216k03.j(j3));
        paint.setMaskFilter(new BlurMaskFilter(f, BlurMaskFilter.Blur.NORMAL));
        Canvas canvas = I9.a;
        ((H9) t).a.drawRoundRect(C7891ui1.e(j), C7891ui1.f(j), C7891ui1.e(j) + C5716m02.d(interfaceC2712a10.d()), C5716m02.b(interfaceC2712a10.d()) + C7891ui1.f(j), AbstractC4579hT.b(j2), AbstractC4579hT.c(j2), paint);
    }

    public static final long b(float f, long j) {
        return AbstractC5216k03.a(BU2.k(ZK.h(j) * f, 0.0f, 1.0f), BU2.k(ZK.g(j) * f, 0.0f, 1.0f), BU2.k(ZK.e(j) * f, 0.0f, 1.0f), 1.0f, C6048nL.c);
    }
}
