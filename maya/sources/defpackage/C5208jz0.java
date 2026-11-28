package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: jz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5208jz0 extends AbstractC5709lz0 {
    public int a0;
    public boolean b0;

    @Override // defpackage.AbstractC5709lz0
    public final long Q0(F61 f61, long j) {
        int i0 = this.a0 == 1 ? f61.i0(JQ.i(j)) : f61.e(JQ.i(j));
        if (i0 < 0) {
            i0 = 0;
        }
        if (i0 >= 0) {
            return I03.j(0, Reader.READ_DONE, i0, i0);
        }
        DX2.b("height(" + i0 + ") must be >= 0");
        throw null;
    }

    @Override // defpackage.AbstractC5709lz0
    public final boolean R0() {
        return this.b0;
    }

    @Override // defpackage.AbstractC5709lz0, defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.a0 == 1 ? f61.i0(i) : f61.e(i);
    }

    @Override // defpackage.AbstractC5709lz0, defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.a0 == 1 ? f61.i0(i) : f61.e(i);
    }
}
