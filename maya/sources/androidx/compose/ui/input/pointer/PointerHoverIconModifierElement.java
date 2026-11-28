package androidx.compose.ui.input.pointer;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C1357Nb;
import defpackage.E41;
import defpackage.KA1;
import defpackage.LA1;
import defpackage.RP2;
import defpackage.TX2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;", "LIb1;", "LKA1;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class PointerHoverIconModifierElement extends AbstractC0840Ib1 {
    public final LA1 b;
    public final boolean c;

    public PointerHoverIconModifierElement(C1357Nb c1357Nb, boolean z) {
        this.b = c1357Nb;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) obj;
        return TX2.b(this.b, pointerHoverIconModifierElement.b) && this.c == pointerHoverIconModifierElement.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (((C1357Nb) this.b).b * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, KA1] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        boolean z = this.c;
        C1357Nb c1357Nb = (C1357Nb) this.b;
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = c1357Nb;
        abstractC0112Bb1.b0 = z;
        return abstractC0112Bb1;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, UG1] */
    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        KA1 ka1 = (KA1) abstractC0112Bb1;
        LA1 la1 = ka1.a0;
        LA1 la12 = this.b;
        if (!TX2.b(la1, la12)) {
            ka1.a0 = la12;
            if (ka1.c0) {
                ka1.R0();
            }
        }
        boolean z = ka1.b0;
        boolean z2 = this.c;
        if (z != z2) {
            ka1.b0 = z2;
            if (z2) {
                if (ka1.c0) {
                    ka1.Q0();
                    return;
                }
                return;
            }
            boolean z3 = ka1.c0;
            if (z3 && z3) {
                if (!z2) {
                    ?? obj = new Object();
                    RP2.f(ka1, new E41(obj, 2));
                    KA1 ka12 = (KA1) obj.N;
                    if (ka12 != null) {
                        ka1 = ka12;
                    }
                }
                ka1.Q0();
            }
        }
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.b + ", overrideDescendants=" + this.c + ')';
    }
}
