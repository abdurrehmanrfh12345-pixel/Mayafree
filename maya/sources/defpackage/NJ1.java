package defpackage;

import android.os.Build;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public class NJ1 implements InterfaceC1644Pu2 {
    public static boolean c() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "HMA-L29".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean d() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "LYA-AL00".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean e() {
        return "Huawei".equalsIgnoreCase(Build.MANUFACTURER) && Arrays.asList("JNY-L21A", "JNY-L01A", "JNY-L21B", "JNY-L22A", "JNY-L02A", "JNY-L22B", "JNY-LX1").contains(Build.MODEL.toUpperCase(Locale.US));
    }

    @Override // defpackage.InterfaceC1644Pu2
    public final boolean a(InterfaceC0822Hx interfaceC0822Hx, C0254Cl c0254Cl) {
        if (c() || d()) {
            return c0254Cl == C0254Cl.f;
        }
        if ("Vivo".equalsIgnoreCase(Build.BRAND) && "vivo 1820".equalsIgnoreCase(Build.MODEL)) {
            return c0254Cl == C0254Cl.d || c0254Cl == C0254Cl.e;
        }
        if (e()) {
            return interfaceC0822Hx.c() == 0 && (c0254Cl == C0254Cl.e || c0254Cl == C0254Cl.d);
        }
        return false;
    }

    @Override // defpackage.InterfaceC1644Pu2
    public final boolean b() {
        return c() || d() || e();
    }
}
