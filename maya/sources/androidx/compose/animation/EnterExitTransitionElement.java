package androidx.compose.animation;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C1101Ko2;
import defpackage.C1620Po2;
import defpackage.C6489p60;
import defpackage.InterfaceC0439Ef0;
import defpackage.P40;
import defpackage.TX2;
import defpackage.V40;
import defpackage.W40;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/EnterExitTransitionElement;", "LIb1;", "LV40;", "animation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class EnterExitTransitionElement extends AbstractC0840Ib1 {
    public final C1620Po2 b;
    public final C1101Ko2 c;
    public final C1101Ko2 d;
    public final C1101Ko2 e;
    public final W40 f;
    public final C6489p60 g;
    public final InterfaceC0439Ef0 h;
    public final P40 i;

    public EnterExitTransitionElement(C1620Po2 c1620Po2, C1101Ko2 c1101Ko2, C1101Ko2 c1101Ko22, C1101Ko2 c1101Ko23, W40 w40, C6489p60 c6489p60, InterfaceC0439Ef0 interfaceC0439Ef0, P40 p40) {
        this.b = c1620Po2;
        this.c = c1101Ko2;
        this.d = c1101Ko22;
        this.e = c1101Ko23;
        this.f = w40;
        this.g = c6489p60;
        this.h = interfaceC0439Ef0;
        this.i = p40;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return TX2.b(this.b, enterExitTransitionElement.b) && TX2.b(this.c, enterExitTransitionElement.c) && TX2.b(this.d, enterExitTransitionElement.d) && TX2.b(this.e, enterExitTransitionElement.e) && TX2.b(this.f, enterExitTransitionElement.f) && TX2.b(this.g, enterExitTransitionElement.g) && TX2.b(this.h, enterExitTransitionElement.h) && TX2.b(this.i, enterExitTransitionElement.i);
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        C1101Ko2 c1101Ko2 = this.c;
        int hashCode2 = (hashCode + (c1101Ko2 == null ? 0 : c1101Ko2.hashCode())) * 31;
        C1101Ko2 c1101Ko22 = this.d;
        int hashCode3 = (hashCode2 + (c1101Ko22 == null ? 0 : c1101Ko22.hashCode())) * 31;
        C1101Ko2 c1101Ko23 = this.e;
        return this.i.hashCode() + ((this.h.hashCode() + ((this.g.a.hashCode() + ((this.f.a.hashCode() + ((hashCode3 + (c1101Ko23 != null ? c1101Ko23.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new V40(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        V40 v40 = (V40) abstractC0112Bb1;
        v40.a0 = this.b;
        v40.b0 = this.c;
        v40.c0 = this.d;
        v40.d0 = this.e;
        v40.e0 = this.f;
        v40.f0 = this.g;
        v40.g0 = this.h;
        v40.h0 = this.i;
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.b + ", sizeAnimation=" + this.c + ", offsetAnimation=" + this.d + ", slideAnimation=" + this.e + ", enter=" + this.f + ", exit=" + this.g + ", isEnabled=" + this.h + ", graphicsLayerBlock=" + this.i + ')';
    }
}
