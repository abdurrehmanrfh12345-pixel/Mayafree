package androidx.compose.foundation;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.C3065bQ1;
import defpackage.C3816eQ1;
import defpackage.GV;
import defpackage.TX2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ScrollSemanticsElement;", "LIb1;", "LbQ1;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
final /* data */ class ScrollSemanticsElement extends AbstractC0840Ib1 {
    public final C3816eQ1 b;
    public final boolean c;
    public final GV d;
    public final boolean e;
    public final boolean f;

    public ScrollSemanticsElement(C3816eQ1 c3816eQ1, boolean z, GV gv, boolean z2, boolean z3) {
        this.b = c3816eQ1;
        this.c = z;
        this.d = gv;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return TX2.b(this.b, scrollSemanticsElement.b) && this.c == scrollSemanticsElement.c && TX2.b(this.d, scrollSemanticsElement.d) && this.e == scrollSemanticsElement.e && this.f == scrollSemanticsElement.f;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(this.b.hashCode() * 31, 31, this.c);
        GV gv = this.d;
        return Boolean.hashCode(this.f) + AbstractC2628Zg2.h((h + (gv == null ? 0 : gv.hashCode())) * 31, 31, this.e);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, bQ1] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = this.c;
        abstractC0112Bb1.c0 = this.f;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C3065bQ1 c3065bQ1 = (C3065bQ1) abstractC0112Bb1;
        c3065bQ1.a0 = this.b;
        c3065bQ1.b0 = this.c;
        c3065bQ1.c0 = this.f;
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.b + ", reverseScrolling=" + this.c + ", flingBehavior=" + this.d + ", isScrollable=" + this.e + ", isVertical=" + this.f + ')';
    }
}
