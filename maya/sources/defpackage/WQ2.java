package defpackage;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* loaded from: classes2.dex */
public final class WQ2 extends CP2 {
    public final C0732Ha1 O;

    public WQ2(C0732Ha1 c0732Ha1) {
        super(4);
        this.O = c0732Ha1;
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, tQ] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, AI2] */
    @Override // defpackage.CP2
    public final Object p(Object obj) {
        SW2 sw2;
        C4412go c4412go = (C4412go) obj;
        C0732Ha1 c0732Ha1 = this.O;
        Context b = c0732Ha1.b();
        C5221k13 i = p13.i(true != AbstractC8542xJ2.c() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning");
        RL2 rl2 = SW2.h;
        if (C4472h20.a(b, ModuleDescriptor.MODULE_ID) <= 0) {
            C0247Cj0.b.getClass();
            if (C0247Cj0.a(b) < 204500000) {
                ?? obj2 = new Object();
                ?? obj3 = new Object();
                obj2.c = obj3;
                obj2.b = b;
                obj3.N = 0;
                obj2.d = i;
                sw2 = obj2;
                return new C7836uU2(c0732Ha1, c4412go, sw2, i);
            }
        }
        sw2 = new SW2(b, c4412go, i);
        return new C7836uU2(c0732Ha1, c4412go, sw2, i);
    }
}
