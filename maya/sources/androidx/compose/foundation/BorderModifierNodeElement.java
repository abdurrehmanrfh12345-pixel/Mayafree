package androidx.compose.foundation;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC1321Ms;
import defpackage.C0690Gq;
import defpackage.C3433cu;
import defpackage.InterfaceC5352kY1;
import defpackage.LZ;
import defpackage.TX2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "LIb1;", "LGq;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class BorderModifierNodeElement extends AbstractC0840Ib1 {
    public final float b;
    public final AbstractC1321Ms c;
    public final InterfaceC5352kY1 d;

    public BorderModifierNodeElement(float f, AbstractC1321Ms abstractC1321Ms, InterfaceC5352kY1 interfaceC5352kY1) {
        this.b = f;
        this.c = abstractC1321Ms;
        this.d = interfaceC5352kY1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return LZ.a(this.b, borderModifierNodeElement.b) && TX2.b(this.c, borderModifierNodeElement.c) && TX2.b(this.d, borderModifierNodeElement.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (Float.hashCode(this.b) * 31)) * 31);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new C0690Gq(this.b, this.c, this.d);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C0690Gq c0690Gq = (C0690Gq) abstractC0112Bb1;
        float f = c0690Gq.d0;
        float f2 = this.b;
        boolean a = LZ.a(f, f2);
        C3433cu c3433cu = c0690Gq.g0;
        if (!a) {
            c0690Gq.d0 = f2;
            c3433cu.Q0();
        }
        AbstractC1321Ms abstractC1321Ms = c0690Gq.e0;
        AbstractC1321Ms abstractC1321Ms2 = this.c;
        if (!TX2.b(abstractC1321Ms, abstractC1321Ms2)) {
            c0690Gq.e0 = abstractC1321Ms2;
            c3433cu.Q0();
        }
        InterfaceC5352kY1 interfaceC5352kY1 = c0690Gq.f0;
        InterfaceC5352kY1 interfaceC5352kY12 = this.d;
        if (TX2.b(interfaceC5352kY1, interfaceC5352kY12)) {
            return;
        }
        c0690Gq.f0 = interfaceC5352kY12;
        c3433cu.Q0();
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) LZ.b(this.b)) + ", brush=" + this.c + ", shape=" + this.d + ')';
    }
}
