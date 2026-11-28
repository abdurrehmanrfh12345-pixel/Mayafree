package androidx.compose.foundation;

import defpackage.AL;
import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC3102bZ2;
import defpackage.C0329Dd2;
import defpackage.C7121rd1;
import defpackage.H;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0507Ew0;
import defpackage.JL1;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/CombinedClickableElement;", "LIb1;", "LAL;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class CombinedClickableElement extends AbstractC0840Ib1 {
    public final C7121rd1 b;
    public final InterfaceC0507Ew0 c;
    public final boolean d;
    public final String e;
    public final JL1 f;
    public final InterfaceC0439Ef0 g;
    public final String h;
    public final InterfaceC0439Ef0 i;
    public final InterfaceC0439Ef0 j;

    public CombinedClickableElement(C7121rd1 c7121rd1, InterfaceC0507Ew0 interfaceC0507Ew0, boolean z, String str, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0, String str2, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03) {
        this.b = c7121rd1;
        this.c = interfaceC0507Ew0;
        this.d = z;
        this.e = str;
        this.f = jl1;
        this.g = interfaceC0439Ef0;
        this.h = str2;
        this.i = interfaceC0439Ef02;
        this.j = interfaceC0439Ef03;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CombinedClickableElement.class != obj.getClass()) {
            return false;
        }
        CombinedClickableElement combinedClickableElement = (CombinedClickableElement) obj;
        return TX2.b(this.b, combinedClickableElement.b) && TX2.b(this.c, combinedClickableElement.c) && this.d == combinedClickableElement.d && TX2.b(this.e, combinedClickableElement.e) && TX2.b(this.f, combinedClickableElement.f) && this.g == combinedClickableElement.g && TX2.b(this.h, combinedClickableElement.h) && this.i == combinedClickableElement.i && this.j == combinedClickableElement.j;
    }

    public final int hashCode() {
        C7121rd1 c7121rd1 = this.b;
        int hashCode = (c7121rd1 != null ? c7121rd1.hashCode() : 0) * 31;
        InterfaceC0507Ew0 interfaceC0507Ew0 = this.c;
        int h = AbstractC2628Zg2.h((hashCode + (interfaceC0507Ew0 != null ? interfaceC0507Ew0.hashCode() : 0)) * 31, 31, this.d);
        String str = this.e;
        int hashCode2 = (h + (str != null ? str.hashCode() : 0)) * 31;
        JL1 jl1 = this.f;
        int hashCode3 = (this.g.hashCode() + ((hashCode2 + (jl1 != null ? Integer.hashCode(jl1.a) : 0)) * 31)) * 31;
        String str2 = this.h;
        int hashCode4 = (hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.i;
        int hashCode5 = (hashCode4 + (interfaceC0439Ef0 != null ? interfaceC0439Ef0.hashCode() : 0)) * 31;
        InterfaceC0439Ef0 interfaceC0439Ef02 = this.j;
        return hashCode5 + (interfaceC0439Ef02 != null ? interfaceC0439Ef02.hashCode() : 0);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [Bb1, H, AL] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? h = new H(this.b, this.c, this.d, this.e, this.f, this.g);
        h.u0 = this.h;
        h.v0 = this.i;
        h.w0 = this.j;
        return h;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        boolean z;
        C0329Dd2 c0329Dd2;
        AL al = (AL) abstractC0112Bb1;
        String str = al.u0;
        String str2 = this.h;
        if (!TX2.b(str, str2)) {
            al.u0 = str2;
            AbstractC3102bZ2.c(al);
        }
        boolean z2 = al.v0 == null;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.i;
        if (z2 != (interfaceC0439Ef0 == null)) {
            al.V0();
            AbstractC3102bZ2.c(al);
            z = true;
        } else {
            z = false;
        }
        al.v0 = interfaceC0439Ef0;
        boolean z3 = al.w0 == null;
        InterfaceC0439Ef0 interfaceC0439Ef02 = this.j;
        if (z3 != (interfaceC0439Ef02 == null)) {
            z = true;
        }
        al.w0 = interfaceC0439Ef02;
        boolean z4 = al.g0;
        boolean z5 = this.d;
        boolean z6 = z4 != z5 ? true : z;
        al.X0(this.b, this.c, z5, this.e, this.f, this.g);
        if (!z6 || (c0329Dd2 = al.k0) == null) {
            return;
        }
        c0329Dd2.S0();
    }
}
