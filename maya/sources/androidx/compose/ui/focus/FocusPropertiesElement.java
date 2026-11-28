package androidx.compose.ui.focus;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C1155Lc0;
import defpackage.C1362Nc0;
import defpackage.TX2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusPropertiesElement;", "LIb1;", "LNc0;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
final /* data */ class FocusPropertiesElement extends AbstractC0840Ib1 {
    public final C1155Lc0 b;

    public FocusPropertiesElement(C1155Lc0 c1155Lc0) {
        this.b = c1155Lc0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && TX2.b(this.b, ((FocusPropertiesElement) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, Nc0] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        ((C1362Nc0) abstractC0112Bb1).a0 = this.b;
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.b + ')';
    }
}
