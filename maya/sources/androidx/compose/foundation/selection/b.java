package androidx.compose.foundation.selection;

import androidx.compose.foundation.e;
import defpackage.C7121rd1;
import defpackage.C9113zb1;
import defpackage.CP0;
import defpackage.EnumC6409om2;
import defpackage.InterfaceC0091Aw0;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0507Ew0;
import defpackage.InterfaceC0543Ff0;
import defpackage.JL1;

/* loaded from: classes.dex */
public abstract class b {
    public static final InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, C7121rd1 c7121rd1, InterfaceC0091Aw0 interfaceC0091Aw0, boolean z2, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        InterfaceC0216Cb1 k;
        if (interfaceC0091Aw0 instanceof InterfaceC0507Ew0) {
            k = new SelectableElement(z, c7121rd1, (InterfaceC0507Ew0) interfaceC0091Aw0, z2, jl1, interfaceC0439Ef0);
        } else if (interfaceC0091Aw0 == null) {
            k = new SelectableElement(z, c7121rd1, null, z2, jl1, interfaceC0439Ef0);
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            k = c7121rd1 != null ? e.a(c9113zb1, c7121rd1, interfaceC0091Aw0).k(new SelectableElement(z, c7121rd1, null, z2, jl1, interfaceC0439Ef0)) : CP0.a(c9113zb1, new a(interfaceC0091Aw0, z, z2, jl1, interfaceC0439Ef0));
        }
        return interfaceC0216Cb1.k(k);
    }

    public static final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, C7121rd1 c7121rd1, boolean z2, JL1 jl1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new ToggleableElement(z, c7121rd1, z2, jl1, interfaceC0543Ff0));
    }

    public static final InterfaceC0216Cb1 c(EnumC6409om2 enumC6409om2, C7121rd1 c7121rd1, InterfaceC0091Aw0 interfaceC0091Aw0, boolean z, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        if (interfaceC0091Aw0 instanceof InterfaceC0507Ew0) {
            return new TriStateToggleableElement(enumC6409om2, c7121rd1, (InterfaceC0507Ew0) interfaceC0091Aw0, z, jl1, interfaceC0439Ef0);
        }
        if (interfaceC0091Aw0 == null) {
            return new TriStateToggleableElement(enumC6409om2, c7121rd1, null, z, jl1, interfaceC0439Ef0);
        }
        C9113zb1 c9113zb1 = C9113zb1.b;
        return c7121rd1 != null ? e.a(c9113zb1, c7121rd1, interfaceC0091Aw0).k(new TriStateToggleableElement(enumC6409om2, c7121rd1, null, z, jl1, interfaceC0439Ef0)) : CP0.a(c9113zb1, new c(interfaceC0091Aw0, enumC6409om2, z, jl1, interfaceC0439Ef0));
    }
}
