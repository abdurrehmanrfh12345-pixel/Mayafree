package androidx.compose.foundation.layout;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC8195vw;
import defpackage.C5959mz0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicWidthElement;", "LIb1;", "Lmz0;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
final class IntrinsicWidthElement extends AbstractC0840Ib1 {
    public final int b = 2;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        IntrinsicWidthElement intrinsicWidthElement = obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null;
        return intrinsicWidthElement != null && this.b == intrinsicWidthElement.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (AbstractC8195vw.C(this.b) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, mz0] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = true;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C5959mz0 c5959mz0 = (C5959mz0) abstractC0112Bb1;
        c5959mz0.a0 = this.b;
        c5959mz0.b0 = true;
    }
}
