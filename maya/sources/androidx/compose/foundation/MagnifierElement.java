package androidx.compose.foundation;

import android.view.View;
import defpackage.AT1;
import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC2809aP0;
import defpackage.AbstractC3830eU;
import defpackage.AbstractC4793iJ2;
import defpackage.AbstractC5042jJ2;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC8447ww1;
import defpackage.LZ;
import defpackage.PW;
import defpackage.TX2;
import defpackage.YK1;
import defpackage.ZO0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/MagnifierElement;", "LIb1;", "LZO0;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class MagnifierElement extends AbstractC0840Ib1 {
    public final InterfaceC0543Ff0 b;
    public final InterfaceC0543Ff0 c;
    public final InterfaceC0543Ff0 d;
    public final float e;
    public final boolean f;
    public final long g;
    public final float h;
    public final float i;
    public final boolean j;
    public final InterfaceC8447ww1 k;

    public MagnifierElement(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0543Ff0 interfaceC0543Ff03, float f, boolean z, long j, float f2, float f3, boolean z2, InterfaceC8447ww1 interfaceC8447ww1) {
        this.b = interfaceC0543Ff0;
        this.c = interfaceC0543Ff02;
        this.d = interfaceC0543Ff03;
        this.e = f;
        this.f = z;
        this.g = j;
        this.h = f2;
        this.i = f3;
        this.j = z2;
        this.k = interfaceC8447ww1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        MagnifierElement magnifierElement = (MagnifierElement) obj;
        return this.b == magnifierElement.b && this.c == magnifierElement.c && this.e == magnifierElement.e && this.f == magnifierElement.f && this.g == magnifierElement.g && LZ.a(this.h, magnifierElement.h) && LZ.a(this.i, magnifierElement.i) && this.j == magnifierElement.j && this.d == magnifierElement.d && TX2.b(this.k, magnifierElement.k);
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.c;
        int h = AbstractC2628Zg2.h(AbstractC3830eU.g(this.i, AbstractC3830eU.g(this.h, YK1.b(this.g, AbstractC2628Zg2.h(AbstractC3830eU.g(this.e, (hashCode + (interfaceC0543Ff0 != null ? interfaceC0543Ff0.hashCode() : 0)) * 31, 31), 31, this.f), 31), 31), 31), 31, this.j);
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.d;
        return this.k.hashCode() + ((h + (interfaceC0543Ff02 != null ? interfaceC0543Ff02.hashCode() : 0)) * 31);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new ZO0(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        ZO0 zo0 = (ZO0) abstractC0112Bb1;
        float f = zo0.d0;
        long j = zo0.f0;
        float f2 = zo0.g0;
        boolean z = zo0.e0;
        float f3 = zo0.h0;
        boolean z2 = zo0.i0;
        InterfaceC8447ww1 interfaceC8447ww1 = zo0.j0;
        View view = zo0.k0;
        PW pw = zo0.l0;
        zo0.a0 = this.b;
        zo0.b0 = this.c;
        float f4 = this.e;
        zo0.d0 = f4;
        boolean z3 = this.f;
        zo0.e0 = z3;
        long j2 = this.g;
        zo0.f0 = j2;
        float f5 = this.h;
        zo0.g0 = f5;
        float f6 = this.i;
        zo0.h0 = f6;
        boolean z4 = this.j;
        zo0.i0 = z4;
        zo0.c0 = this.d;
        InterfaceC8447ww1 interfaceC8447ww12 = this.k;
        zo0.j0 = interfaceC8447ww12;
        View c = AbstractC5042jJ2.c(zo0);
        PW pw2 = AbstractC4793iJ2.g(zo0).e0;
        if (zo0.m0 != null) {
            AT1 at1 = AbstractC2809aP0.a;
            if (((!Float.isNaN(f4) || !Float.isNaN(f)) && f4 != f && !interfaceC8447ww12.a()) || j2 != j || !LZ.a(f5, f2) || !LZ.a(f6, f3) || z3 != z || z4 != z2 || !TX2.b(interfaceC8447ww12, interfaceC8447ww1) || !c.equals(view) || !TX2.b(pw2, pw)) {
                zo0.R0();
            }
        }
        zo0.S0();
    }
}
