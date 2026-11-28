package defpackage;

/* renamed from: hs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4679hs implements InterfaceC4428gs {
    public final C0793Hp2 b = AbstractC4833iT2.q(125, 0, new XT(0.25f, 0.1f, 0.25f, 1.0f), 2);

    @Override // defpackage.InterfaceC4428gs
    public final float a(float f, float f2, float f3) {
        float abs = Math.abs((f2 + f) - f);
        float f4 = (0.3f * f3) - (0.0f * abs);
        float f5 = f3 - f4;
        if ((abs <= f3) && f5 < abs) {
            f4 = f3 - abs;
        }
        return f - f4;
    }

    @Override // defpackage.InterfaceC4428gs
    public final InterfaceC6370od b() {
        return this.b;
    }
}
