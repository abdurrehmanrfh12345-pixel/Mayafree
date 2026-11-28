package defpackage;

import java.nio.ByteBuffer;

/* renamed from: Mx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1341Mx extends TU2 {
    public final /* synthetic */ InterfaceC1761Qy a;

    public C1341Mx(C1865Ry c1865Ry) {
        this.a = c1865Ry;
    }

    @Override // defpackage.TU2
    public final void h(InterfaceC7188ru0 interfaceC7188ru0) {
        ByteBuffer r = interfaceC7188ru0.k()[0].r();
        byte[] bArr = new byte[r.remaining()];
        r.get(bArr);
        interfaceC7188ru0.close();
        this.a.k(bArr);
    }

    @Override // defpackage.TU2
    public final void i(C4182ft0 c4182ft0) {
        this.a.k(null);
    }
}
