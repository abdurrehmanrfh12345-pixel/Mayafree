package androidx.compose.ui.input.nestedscroll;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C1583Pf1;
import defpackage.C1895Sf1;
import defpackage.C7450sx0;
import defpackage.InterfaceC1271Mf1;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollElement;", "LIb1;", "LSf1;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class NestedScrollElement extends AbstractC0840Ib1 {
    public final InterfaceC1271Mf1 b;
    public final C1583Pf1 c;

    public NestedScrollElement(InterfaceC1271Mf1 interfaceC1271Mf1, C1583Pf1 c1583Pf1) {
        this.b = interfaceC1271Mf1;
        this.c = c1583Pf1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return TX2.b(nestedScrollElement.b, this.b) && TX2.b(nestedScrollElement.c, this.c);
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        C1583Pf1 c1583Pf1 = this.c;
        return hashCode + (c1583Pf1 != null ? c1583Pf1.hashCode() : 0);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new C1895Sf1(this.b, this.c);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C1895Sf1 c1895Sf1 = (C1895Sf1) abstractC0112Bb1;
        c1895Sf1.a0 = this.b;
        C1583Pf1 c1583Pf1 = c1895Sf1.b0;
        if (c1583Pf1.a == c1895Sf1) {
            c1583Pf1.a = null;
        }
        C1583Pf1 c1583Pf12 = this.c;
        if (c1583Pf12 == null) {
            c1895Sf1.b0 = new C1583Pf1();
        } else if (!c1583Pf12.equals(c1583Pf1)) {
            c1895Sf1.b0 = c1583Pf12;
        }
        if (c1895Sf1.Z) {
            C1583Pf1 c1583Pf13 = c1895Sf1.b0;
            c1583Pf13.a = c1895Sf1;
            c1583Pf13.b = new C7450sx0(c1895Sf1, 18);
            c1583Pf13.c = c1895Sf1.E0();
        }
    }
}
