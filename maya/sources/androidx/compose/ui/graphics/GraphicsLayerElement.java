package androidx.compose.ui.graphics;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC1815Rl1;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC3830eU;
import defpackage.AbstractC4793iJ2;
import defpackage.AbstractC8883yg1;
import defpackage.C0269Co2;
import defpackage.C2850aZ1;
import defpackage.C6428or1;
import defpackage.C8499x9;
import defpackage.InterfaceC5352kY1;
import defpackage.TX2;
import defpackage.YK1;
import defpackage.ZK;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "LIb1;", "LaZ1;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class GraphicsLayerElement extends AbstractC0840Ib1 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final long l;
    public final InterfaceC5352kY1 m;
    public final boolean n;
    public final long o;
    public final long p;
    public final int q;

    public GraphicsLayerElement(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, InterfaceC5352kY1 interfaceC5352kY1, boolean z, long j2, long j3, int i) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
        this.h = f7;
        this.i = f8;
        this.j = f9;
        this.k = f10;
        this.l = j;
        this.m = interfaceC5352kY1;
        this.n = z;
        this.o = j2;
        this.p = j3;
        this.q = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(this.b, graphicsLayerElement.b) == 0 && Float.compare(this.c, graphicsLayerElement.c) == 0 && Float.compare(this.d, graphicsLayerElement.d) == 0 && Float.compare(this.e, graphicsLayerElement.e) == 0 && Float.compare(this.f, graphicsLayerElement.f) == 0 && Float.compare(this.g, graphicsLayerElement.g) == 0 && Float.compare(this.h, graphicsLayerElement.h) == 0 && Float.compare(this.i, graphicsLayerElement.i) == 0 && Float.compare(this.j, graphicsLayerElement.j) == 0 && Float.compare(this.k, graphicsLayerElement.k) == 0 && C0269Co2.a(this.l, graphicsLayerElement.l) && TX2.b(this.m, graphicsLayerElement.m) && this.n == graphicsLayerElement.n && TX2.b(null, null) && ZK.c(this.o, graphicsLayerElement.o) && ZK.c(this.p, graphicsLayerElement.p) && C8499x9.p(this.q, graphicsLayerElement.q);
    }

    public final int hashCode() {
        int g = AbstractC3830eU.g(this.k, AbstractC3830eU.g(this.j, AbstractC3830eU.g(this.i, AbstractC3830eU.g(this.h, AbstractC3830eU.g(this.g, AbstractC3830eU.g(this.f, AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, Float.hashCode(this.b) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i = C0269Co2.c;
        int h = AbstractC2628Zg2.h((this.m.hashCode() + YK1.b(this.l, g, 31)) * 31, 961, this.n);
        int i2 = ZK.i;
        return Integer.hashCode(this.q) + YK1.b(this.p, YK1.b(this.o, h, 31), 31);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, aZ1, java.lang.Object] */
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
        abstractC0112Bb1.i0 = this.j;
        abstractC0112Bb1.j0 = this.k;
        abstractC0112Bb1.k0 = this.l;
        abstractC0112Bb1.l0 = this.m;
        abstractC0112Bb1.m0 = this.n;
        abstractC0112Bb1.n0 = this.o;
        abstractC0112Bb1.o0 = this.p;
        abstractC0112Bb1.p0 = this.q;
        abstractC0112Bb1.q0 = new C6428or1(abstractC0112Bb1, 24);
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C2850aZ1 c2850aZ1 = (C2850aZ1) abstractC0112Bb1;
        c2850aZ1.a0 = this.b;
        c2850aZ1.b0 = this.c;
        c2850aZ1.c0 = this.d;
        c2850aZ1.d0 = this.e;
        c2850aZ1.e0 = this.f;
        c2850aZ1.f0 = this.g;
        c2850aZ1.g0 = this.h;
        c2850aZ1.h0 = this.i;
        c2850aZ1.i0 = this.j;
        c2850aZ1.j0 = this.k;
        c2850aZ1.k0 = this.l;
        c2850aZ1.l0 = this.m;
        c2850aZ1.m0 = this.n;
        c2850aZ1.n0 = this.o;
        c2850aZ1.o0 = this.p;
        c2850aZ1.p0 = this.q;
        AbstractC8883yg1 abstractC8883yg1 = AbstractC4793iJ2.e(c2850aZ1, 2).a0;
        if (abstractC8883yg1 != null) {
            abstractC8883yg1.v1(c2850aZ1.q0, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.b);
        sb.append(", scaleY=");
        sb.append(this.c);
        sb.append(", alpha=");
        sb.append(this.d);
        sb.append(", translationX=");
        sb.append(this.e);
        sb.append(", translationY=");
        sb.append(this.f);
        sb.append(", shadowElevation=");
        sb.append(this.g);
        sb.append(", rotationX=");
        sb.append(this.h);
        sb.append(", rotationY=");
        sb.append(this.i);
        sb.append(", rotationZ=");
        sb.append(this.j);
        sb.append(", cameraDistance=");
        sb.append(this.k);
        sb.append(", transformOrigin=");
        sb.append((Object) C0269Co2.d(this.l));
        sb.append(", shape=");
        sb.append(this.m);
        sb.append(", clip=");
        sb.append(this.n);
        sb.append(", renderEffect=null, ambientShadowColor=");
        AbstractC1815Rl1.j(this.o, ", spotShadowColor=", sb);
        sb.append((Object) ZK.i(this.p));
        sb.append(", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.q + ')'));
        sb.append(')');
        return sb.toString();
    }
}
