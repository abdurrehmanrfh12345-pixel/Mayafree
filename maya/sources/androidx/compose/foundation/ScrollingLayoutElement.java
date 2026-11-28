package androidx.compose.foundation;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.C3816eQ1;
import defpackage.C8819yQ1;
import defpackage.TX2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ScrollingLayoutElement;", "LIb1;", "LyQ1;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class ScrollingLayoutElement extends AbstractC0840Ib1 {
    public final C3816eQ1 b;
    public final boolean c;
    public final boolean d;

    public ScrollingLayoutElement(C3816eQ1 c3816eQ1, boolean z, boolean z2) {
        this.b = c3816eQ1;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return TX2.b(this.b, scrollingLayoutElement.b) && this.c == scrollingLayoutElement.c && this.d == scrollingLayoutElement.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.h(this.b.hashCode() * 31, 31, this.c);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, yQ1] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = this.c;
        abstractC0112Bb1.c0 = this.d;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C8819yQ1 c8819yQ1 = (C8819yQ1) abstractC0112Bb1;
        c8819yQ1.a0 = this.b;
        c8819yQ1.b0 = this.c;
        c8819yQ1.c0 = this.d;
    }
}
