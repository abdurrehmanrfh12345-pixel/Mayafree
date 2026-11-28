package androidx.compose.foundation.layout;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC8195vw;
import defpackage.C1874Sa0;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/FillElement;", "LIb1;", "LSa0;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class FillElement extends AbstractC0840Ib1 {
    public final int b;
    public final float c;

    public FillElement(float f, int i) {
        this.b = i;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.b == fillElement.b && this.c == fillElement.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (AbstractC8195vw.C(this.b) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, Sa0] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = this.c;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C1874Sa0 c1874Sa0 = (C1874Sa0) abstractC0112Bb1;
        c1874Sa0.a0 = this.b;
        c1874Sa0.b0 = this.c;
    }
}
