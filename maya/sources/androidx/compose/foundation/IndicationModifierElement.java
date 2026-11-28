package androidx.compose.foundation;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC9091zW;
import defpackage.C0403Dw0;
import defpackage.C7121rd1;
import defpackage.InterfaceC0507Ew0;
import defpackage.InterfaceC8341wW;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/IndicationModifierElement;", "LIb1;", "LDw0;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class IndicationModifierElement extends AbstractC0840Ib1 {
    public final C7121rd1 b;
    public final InterfaceC0507Ew0 c;

    public IndicationModifierElement(C7121rd1 c7121rd1, InterfaceC0507Ew0 interfaceC0507Ew0) {
        this.b = c7121rd1;
        this.c = interfaceC0507Ew0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return TX2.b(this.b, indicationModifierElement.b) && TX2.b(this.c, indicationModifierElement.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, Dw0, zW] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        InterfaceC8341wW b = this.c.b(this.b);
        ?? abstractC9091zW = new AbstractC9091zW();
        abstractC9091zW.c0 = b;
        abstractC9091zW.Q0(b);
        return abstractC9091zW;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C0403Dw0 c0403Dw0 = (C0403Dw0) abstractC0112Bb1;
        InterfaceC8341wW b = this.c.b(this.b);
        c0403Dw0.R0(c0403Dw0.c0);
        c0403Dw0.c0 = b;
        c0403Dw0.Q0(b);
    }
}
