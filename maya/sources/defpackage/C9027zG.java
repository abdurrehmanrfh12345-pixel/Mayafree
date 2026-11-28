package defpackage;

import java.util.ArrayList;

/* renamed from: zG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9027zG extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9027zG(boolean z, int i) {
        super(1);
        this.O = i;
        this.P = z;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                float c = C5716m02.c(interfaceC2712a10.d()) / 2.0f;
                boolean z = this.P;
                interfaceC2712a10.D(AbstractC5216k03.b(z ? 776329362 : 788500677), interfaceC2712a10.B(3) + c, (r19 & 4) != 0 ? interfaceC2712a10.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                C1727Qp1[] c1727Qp1Arr = {new C1727Qp1(Float.valueOf(0.0f), new ZK(AbstractC5216k03.d(z ? 4290314201L : 4294956777L))), new C1727Qp1(Float.valueOf(0.6f), new ZK(AbstractC5216k03.d(z ? 4282767506L : 4294938821L))), new C1727Qp1(Float.valueOf(1.0f), new ZK(AbstractC5216k03.d(z ? 4280526951L : 4292894874L)))};
                long a = HO2.a(C5716m02.d(interfaceC2712a10.d()) * 0.35f, C5716m02.b(interfaceC2712a10.d()) * 0.35f);
                float c2 = C5716m02.c(interfaceC2712a10.d());
                ArrayList arrayList = new ArrayList(3);
                for (int i = 0; i < 3; i++) {
                    arrayList.add(new ZK(((ZK) c1727Qp1Arr[i].O).a));
                }
                ArrayList arrayList2 = new ArrayList(3);
                for (int i2 = 0; i2 < 3; i2++) {
                    arrayList2.add(Float.valueOf(((Number) c1727Qp1Arr[i2].N).floatValue()));
                }
                InterfaceC2712a10.U(interfaceC2712a10, new C8771yE1(arrayList, arrayList2, a, c2, 0), c, 0L, 124);
                return C0589Fq2.a;
            case 1:
                C8811yO1 c8811yO1 = (C8811yO1) obj;
                return C8811yO1.a(c8811yO1, 0L, 0L, System.currentTimeMillis(), c8811yO1.h + 1, this.P ? "voice-only: phone ki awaaz se bulaya" : "voice-only: speaker chup tha, sirf notification", 0L, 0L, 0L, false, false, 26687);
            case 2:
                return C8970z12.a((C8970z12) obj, null, null, null, null, null, null, false, 0, this.P, null, null, null, 0L, 31743);
            default:
                return C8970z12.a((C8970z12) obj, null, null, null, null, null, null, true, 0, this.P, null, null, null, 0L, 31487);
        }
    }
}
