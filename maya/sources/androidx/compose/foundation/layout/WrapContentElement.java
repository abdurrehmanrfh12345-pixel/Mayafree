package androidx.compose.foundation.layout;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC8195vw;
import defpackage.C8276wF2;
import defpackage.InterfaceC0959Jf0;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "LIb1;", "LwF2;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class WrapContentElement extends AbstractC0840Ib1 {
    public final int b;
    public final boolean c;
    public final InterfaceC0959Jf0 d;
    public final Object e;

    public WrapContentElement(int i, boolean z, InterfaceC0959Jf0 interfaceC0959Jf0, Object obj) {
        this.b = i;
        this.c = z;
        this.d = interfaceC0959Jf0;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.b == wrapContentElement.b && this.c == wrapContentElement.c && TX2.b(this.e, wrapContentElement.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.h(AbstractC8195vw.C(this.b) * 31, 31, this.c);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, wF2] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = this.c;
        abstractC0112Bb1.c0 = this.d;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C8276wF2 c8276wF2 = (C8276wF2) abstractC0112Bb1;
        c8276wF2.a0 = this.b;
        c8276wF2.b0 = this.c;
        c8276wF2.c0 = this.d;
    }
}
