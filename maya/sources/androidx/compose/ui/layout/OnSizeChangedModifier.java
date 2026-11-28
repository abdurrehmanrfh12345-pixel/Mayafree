package androidx.compose.ui.layout;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C0464El1;
import defpackage.InterfaceC0543Ff0;
import defpackage.OX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/OnSizeChangedModifier;", "LIb1;", "LEl1;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class OnSizeChangedModifier extends AbstractC0840Ib1 {
    public final InterfaceC0543Ff0 b;

    public OnSizeChangedModifier(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.b = interfaceC0543Ff0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.b == ((OnSizeChangedModifier) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, El1] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.b;
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = interfaceC0543Ff0;
        abstractC0112Bb1.b0 = OX2.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C0464El1 c0464El1 = (C0464El1) abstractC0112Bb1;
        c0464El1.a0 = this.b;
        c0464El1.b0 = OX2.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
