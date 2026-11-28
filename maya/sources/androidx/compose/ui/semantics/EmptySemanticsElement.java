package androidx.compose.ui.semantics;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.K30;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/semantics/EmptySemanticsElement;", "LIb1;", "LK30;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class EmptySemanticsElement extends AbstractC0840Ib1 {
    public final K30 b;

    public EmptySemanticsElement(K30 k30) {
        this.b = k30;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return this.b;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final /* bridge */ /* synthetic */ void n(AbstractC0112Bb1 abstractC0112Bb1) {
    }
}
