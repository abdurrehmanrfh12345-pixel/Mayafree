package defpackage;

import android.os.Build;
import androidx.compose.foundation.MagnifierElement;

/* renamed from: aP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2809aP0 {
    public static final AT1 a = new AT1("MagnifierPositionInRoot");

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static InterfaceC0216Cb1 b(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC8447ww1 interfaceC8447ww1) {
        return a() ? new MagnifierElement(interfaceC0543Ff0, null, interfaceC0543Ff02, Float.NaN, true, 9205357640488583168L, Float.NaN, Float.NaN, true, interfaceC8447ww1) : C9113zb1.b;
    }
}
