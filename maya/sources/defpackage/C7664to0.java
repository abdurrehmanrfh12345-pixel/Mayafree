package defpackage;

import java.util.List;

/* renamed from: to0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7664to0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ long P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ J92 R;
    public final /* synthetic */ J92 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7664to0(boolean z, long j, List list, C2945ax0 c2945ax0, C2945ax0 c2945ax02) {
        super(1);
        this.O = z;
        this.P = j;
        this.Q = list;
        this.R = c2945ax0;
        this.S = c2945ax02;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
        float d = C5716m02.d(interfaceC2712a10.d()) / 2.0f;
        float b = C5716m02.b(interfaceC2712a10.d()) * 0.52f;
        float floatValue = ((Number) this.R.getValue()).floatValue() * (this.O ? 0.16f : 0.1f);
        long j = this.P;
        InterfaceC2712a10.U(interfaceC2712a10, UG.T(TK.m(new ZK(ZK.b(floatValue, j)), new ZK(ZK.g)), HO2.a(d, b), C5716m02.c(interfaceC2712a10.d()) * 0.62f, 8), C5716m02.c(interfaceC2712a10.d()) * 0.62f, HO2.a(d, b), 120);
        for (C7420sp2 c7420sp2 : this.Q) {
            float floatValue2 = ((Number) c7420sp2.N).floatValue();
            float floatValue3 = ((Number) c7420sp2.O).floatValue();
            float floatValue4 = ((Number) c7420sp2.P).floatValue();
            float floatValue5 = (((Number) this.S.getValue()).floatValue() + floatValue3) % 1.0f;
            interfaceC2712a10.D(ZK.b(((float) Math.sin(floatValue5 * 3.141592653589793d)) * 0.22f, j), floatValue4, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(C5716m02.d(interfaceC2712a10.d()) * floatValue2, C5716m02.b(interfaceC2712a10.d()) * (1.0f - floatValue5)), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
        }
        return C0589Fq2.a;
    }
}
