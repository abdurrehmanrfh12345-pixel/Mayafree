package androidx.compose.foundation.gestures;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC3102bZ2;
import defpackage.C3315cQ1;
import defpackage.C4318gQ1;
import defpackage.C7121rd1;
import defpackage.C7321sR;
import defpackage.C7819uQ1;
import defpackage.EnumC2135Un1;
import defpackage.FQ1;
import defpackage.GV;
import defpackage.InterfaceC1307Mo1;
import defpackage.InterfaceC4428gs;
import defpackage.InterfaceC8069vQ1;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "LIb1;", "LuQ1;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class ScrollableElement extends AbstractC0840Ib1 {
    public final InterfaceC8069vQ1 b;
    public final EnumC2135Un1 c;
    public final InterfaceC1307Mo1 d;
    public final boolean e;
    public final boolean f;
    public final GV g;
    public final C7121rd1 h;
    public final InterfaceC4428gs i;

    public ScrollableElement(InterfaceC4428gs interfaceC4428gs, GV gv, C7121rd1 c7121rd1, EnumC2135Un1 enumC2135Un1, InterfaceC1307Mo1 interfaceC1307Mo1, InterfaceC8069vQ1 interfaceC8069vQ1, boolean z, boolean z2) {
        this.b = interfaceC8069vQ1;
        this.c = enumC2135Un1;
        this.d = interfaceC1307Mo1;
        this.e = z;
        this.f = z2;
        this.g = gv;
        this.h = c7121rd1;
        this.i = interfaceC4428gs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return TX2.b(this.b, scrollableElement.b) && this.c == scrollableElement.c && TX2.b(this.d, scrollableElement.d) && this.e == scrollableElement.e && this.f == scrollableElement.f && TX2.b(this.g, scrollableElement.g) && TX2.b(this.h, scrollableElement.h) && TX2.b(this.i, scrollableElement.i);
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
        InterfaceC1307Mo1 interfaceC1307Mo1 = this.d;
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.h((hashCode + (interfaceC1307Mo1 != null ? interfaceC1307Mo1.hashCode() : 0)) * 31, 31, this.e), 31, this.f);
        GV gv = this.g;
        int hashCode2 = (h + (gv != null ? gv.hashCode() : 0)) * 31;
        C7121rd1 c7121rd1 = this.h;
        int hashCode3 = (hashCode2 + (c7121rd1 != null ? c7121rd1.hashCode() : 0)) * 31;
        InterfaceC4428gs interfaceC4428gs = this.i;
        return hashCode3 + (interfaceC4428gs != null ? interfaceC4428gs.hashCode() : 0);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        boolean z = this.e;
        boolean z2 = this.f;
        InterfaceC8069vQ1 interfaceC8069vQ1 = this.b;
        InterfaceC1307Mo1 interfaceC1307Mo1 = this.d;
        GV gv = this.g;
        EnumC2135Un1 enumC2135Un1 = this.c;
        return new C7819uQ1(this.i, gv, this.h, enumC2135Un1, interfaceC1307Mo1, interfaceC8069vQ1, z, z2);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        boolean z;
        boolean z2;
        C7819uQ1 c7819uQ1 = (C7819uQ1) abstractC0112Bb1;
        boolean z3 = c7819uQ1.e0;
        boolean z4 = this.e;
        boolean z5 = false;
        if (z3 != z4) {
            c7819uQ1.q0.O = z4;
            c7819uQ1.n0.a0 = z4;
            z = true;
        } else {
            z = false;
        }
        GV gv = this.g;
        GV gv2 = gv == null ? c7819uQ1.o0 : gv;
        FQ1 fq1 = c7819uQ1.p0;
        InterfaceC8069vQ1 interfaceC8069vQ1 = fq1.a;
        InterfaceC8069vQ1 interfaceC8069vQ12 = this.b;
        if (!TX2.b(interfaceC8069vQ1, interfaceC8069vQ12)) {
            fq1.a = interfaceC8069vQ12;
            z5 = true;
        }
        InterfaceC1307Mo1 interfaceC1307Mo1 = this.d;
        fq1.b = interfaceC1307Mo1;
        EnumC2135Un1 enumC2135Un1 = fq1.d;
        EnumC2135Un1 enumC2135Un12 = this.c;
        if (enumC2135Un1 != enumC2135Un12) {
            fq1.d = enumC2135Un12;
            z5 = true;
        }
        boolean z6 = fq1.e;
        boolean z7 = this.f;
        if (z6 != z7) {
            fq1.e = z7;
            z2 = true;
        } else {
            z2 = z5;
        }
        fq1.c = gv2;
        fq1.f = c7819uQ1.m0;
        C7321sR c7321sR = c7819uQ1.r0;
        c7321sR.a0 = enumC2135Un12;
        c7321sR.c0 = z7;
        c7321sR.d0 = this.i;
        c7819uQ1.k0 = interfaceC1307Mo1;
        c7819uQ1.l0 = gv;
        C4318gQ1 c4318gQ1 = a.a;
        C3315cQ1 c3315cQ1 = C3315cQ1.Q;
        EnumC2135Un1 enumC2135Un13 = fq1.d;
        EnumC2135Un1 enumC2135Un14 = EnumC2135Un1.N;
        c7819uQ1.b1(c3315cQ1, z4, this.h, enumC2135Un13 == enumC2135Un14 ? enumC2135Un14 : EnumC2135Un1.O, z2);
        if (z) {
            c7819uQ1.s0 = null;
            c7819uQ1.t0 = null;
            AbstractC3102bZ2.c(c7819uQ1);
        }
    }
}
