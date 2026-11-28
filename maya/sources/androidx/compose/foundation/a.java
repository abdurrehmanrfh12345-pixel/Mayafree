package androidx.compose.foundation;

import defpackage.AbstractC4099fY1;
import defpackage.C7121rd1;
import defpackage.C9113zb1;
import defpackage.CP0;
import defpackage.G4;
import defpackage.InterfaceC0091Aw0;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0507Ew0;
import defpackage.InterfaceC5352kY1;
import defpackage.JL1;
import defpackage.PO2;

/* loaded from: classes.dex */
public abstract class a {
    public static InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, AbstractC4099fY1 abstractC4099fY1, InterfaceC5352kY1 interfaceC5352kY1, int i) {
        if ((i & 2) != 0) {
            interfaceC5352kY1 = PO2.a;
        }
        return interfaceC0216Cb1.k(new BackgroundElement(0L, abstractC4099fY1, 1.0f, interfaceC5352kY1, 1));
    }

    public static final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, long j, InterfaceC5352kY1 interfaceC5352kY1) {
        return interfaceC0216Cb1.k(new BackgroundElement(j, null, 1.0f, interfaceC5352kY1, 2));
    }

    public static final InterfaceC0216Cb1 c(InterfaceC0216Cb1 interfaceC0216Cb1, C7121rd1 c7121rd1, InterfaceC0091Aw0 interfaceC0091Aw0, boolean z, String str, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        InterfaceC0216Cb1 k;
        if (interfaceC0091Aw0 instanceof InterfaceC0507Ew0) {
            k = new ClickableElement(c7121rd1, (InterfaceC0507Ew0) interfaceC0091Aw0, z, str, jl1, interfaceC0439Ef0);
        } else if (interfaceC0091Aw0 == null) {
            k = new ClickableElement(c7121rd1, null, z, str, jl1, interfaceC0439Ef0);
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            k = c7121rd1 != null ? e.a(c9113zb1, c7121rd1, interfaceC0091Aw0).k(new ClickableElement(c7121rd1, null, z, str, jl1, interfaceC0439Ef0)) : CP0.a(c9113zb1, new b(interfaceC0091Aw0, z, str, jl1, interfaceC0439Ef0));
        }
        return interfaceC0216Cb1.k(k);
    }

    public static /* synthetic */ InterfaceC0216Cb1 d(InterfaceC0216Cb1 interfaceC0216Cb1, C7121rd1 c7121rd1, InterfaceC0091Aw0 interfaceC0091Aw0, boolean z, String str, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        return c(interfaceC0216Cb1, c7121rd1, interfaceC0091Aw0, z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : jl1, interfaceC0439Ef0);
    }

    public static InterfaceC0216Cb1 e(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, String str, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            jl1 = null;
        }
        return CP0.a(interfaceC0216Cb1, new G4(z, str, jl1, interfaceC0439Ef0));
    }

    public static final InterfaceC0216Cb1 f(InterfaceC0216Cb1 interfaceC0216Cb1, C7121rd1 c7121rd1, InterfaceC0091Aw0 interfaceC0091Aw0, boolean z, String str, JL1 jl1, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03) {
        InterfaceC0216Cb1 k;
        if (interfaceC0091Aw0 instanceof InterfaceC0507Ew0) {
            k = new CombinedClickableElement(c7121rd1, (InterfaceC0507Ew0) interfaceC0091Aw0, z, str, jl1, interfaceC0439Ef03, str2, interfaceC0439Ef0, interfaceC0439Ef02);
        } else if (interfaceC0091Aw0 == null) {
            k = new CombinedClickableElement(c7121rd1, null, z, str, jl1, interfaceC0439Ef03, str2, interfaceC0439Ef0, interfaceC0439Ef02);
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            k = c7121rd1 != null ? e.a(c9113zb1, c7121rd1, interfaceC0091Aw0).k(new CombinedClickableElement(c7121rd1, null, z, str, jl1, interfaceC0439Ef03, str2, interfaceC0439Ef0, interfaceC0439Ef02)) : CP0.a(c9113zb1, new c(interfaceC0091Aw0, z, str, jl1, interfaceC0439Ef03, str2, interfaceC0439Ef0, interfaceC0439Ef02));
        }
        return interfaceC0216Cb1.k(k);
    }

    public static InterfaceC0216Cb1 g(InterfaceC0216Cb1 interfaceC0216Cb1, C7121rd1 c7121rd1) {
        return interfaceC0216Cb1.k(new HoverableElement(c7121rd1));
    }
}
