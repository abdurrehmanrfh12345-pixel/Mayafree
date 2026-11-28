package androidx.compose.ui.draw;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC1815Rl1;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC4793iJ2;
import defpackage.AbstractC8883yg1;
import defpackage.C2453Xp;
import defpackage.C6428or1;
import defpackage.InterfaceC5352kY1;
import defpackage.LZ;
import defpackage.TX2;
import defpackage.YK1;
import defpackage.ZK;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "LIb1;", "LXp;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class ShadowGraphicsLayerElement extends AbstractC0840Ib1 {
    public final float b;
    public final InterfaceC5352kY1 c;
    public final boolean d;
    public final long e;
    public final long f;

    public ShadowGraphicsLayerElement(float f, InterfaceC5352kY1 interfaceC5352kY1, boolean z, long j, long j2) {
        this.b = f;
        this.c = interfaceC5352kY1;
        this.d = z;
        this.e = j;
        this.f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        return LZ.a(this.b, shadowGraphicsLayerElement.b) && TX2.b(this.c, shadowGraphicsLayerElement.c) && this.d == shadowGraphicsLayerElement.d && ZK.c(this.e, shadowGraphicsLayerElement.e) && ZK.c(this.f, shadowGraphicsLayerElement.f);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h((this.c.hashCode() + (Float.hashCode(this.b) * 31)) * 31, 31, this.d);
        int i = ZK.i;
        return Long.hashCode(this.f) + YK1.b(this.e, h, 31);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new C2453Xp(new C6428or1(this, 22));
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C2453Xp c2453Xp = (C2453Xp) abstractC0112Bb1;
        c2453Xp.a0 = new C6428or1(this, 22);
        AbstractC8883yg1 abstractC8883yg1 = AbstractC4793iJ2.e(c2453Xp, 2).a0;
        if (abstractC8883yg1 != null) {
            abstractC8883yg1.v1(c2453Xp.a0, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) LZ.b(this.b));
        sb.append(", shape=");
        sb.append(this.c);
        sb.append(", clip=");
        sb.append(this.d);
        sb.append(", ambientColor=");
        AbstractC1815Rl1.j(this.e, ", spotColor=", sb);
        sb.append((Object) ZK.i(this.f));
        sb.append(')');
        return sb.toString();
    }
}
