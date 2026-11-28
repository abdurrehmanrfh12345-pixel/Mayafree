package androidx.compose.foundation.layout;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C7389si;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioElement;", "LIb1;", "Lsi;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class AspectRatioElement extends AbstractC0840Ib1 {
    public final float b;
    public final boolean c;

    public AspectRatioElement(float f, boolean z) {
        this.b = f;
        this.c = z;
        if (f > 0.0f) {
            return;
        }
        throw new IllegalArgumentException(("aspectRatio " + f + " must be > 0").toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AspectRatioElement aspectRatioElement = obj instanceof AspectRatioElement ? (AspectRatioElement) obj : null;
        if (aspectRatioElement == null) {
            return false;
        }
        if (this.b == aspectRatioElement.b) {
            if (this.c == ((AspectRatioElement) obj).c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, si] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = this.c;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C7389si c7389si = (C7389si) abstractC0112Bb1;
        c7389si.a0 = this.b;
        c7389si.b0 = this.c;
    }
}
