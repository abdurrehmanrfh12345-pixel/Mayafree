package androidx.compose.foundation;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC2628Zg2;
import defpackage.C7121rd1;
import defpackage.H;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0507Ew0;
import defpackage.JL1;
import defpackage.MG;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ClickableElement;", "LIb1;", "LMG;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class ClickableElement extends AbstractC0840Ib1 {
    public final C7121rd1 b;
    public final InterfaceC0507Ew0 c;
    public final boolean d;
    public final String e;
    public final JL1 f;
    public final InterfaceC0439Ef0 g;

    public ClickableElement(C7121rd1 c7121rd1, InterfaceC0507Ew0 interfaceC0507Ew0, boolean z, String str, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.b = c7121rd1;
        this.c = interfaceC0507Ew0;
        this.d = z;
        this.e = str;
        this.f = jl1;
        this.g = interfaceC0439Ef0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return TX2.b(this.b, clickableElement.b) && TX2.b(this.c, clickableElement.c) && this.d == clickableElement.d && TX2.b(this.e, clickableElement.e) && TX2.b(this.f, clickableElement.f) && this.g == clickableElement.g;
    }

    public final int hashCode() {
        C7121rd1 c7121rd1 = this.b;
        int hashCode = (c7121rd1 != null ? c7121rd1.hashCode() : 0) * 31;
        InterfaceC0507Ew0 interfaceC0507Ew0 = this.c;
        int h = AbstractC2628Zg2.h((hashCode + (interfaceC0507Ew0 != null ? interfaceC0507Ew0.hashCode() : 0)) * 31, 31, this.d);
        String str = this.e;
        int hashCode2 = (h + (str != null ? str.hashCode() : 0)) * 31;
        JL1 jl1 = this.f;
        return this.g.hashCode() + ((hashCode2 + (jl1 != null ? Integer.hashCode(jl1.a) : 0)) * 31);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new H(this.b, this.c, this.d, this.e, this.f, this.g);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        ((MG) abstractC0112Bb1).X0(this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
