package androidx.compose.ui.semantics;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C6332oT1;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC6582pT1;
import defpackage.MS;
import defpackage.TX2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/semantics/AppendedSemanticsElement;", "LIb1;", "LMS;", "LpT1;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class AppendedSemanticsElement extends AbstractC0840Ib1 implements InterfaceC6582pT1 {
    public final boolean b;
    public final InterfaceC0543Ff0 c;

    public AppendedSemanticsElement(InterfaceC0543Ff0 interfaceC0543Ff0, boolean z) {
        this.b = z;
        this.c = interfaceC0543Ff0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.b == appendedSemanticsElement.b && TX2.b(this.c, appendedSemanticsElement.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (Boolean.hashCode(this.b) * 31);
    }

    @Override // defpackage.InterfaceC6582pT1
    public final C6332oT1 l() {
        C6332oT1 c6332oT1 = new C6332oT1();
        c6332oT1.O = this.b;
        this.c.l(c6332oT1);
        return c6332oT1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new MS(this.b, false, this.c);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        MS ms = (MS) abstractC0112Bb1;
        ms.a0 = this.b;
        ms.c0 = this.c;
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.b + ", properties=" + this.c + ')';
    }
}
