package androidx.compose.ui.draw;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC1519Op1;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC3043bL;
import defpackage.AbstractC3830eU;
import defpackage.AbstractC4044fK2;
import defpackage.C1623Pp1;
import defpackage.C5716m02;
import defpackage.KR;
import defpackage.KY2;
import defpackage.P8;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/PainterElement;", "LIb1;", "LPp1;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class PainterElement extends AbstractC0840Ib1 {
    public final AbstractC1519Op1 b;
    public final boolean c;
    public final P8 d;
    public final KR e;
    public final float f;
    public final AbstractC3043bL g;

    public PainterElement(AbstractC1519Op1 abstractC1519Op1, boolean z, P8 p8, KR kr, float f, AbstractC3043bL abstractC3043bL) {
        this.b = abstractC1519Op1;
        this.c = z;
        this.d = p8;
        this.e = kr;
        this.f = f;
        this.g = abstractC3043bL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return TX2.b(this.b, painterElement.b) && this.c == painterElement.c && TX2.b(this.d, painterElement.d) && TX2.b(this.e, painterElement.e) && Float.compare(this.f, painterElement.f) == 0 && TX2.b(this.g, painterElement.g);
    }

    public final int hashCode() {
        int g = AbstractC3830eU.g(this.f, (this.e.hashCode() + ((this.d.hashCode() + AbstractC2628Zg2.h(this.b.hashCode() * 31, 31, this.c)) * 31)) * 31, 31);
        AbstractC3043bL abstractC3043bL = this.g;
        return g + (abstractC3043bL == null ? 0 : abstractC3043bL.hashCode());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, Pp1] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = this.c;
        abstractC0112Bb1.c0 = this.d;
        abstractC0112Bb1.d0 = this.e;
        abstractC0112Bb1.e0 = this.f;
        abstractC0112Bb1.f0 = this.g;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C1623Pp1 c1623Pp1 = (C1623Pp1) abstractC0112Bb1;
        boolean z = c1623Pp1.b0;
        AbstractC1519Op1 abstractC1519Op1 = this.b;
        boolean z2 = this.c;
        boolean z3 = z != z2 || (z2 && !C5716m02.a(c1623Pp1.a0.d(), abstractC1519Op1.d()));
        c1623Pp1.a0 = abstractC1519Op1;
        c1623Pp1.b0 = z2;
        c1623Pp1.c0 = this.d;
        c1623Pp1.d0 = this.e;
        c1623Pp1.e0 = this.f;
        c1623Pp1.f0 = this.g;
        if (z3) {
            KY2.g(c1623Pp1);
        }
        AbstractC4044fK2.d(c1623Pp1);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.b + ", sizeToIntrinsics=" + this.c + ", alignment=" + this.d + ", contentScale=" + this.e + ", alpha=" + this.f + ", colorFilter=" + this.g + ')';
    }
}
