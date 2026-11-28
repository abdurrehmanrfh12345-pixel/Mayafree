package androidx.compose.foundation.selection;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC3102bZ2;
import defpackage.C5921mp2;
import defpackage.C7121rd1;
import defpackage.EnumC6409om2;
import defpackage.H;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0507Ew0;
import defpackage.JL1;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/selection/TriStateToggleableElement;", "LIb1;", "Lmp2;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class TriStateToggleableElement extends AbstractC0840Ib1 {
    public final EnumC6409om2 b;
    public final C7121rd1 c;
    public final InterfaceC0507Ew0 d;
    public final boolean e;
    public final JL1 f;
    public final InterfaceC0439Ef0 g;

    public TriStateToggleableElement(EnumC6409om2 enumC6409om2, C7121rd1 c7121rd1, InterfaceC0507Ew0 interfaceC0507Ew0, boolean z, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.b = enumC6409om2;
        this.c = c7121rd1;
        this.d = interfaceC0507Ew0;
        this.e = z;
        this.f = jl1;
        this.g = interfaceC0439Ef0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TriStateToggleableElement.class != obj.getClass()) {
            return false;
        }
        TriStateToggleableElement triStateToggleableElement = (TriStateToggleableElement) obj;
        return this.b == triStateToggleableElement.b && TX2.b(this.c, triStateToggleableElement.c) && TX2.b(this.d, triStateToggleableElement.d) && this.e == triStateToggleableElement.e && TX2.b(this.f, triStateToggleableElement.f) && this.g == triStateToggleableElement.g;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        C7121rd1 c7121rd1 = this.c;
        int hashCode2 = (hashCode + (c7121rd1 != null ? c7121rd1.hashCode() : 0)) * 31;
        InterfaceC0507Ew0 interfaceC0507Ew0 = this.d;
        int h = AbstractC2628Zg2.h((hashCode2 + (interfaceC0507Ew0 != null ? interfaceC0507Ew0.hashCode() : 0)) * 31, 31, this.e);
        JL1 jl1 = this.f;
        return this.g.hashCode() + ((h + (jl1 != null ? Integer.hashCode(jl1.a) : 0)) * 31);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [Bb1, H, mp2] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? h = new H(this.c, this.d, this.e, null, this.f, this.g);
        h.u0 = this.b;
        return h;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C5921mp2 c5921mp2 = (C5921mp2) abstractC0112Bb1;
        EnumC6409om2 enumC6409om2 = c5921mp2.u0;
        EnumC6409om2 enumC6409om22 = this.b;
        if (enumC6409om2 != enumC6409om22) {
            c5921mp2.u0 = enumC6409om22;
            AbstractC3102bZ2.c(c5921mp2);
        }
        c5921mp2.X0(this.c, this.d, this.e, null, this.f, this.g);
    }
}
