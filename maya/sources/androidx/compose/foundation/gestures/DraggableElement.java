package androidx.compose.foundation.gestures;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.BR;
import defpackage.C7121rd1;
import defpackage.EnumC2135Un1;
import defpackage.G00;
import defpackage.InterfaceC1063Kf0;
import defpackage.R00;
import defpackage.S00;
import defpackage.TX2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/DraggableElement;", "LIb1;", "LR00;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class DraggableElement extends AbstractC0840Ib1 {
    public final S00 b;
    public final EnumC2135Un1 c;
    public final boolean d;
    public final C7121rd1 e;
    public final boolean f;
    public final InterfaceC1063Kf0 g;
    public final InterfaceC1063Kf0 h;
    public final boolean i;

    public DraggableElement(S00 s00, EnumC2135Un1 enumC2135Un1, boolean z, C7121rd1 c7121rd1, boolean z2, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC1063Kf0 interfaceC1063Kf02, boolean z3) {
        this.b = s00;
        this.c = enumC2135Un1;
        this.d = z;
        this.e = c7121rd1;
        this.f = z2;
        this.g = interfaceC1063Kf0;
        this.h = interfaceC1063Kf02;
        this.i = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return TX2.b(this.b, draggableElement.b) && this.c == draggableElement.c && this.d == draggableElement.d && TX2.b(this.e, draggableElement.e) && this.f == draggableElement.f && TX2.b(this.g, draggableElement.g) && TX2.b(this.h, draggableElement.h) && this.i == draggableElement.i;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h((this.c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.d);
        C7121rd1 c7121rd1 = this.e;
        return Boolean.hashCode(this.i) + ((this.h.hashCode() + ((this.g.hashCode() + AbstractC2628Zg2.h((h + (c7121rd1 != null ? c7121rd1.hashCode() : 0)) * 31, 31, this.f)) * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, R00, G00] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        BR br = BR.s0;
        boolean z = this.d;
        C7121rd1 c7121rd1 = this.e;
        EnumC2135Un1 enumC2135Un1 = this.c;
        ?? g00 = new G00(br, z, c7121rd1, enumC2135Un1);
        g00.k0 = this.b;
        g00.l0 = enumC2135Un1;
        g00.m0 = this.f;
        g00.n0 = this.g;
        g00.o0 = this.h;
        g00.p0 = this.i;
        return g00;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        boolean z;
        boolean z2;
        R00 r00 = (R00) abstractC0112Bb1;
        BR br = BR.s0;
        S00 s00 = r00.k0;
        S00 s002 = this.b;
        if (TX2.b(s00, s002)) {
            z = false;
        } else {
            r00.k0 = s002;
            z = true;
        }
        EnumC2135Un1 enumC2135Un1 = r00.l0;
        EnumC2135Un1 enumC2135Un12 = this.c;
        if (enumC2135Un1 != enumC2135Un12) {
            r00.l0 = enumC2135Un12;
            z = true;
        }
        boolean z3 = r00.p0;
        boolean z4 = this.i;
        if (z3 != z4) {
            r00.p0 = z4;
            z2 = true;
        } else {
            z2 = z;
        }
        r00.n0 = this.g;
        r00.o0 = this.h;
        r00.m0 = this.f;
        r00.b1(br, this.d, this.e, enumC2135Un12, z2);
    }
}
