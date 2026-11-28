package androidx.compose.material3.internal;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C6027nF2;
import defpackage.EnumC2135Un1;
import defpackage.InterfaceC0959Jf0;
import defpackage.L00;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/material3/internal/DraggableAnchorsElement;", "T", "LIb1;", "LL00;", "material3_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class DraggableAnchorsElement<T> extends AbstractC0840Ib1 {
    public final C6027nF2 b;
    public final InterfaceC0959Jf0 c;
    public final EnumC2135Un1 d;

    public DraggableAnchorsElement(C6027nF2 c6027nF2, InterfaceC0959Jf0 interfaceC0959Jf0) {
        EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.N;
        this.b = c6027nF2;
        this.c = interfaceC0959Jf0;
        this.d = enumC2135Un1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraggableAnchorsElement)) {
            return false;
        }
        DraggableAnchorsElement draggableAnchorsElement = (DraggableAnchorsElement) obj;
        return TX2.b(this.b, draggableAnchorsElement.b) && this.c == draggableAnchorsElement.c && this.d == draggableAnchorsElement.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, L00] */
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
        L00 l00 = (L00) abstractC0112Bb1;
        l00.a0 = this.b;
        l00.b0 = this.c;
        l00.c0 = this.d;
    }
}
