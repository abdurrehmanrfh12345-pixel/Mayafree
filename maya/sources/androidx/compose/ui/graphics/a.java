package androidx.compose.ui.graphics;

import androidx.security.crypto.MasterKey;
import defpackage.AbstractC1494Oj0;
import defpackage.C0269Co2;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC5352kY1;
import defpackage.PO2;

/* loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new BlockGraphicsLayerElement(interfaceC0543Ff0));
    }

    public static InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, float f, float f2, float f3, float f4, float f5, InterfaceC5352kY1 interfaceC5352kY1, boolean z, int i) {
        float f6 = (i & 1) != 0 ? 1.0f : f;
        float f7 = (i & 2) != 0 ? 1.0f : f2;
        float f8 = (i & 4) != 0 ? 1.0f : f3;
        float f9 = (i & 32) != 0 ? 0.0f : f4;
        float f10 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0.0f : f5;
        long j = C0269Co2.b;
        InterfaceC5352kY1 interfaceC5352kY12 = (i & 2048) != 0 ? PO2.a : interfaceC5352kY1;
        boolean z2 = (i & 4096) != 0 ? false : z;
        long j2 = AbstractC1494Oj0.a;
        return interfaceC0216Cb1.k(new GraphicsLayerElement(f6, f7, f8, 0.0f, 0.0f, f9, 0.0f, 0.0f, f10, 8.0f, j, interfaceC5352kY12, z2, j2, j2, 0));
    }
}
