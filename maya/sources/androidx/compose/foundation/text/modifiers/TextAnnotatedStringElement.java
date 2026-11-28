package androidx.compose.foundation.text.modifiers;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.C2016Tj2;
import defpackage.C6655pl2;
import defpackage.C9119zd;
import defpackage.EO2;
import defpackage.IB0;
import defpackage.InterfaceC0119Bd0;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC4296gL;
import defpackage.TX2;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "LIb1;", "LTj2;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class TextAnnotatedStringElement extends AbstractC0840Ib1 {
    public final C9119zd b;
    public final C6655pl2 c;
    public final InterfaceC0119Bd0 d;
    public final InterfaceC0543Ff0 e;
    public final int f;
    public final boolean g;
    public final int h;
    public final int i;
    public final List j;
    public final InterfaceC0543Ff0 k;
    public final InterfaceC4296gL l;
    public final InterfaceC0543Ff0 m;

    public TextAnnotatedStringElement(C9119zd c9119zd, C6655pl2 c6655pl2, InterfaceC0119Bd0 interfaceC0119Bd0, InterfaceC0543Ff0 interfaceC0543Ff0, int i, boolean z, int i2, int i3, List list, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC4296gL interfaceC4296gL, InterfaceC0543Ff0 interfaceC0543Ff03) {
        this.b = c9119zd;
        this.c = c6655pl2;
        this.d = interfaceC0119Bd0;
        this.e = interfaceC0543Ff0;
        this.f = i;
        this.g = z;
        this.h = i2;
        this.i = i3;
        this.j = list;
        this.k = interfaceC0543Ff02;
        this.l = interfaceC4296gL;
        this.m = interfaceC0543Ff03;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return TX2.b(this.l, textAnnotatedStringElement.l) && TX2.b(this.b, textAnnotatedStringElement.b) && TX2.b(this.c, textAnnotatedStringElement.c) && TX2.b(this.j, textAnnotatedStringElement.j) && TX2.b(this.d, textAnnotatedStringElement.d) && this.e == textAnnotatedStringElement.e && this.m == textAnnotatedStringElement.m && EO2.a(this.f, textAnnotatedStringElement.f) && this.g == textAnnotatedStringElement.g && this.h == textAnnotatedStringElement.h && this.i == textAnnotatedStringElement.i && this.k == textAnnotatedStringElement.k && TX2.b(null, null);
    }

    public final int hashCode() {
        int hashCode = (this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.e;
        int h = (((AbstractC2628Zg2.h(IB0.d(this.f, (hashCode + (interfaceC0543Ff0 != null ? interfaceC0543Ff0.hashCode() : 0)) * 31, 31), 31, this.g) + this.h) * 31) + this.i) * 31;
        List list = this.j;
        int hashCode2 = (h + (list != null ? list.hashCode() : 0)) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.k;
        int hashCode3 = (hashCode2 + (interfaceC0543Ff02 != null ? interfaceC0543Ff02.hashCode() : 0)) * 961;
        InterfaceC4296gL interfaceC4296gL = this.l;
        int hashCode4 = (hashCode3 + (interfaceC4296gL != null ? interfaceC4296gL.hashCode() : 0)) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff03 = this.m;
        return hashCode4 + (interfaceC0543Ff03 != null ? interfaceC0543Ff03.hashCode() : 0);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new C2016Tj2(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, null, this.l, this.m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r1.a.b(r0.a) != false) goto L10;
     */
    @Override // defpackage.AbstractC0840Ib1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C2016Tj2 c2016Tj2 = (C2016Tj2) abstractC0112Bb1;
        InterfaceC4296gL interfaceC4296gL = c2016Tj2.l0;
        InterfaceC4296gL interfaceC4296gL2 = this.l;
        boolean z = true;
        boolean z2 = !TX2.b(interfaceC4296gL2, interfaceC4296gL);
        c2016Tj2.l0 = interfaceC4296gL2;
        if (!z2) {
            C6655pl2 c6655pl2 = c2016Tj2.b0;
            C6655pl2 c6655pl22 = this.c;
            if (c6655pl22 == c6655pl2) {
                c6655pl22.getClass();
            }
            z = false;
        }
        c2016Tj2.Q0(z, c2016Tj2.V0(this.b), c2016Tj2.U0(this.c, this.j, this.i, this.h, this.g, this.d, this.f), c2016Tj2.T0(this.e, this.k, null, this.m));
    }
}
