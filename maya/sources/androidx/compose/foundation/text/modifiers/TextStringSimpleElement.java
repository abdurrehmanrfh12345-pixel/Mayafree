package androidx.compose.foundation.text.modifiers;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC3102bZ2;
import defpackage.AbstractC4044fK2;
import defpackage.C2247Vp1;
import defpackage.C6405ol2;
import defpackage.C6655pl2;
import defpackage.EO2;
import defpackage.I03;
import defpackage.IB0;
import defpackage.InterfaceC0119Bd0;
import defpackage.InterfaceC4296gL;
import defpackage.KY2;
import defpackage.OX2;
import defpackage.TX2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;", "LIb1;", "Lol2;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class TextStringSimpleElement extends AbstractC0840Ib1 {
    public final String b;
    public final C6655pl2 c;
    public final InterfaceC0119Bd0 d;
    public final int e;
    public final boolean f;
    public final int g;
    public final int h;
    public final InterfaceC4296gL i;

    public TextStringSimpleElement(String str, C6655pl2 c6655pl2, InterfaceC0119Bd0 interfaceC0119Bd0, int i, boolean z, int i2, int i3, InterfaceC4296gL interfaceC4296gL) {
        this.b = str;
        this.c = c6655pl2;
        this.d = interfaceC0119Bd0;
        this.e = i;
        this.f = z;
        this.g = i2;
        this.h = i3;
        this.i = interfaceC4296gL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return TX2.b(this.i, textStringSimpleElement.i) && TX2.b(this.b, textStringSimpleElement.b) && TX2.b(this.c, textStringSimpleElement.c) && TX2.b(this.d, textStringSimpleElement.d) && EO2.a(this.e, textStringSimpleElement.e) && this.f == textStringSimpleElement.f && this.g == textStringSimpleElement.g && this.h == textStringSimpleElement.h;
    }

    public final int hashCode() {
        int h = (((AbstractC2628Zg2.h(IB0.d(this.e, (this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31), 31, this.f) + this.g) * 31) + this.h) * 31;
        InterfaceC4296gL interfaceC4296gL = this.i;
        return h + (interfaceC4296gL != null ? interfaceC4296gL.hashCode() : 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, ol2] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = this.c;
        abstractC0112Bb1.c0 = this.d;
        abstractC0112Bb1.d0 = this.e;
        abstractC0112Bb1.e0 = this.f;
        abstractC0112Bb1.f0 = this.g;
        abstractC0112Bb1.g0 = this.h;
        abstractC0112Bb1.h0 = this.i;
        return abstractC0112Bb1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001f, code lost:
    
        if (r3.a.b(r0.a) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0035  */
    @Override // defpackage.AbstractC0840Ib1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z3;
        boolean z4;
        InterfaceC0119Bd0 interfaceC0119Bd0;
        InterfaceC0119Bd0 interfaceC0119Bd02;
        int i5;
        int i6;
        C6405ol2 c6405ol2 = (C6405ol2) abstractC0112Bb1;
        InterfaceC4296gL interfaceC4296gL = c6405ol2.h0;
        InterfaceC4296gL interfaceC4296gL2 = this.i;
        boolean z5 = true;
        boolean z6 = !TX2.b(interfaceC4296gL2, interfaceC4296gL);
        c6405ol2.h0 = interfaceC4296gL2;
        C6655pl2 c6655pl2 = this.c;
        if (!z6) {
            C6655pl2 c6655pl22 = c6405ol2.b0;
            if (c6655pl2 == c6655pl22) {
                c6655pl2.getClass();
            }
            z = false;
            str = c6405ol2.a0;
            str2 = this.b;
            if (TX2.b(str, str2)) {
                c6405ol2.a0 = str2;
                c6405ol2.l0 = null;
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z7 = !c6405ol2.b0.c(c6655pl2);
            c6405ol2.b0 = c6655pl2;
            i = c6405ol2.g0;
            i2 = this.h;
            if (i != i2) {
                c6405ol2.g0 = i2;
                z7 = true;
            }
            i3 = c6405ol2.f0;
            i4 = this.g;
            if (i3 != i4) {
                c6405ol2.f0 = i4;
                z7 = true;
            }
            z3 = c6405ol2.e0;
            z4 = this.f;
            if (z3 != z4) {
                c6405ol2.e0 = z4;
                z7 = true;
            }
            interfaceC0119Bd0 = c6405ol2.c0;
            interfaceC0119Bd02 = this.d;
            if (!TX2.b(interfaceC0119Bd0, interfaceC0119Bd02)) {
                c6405ol2.c0 = interfaceC0119Bd02;
                z7 = true;
            }
            i5 = c6405ol2.d0;
            i6 = this.e;
            if (EO2.a(i5, i6)) {
                c6405ol2.d0 = i6;
            } else {
                z5 = z7;
            }
            if (!z2 || z5) {
                C2247Vp1 Q0 = c6405ol2.Q0();
                String str3 = c6405ol2.a0;
                C6655pl2 c6655pl23 = c6405ol2.b0;
                InterfaceC0119Bd0 interfaceC0119Bd03 = c6405ol2.c0;
                int i7 = c6405ol2.d0;
                boolean z8 = c6405ol2.e0;
                int i8 = c6405ol2.f0;
                int i9 = c6405ol2.g0;
                Q0.a = str3;
                Q0.b = c6655pl23;
                Q0.c = interfaceC0119Bd03;
                Q0.d = i7;
                Q0.e = z8;
                Q0.f = i8;
                Q0.g = i9;
                Q0.j = null;
                Q0.n = null;
                Q0.o = null;
                Q0.q = -1;
                Q0.r = -1;
                Q0.p = I03.j(0, 0, 0, 0);
                Q0.l = OX2.a(0, 0);
                Q0.k = false;
            }
            if (c6405ol2.Z) {
                return;
            }
            if (z2 || (z && c6405ol2.k0 != null)) {
                AbstractC3102bZ2.c(c6405ol2);
            }
            if (z2 || z5) {
                KY2.g(c6405ol2);
                AbstractC4044fK2.d(c6405ol2);
            }
            if (z) {
                AbstractC4044fK2.d(c6405ol2);
                return;
            }
            return;
        }
        z = true;
        str = c6405ol2.a0;
        str2 = this.b;
        if (TX2.b(str, str2)) {
        }
        boolean z72 = !c6405ol2.b0.c(c6655pl2);
        c6405ol2.b0 = c6655pl2;
        i = c6405ol2.g0;
        i2 = this.h;
        if (i != i2) {
        }
        i3 = c6405ol2.f0;
        i4 = this.g;
        if (i3 != i4) {
        }
        z3 = c6405ol2.e0;
        z4 = this.f;
        if (z3 != z4) {
        }
        interfaceC0119Bd0 = c6405ol2.c0;
        interfaceC0119Bd02 = this.d;
        if (!TX2.b(interfaceC0119Bd0, interfaceC0119Bd02)) {
        }
        i5 = c6405ol2.d0;
        i6 = this.e;
        if (EO2.a(i5, i6)) {
        }
        if (!z2) {
        }
        C2247Vp1 Q02 = c6405ol2.Q0();
        String str32 = c6405ol2.a0;
        C6655pl2 c6655pl232 = c6405ol2.b0;
        InterfaceC0119Bd0 interfaceC0119Bd032 = c6405ol2.c0;
        int i72 = c6405ol2.d0;
        boolean z82 = c6405ol2.e0;
        int i82 = c6405ol2.f0;
        int i92 = c6405ol2.g0;
        Q02.a = str32;
        Q02.b = c6655pl232;
        Q02.c = interfaceC0119Bd032;
        Q02.d = i72;
        Q02.e = z82;
        Q02.f = i82;
        Q02.g = i92;
        Q02.j = null;
        Q02.n = null;
        Q02.o = null;
        Q02.q = -1;
        Q02.r = -1;
        Q02.p = I03.j(0, 0, 0, 0);
        Q02.l = OX2.a(0, 0);
        Q02.k = false;
        if (c6405ol2.Z) {
        }
    }
}
