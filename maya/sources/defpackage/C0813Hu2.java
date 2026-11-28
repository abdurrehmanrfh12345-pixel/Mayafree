package defpackage;

import android.os.Build;

/* renamed from: Hu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0813Hu2 implements InterfaceC1644Pu2 {
    @Override // defpackage.InterfaceC1644Pu2
    public final boolean a(InterfaceC0822Hx interfaceC0822Hx, C0254Cl c0254Cl) {
        return ("positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL)) && interfaceC0822Hx.c() == 0 && c0254Cl == C0254Cl.c;
    }

    @Override // defpackage.InterfaceC1644Pu2
    public final boolean b() {
        return false;
    }
}
