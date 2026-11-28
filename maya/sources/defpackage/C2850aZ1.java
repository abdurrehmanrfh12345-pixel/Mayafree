package defpackage;

/* renamed from: aZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2850aZ1 extends AbstractC0112Bb1 implements OD0 {
    public float a0;
    public float b0;
    public float c0;
    public float d0;
    public float e0;
    public float f0;
    public float g0;
    public float h0;
    public float i0;
    public float j0;
    public long k0;
    public InterfaceC5352kY1 l0;
    public boolean m0;
    public long n0;
    public long o0;
    public int p0;
    public C6428or1 q0;

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        AbstractC8693xv1 b = f61.b(j);
        return k61.o(b.N, b.O, I30.N, new C6916qo1(17, b, this));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.a0);
        sb.append(", scaleY=");
        sb.append(this.b0);
        sb.append(", alpha = ");
        sb.append(this.c0);
        sb.append(", translationX=");
        sb.append(this.d0);
        sb.append(", translationY=");
        sb.append(this.e0);
        sb.append(", shadowElevation=");
        sb.append(this.f0);
        sb.append(", rotationX=");
        sb.append(this.g0);
        sb.append(", rotationY=");
        sb.append(this.h0);
        sb.append(", rotationZ=");
        sb.append(this.i0);
        sb.append(", cameraDistance=");
        sb.append(this.j0);
        sb.append(", transformOrigin=");
        sb.append((Object) C0269Co2.d(this.k0));
        sb.append(", shape=");
        sb.append(this.l0);
        sb.append(", clip=");
        sb.append(this.m0);
        sb.append(", renderEffect=null, ambientShadowColor=");
        AbstractC1815Rl1.j(this.n0, ", spotShadowColor=", sb);
        AbstractC1815Rl1.j(this.o0, ", compositingStrategy=", sb);
        sb.append((Object) ("CompositingStrategy(value=" + this.p0 + ')'));
        sb.append(')');
        return sb.toString();
    }
}
