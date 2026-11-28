package androidx.compose.foundation.lazy.layout;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC3102bZ2;
import defpackage.C8274wF0;
import defpackage.EnumC2135Un1;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC7024rF0;
import defpackage.TX2;
import defpackage.VA0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifier;", "LIb1;", "LwF0;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends AbstractC0840Ib1 {
    public final InterfaceC0439Ef0 b;
    public final InterfaceC7024rF0 c;
    public final EnumC2135Un1 d;
    public final boolean e;
    public final boolean f;

    public LazyLayoutSemanticsModifier(VA0 va0, InterfaceC7024rF0 interfaceC7024rF0, EnumC2135Un1 enumC2135Un1, boolean z, boolean z2) {
        this.b = va0;
        this.c = interfaceC7024rF0;
        this.d = enumC2135Un1;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.b == lazyLayoutSemanticsModifier.b && TX2.b(this.c, lazyLayoutSemanticsModifier.c) && this.d == lazyLayoutSemanticsModifier.d && this.e == lazyLayoutSemanticsModifier.e && this.f == lazyLayoutSemanticsModifier.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC2628Zg2.h((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.e);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new C8274wF0((VA0) this.b, this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C8274wF0 c8274wF0 = (C8274wF0) abstractC0112Bb1;
        c8274wF0.a0 = this.b;
        c8274wF0.b0 = this.c;
        EnumC2135Un1 enumC2135Un1 = c8274wF0.c0;
        EnumC2135Un1 enumC2135Un12 = this.d;
        if (enumC2135Un1 != enumC2135Un12) {
            c8274wF0.c0 = enumC2135Un12;
            AbstractC3102bZ2.c(c8274wF0);
        }
        boolean z = c8274wF0.d0;
        boolean z2 = this.e;
        boolean z3 = this.f;
        if (z == z2 && c8274wF0.e0 == z3) {
            return;
        }
        c8274wF0.d0 = z2;
        c8274wF0.e0 = z3;
        c8274wF0.Q0();
        AbstractC3102bZ2.c(c8274wF0);
    }
}
