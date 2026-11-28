package androidx.compose.ui.input.rotary;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C5304kM1;
import defpackage.G1;
import defpackage.InterfaceC0543Ff0;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/rotary/RotaryInputElement;", "LIb1;", "LkM1;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class RotaryInputElement extends AbstractC0840Ib1 {
    public final InterfaceC0543Ff0 b = G1.n0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RotaryInputElement) {
            return TX2.b(this.b, ((RotaryInputElement) obj).b) && TX2.b(null, null);
        }
        return false;
    }

    public final int hashCode() {
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.b;
        return (interfaceC0543Ff0 == null ? 0 : interfaceC0543Ff0.hashCode()) * 31;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, kM1] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = null;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C5304kM1 c5304kM1 = (C5304kM1) abstractC0112Bb1;
        c5304kM1.a0 = this.b;
        c5304kM1.b0 = null;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + this.b + ", onPreRotaryScrollEvent=null)";
    }
}
