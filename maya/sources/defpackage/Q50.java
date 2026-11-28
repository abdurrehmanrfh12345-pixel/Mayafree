package defpackage;

import android.os.Build;

/* loaded from: classes.dex */
public class Q50 implements InterfaceC1644Pu2 {
    public static boolean c() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J710MN".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    public static boolean d() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-G610M".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    @Override // defpackage.InterfaceC1644Pu2
    public final boolean a(InterfaceC0822Hx interfaceC0822Hx, C0254Cl c0254Cl) {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J400G".equalsIgnoreCase(Build.MODEL) ? c0254Cl == C0254Cl.e || c0254Cl == C0254Cl.f : (d() || c()) && c0254Cl == C0254Cl.e;
    }
}
