package androidx.compose.material3;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC6209nz0;
import defpackage.C2024Tl2;
import defpackage.C7121rd1;
import defpackage.KY2;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/material3/ThumbElement;", "LIb1;", "LTl2;", "material3_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class ThumbElement extends AbstractC0840Ib1 {
    public final C7121rd1 b;
    public final boolean c;

    public ThumbElement(C7121rd1 c7121rd1, boolean z) {
        this.b = c7121rd1;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbElement)) {
            return false;
        }
        ThumbElement thumbElement = (ThumbElement) obj;
        return TX2.b(this.b, thumbElement.b) && this.c == thumbElement.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, Tl2] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = this.c;
        abstractC0112Bb1.f0 = Float.NaN;
        abstractC0112Bb1.g0 = Float.NaN;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C2024Tl2 c2024Tl2 = (C2024Tl2) abstractC0112Bb1;
        c2024Tl2.a0 = this.b;
        boolean z = c2024Tl2.b0;
        boolean z2 = this.c;
        if (z != z2) {
            KY2.g(c2024Tl2);
        }
        c2024Tl2.b0 = z2;
        if (c2024Tl2.e0 == null && !Float.isNaN(c2024Tl2.g0)) {
            c2024Tl2.e0 = AbstractC6209nz0.a(c2024Tl2.g0);
        }
        if (c2024Tl2.d0 != null || Float.isNaN(c2024Tl2.f0)) {
            return;
        }
        c2024Tl2.d0 = AbstractC6209nz0.a(c2024Tl2.f0);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.b + ", checked=" + this.c + ')';
    }
}
