package androidx.compose.foundation.text.modifiers;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.C2016Tj2;
import defpackage.C3824eS1;
import defpackage.C6655pl2;
import defpackage.C9119zd;
import defpackage.EO2;
import defpackage.IB0;
import defpackage.InterfaceC0119Bd0;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC4296gL;
import defpackage.KY2;
import defpackage.TX2;
import defpackage.UR1;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "LIb1;", "LUR1;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class SelectableTextAnnotatedStringElement extends AbstractC0840Ib1 {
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
    public final C3824eS1 l;
    public final InterfaceC4296gL m;

    public SelectableTextAnnotatedStringElement(C9119zd c9119zd, C6655pl2 c6655pl2, InterfaceC0119Bd0 interfaceC0119Bd0, InterfaceC0543Ff0 interfaceC0543Ff0, int i, boolean z, int i2, int i3, List list, InterfaceC0543Ff0 interfaceC0543Ff02, C3824eS1 c3824eS1, InterfaceC4296gL interfaceC4296gL) {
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
        this.l = c3824eS1;
        this.m = interfaceC4296gL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) obj;
        return TX2.b(this.m, selectableTextAnnotatedStringElement.m) && TX2.b(this.b, selectableTextAnnotatedStringElement.b) && TX2.b(this.c, selectableTextAnnotatedStringElement.c) && TX2.b(this.j, selectableTextAnnotatedStringElement.j) && TX2.b(this.d, selectableTextAnnotatedStringElement.d) && this.e == selectableTextAnnotatedStringElement.e && EO2.a(this.f, selectableTextAnnotatedStringElement.f) && this.g == selectableTextAnnotatedStringElement.g && this.h == selectableTextAnnotatedStringElement.h && this.i == selectableTextAnnotatedStringElement.i && this.k == selectableTextAnnotatedStringElement.k && TX2.b(this.l, selectableTextAnnotatedStringElement.l);
    }

    public final int hashCode() {
        int hashCode = (this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.e;
        int h = (((AbstractC2628Zg2.h(IB0.d(this.f, (hashCode + (interfaceC0543Ff0 != null ? interfaceC0543Ff0.hashCode() : 0)) * 31, 31), 31, this.g) + this.h) * 31) + this.i) * 31;
        List list = this.j;
        int hashCode2 = (h + (list != null ? list.hashCode() : 0)) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.k;
        int hashCode3 = (hashCode2 + (interfaceC0543Ff02 != null ? interfaceC0543Ff02.hashCode() : 0)) * 31;
        C3824eS1 c3824eS1 = this.l;
        int hashCode4 = (hashCode3 + (c3824eS1 != null ? c3824eS1.hashCode() : 0)) * 31;
        InterfaceC4296gL interfaceC4296gL = this.m;
        return hashCode4 + (interfaceC4296gL != null ? interfaceC4296gL.hashCode() : 0);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new UR1(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0020, code lost:
    
        if (r5.a.b(r1.a) != false) goto L10;
     */
    @Override // defpackage.AbstractC0840Ib1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        UR1 ur1 = (UR1) abstractC0112Bb1;
        C2016Tj2 c2016Tj2 = ur1.e0;
        InterfaceC4296gL interfaceC4296gL = c2016Tj2.l0;
        InterfaceC4296gL interfaceC4296gL2 = this.m;
        boolean z = true;
        boolean z2 = !TX2.b(interfaceC4296gL2, interfaceC4296gL);
        c2016Tj2.l0 = interfaceC4296gL2;
        C6655pl2 c6655pl2 = this.c;
        if (!z2) {
            C6655pl2 c6655pl22 = c2016Tj2.b0;
            if (c6655pl2 == c6655pl22) {
                c6655pl2.getClass();
            }
            z = false;
        }
        boolean V0 = c2016Tj2.V0(this.b);
        boolean U0 = ur1.e0.U0(c6655pl2, this.j, this.i, this.h, this.g, this.d, this.f);
        InterfaceC0543Ff0 interfaceC0543Ff0 = ur1.d0;
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.e;
        InterfaceC0543Ff0 interfaceC0543Ff03 = this.k;
        C3824eS1 c3824eS1 = this.l;
        c2016Tj2.Q0(z, V0, U0, c2016Tj2.T0(interfaceC0543Ff02, interfaceC0543Ff03, c3824eS1, interfaceC0543Ff0));
        ur1.c0 = c3824eS1;
        KY2.g(ur1);
    }

    public final String toString() {
        return "SelectableTextAnnotatedStringElement(text=" + ((Object) this.b) + ", style=" + this.c + ", fontFamilyResolver=" + this.d + ", onTextLayout=" + this.e + ", overflow=" + ((Object) EO2.h(this.f)) + ", softWrap=" + this.g + ", maxLines=" + this.h + ", minLines=" + this.i + ", placeholders=" + this.j + ", onPlaceholderLayout=" + this.k + ", selectionController=" + this.l + ", color=" + this.m + ')';
    }
}
