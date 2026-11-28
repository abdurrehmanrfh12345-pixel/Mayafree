package defpackage;

/* renamed from: Op1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1519Op1 {
    public C8861yb a;
    public AbstractC3043bL b;
    public float c = 1.0f;
    public HD0 d = HD0.N;

    public abstract void a(float f);

    public abstract void b(AbstractC3043bL abstractC3043bL);

    public final void c(InterfaceC2712a10 interfaceC2712a10, long j, float f, AbstractC3043bL abstractC3043bL) {
        if (this.c != f) {
            a(f);
            this.c = f;
        }
        if (!TX2.b(this.b, abstractC3043bL)) {
            b(abstractC3043bL);
            this.b = abstractC3043bL;
        }
        HD0 layoutDirection = interfaceC2712a10.getLayoutDirection();
        if (this.d != layoutDirection) {
            this.d = layoutDirection;
        }
        float d = C5716m02.d(interfaceC2712a10.d()) - C5716m02.d(j);
        float b = C5716m02.b(interfaceC2712a10.d()) - C5716m02.b(j);
        ((CP) interfaceC2712a10.F().O).x(0.0f, 0.0f, d, b);
        if (f > 0.0f) {
            try {
                if (C5716m02.d(j) > 0.0f && C5716m02.b(j) > 0.0f) {
                    e(interfaceC2712a10);
                }
            } finally {
                ((CP) interfaceC2712a10.F().O).x(-0.0f, -0.0f, -d, -b);
            }
        }
    }

    public abstract long d();

    public abstract void e(InterfaceC2712a10 interfaceC2712a10);
}
