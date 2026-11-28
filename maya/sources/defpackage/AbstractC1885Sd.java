package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;

/* renamed from: Sd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1885Sd {
    public static final AbstractC5047jL a(Bitmap bitmap) {
        AbstractC5047jL b;
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null && (b = AbstractC5798mL.b(colorSpace)) != null) {
            return b;
        }
        float[] fArr = C6048nL.a;
        return C6048nL.c;
    }

    public static final Bitmap b(int i, int i2, int i3, boolean z, AbstractC5047jL abstractC5047jL) {
        return Bitmap.createBitmap((DisplayMetrics) null, i, i2, HS2.j(i3), z, AbstractC5798mL.a(abstractC5047jL));
    }
}
