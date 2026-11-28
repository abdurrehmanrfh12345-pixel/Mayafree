package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: mz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5959mz0 extends AbstractC5709lz0 {
    public int a0;
    public boolean b0;

    @Override // defpackage.AbstractC5709lz0
    public final long Q0(F61 f61, long j) {
        int X = this.a0 == 1 ? f61.X(JQ.h(j)) : f61.d0(JQ.h(j));
        if (X < 0) {
            X = 0;
        }
        if (X >= 0) {
            return I03.j(X, X, 0, Reader.READ_DONE);
        }
        DX2.b("width(" + X + ") must be >= 0");
        throw null;
    }

    @Override // defpackage.AbstractC5709lz0
    public final boolean R0() {
        return this.b0;
    }

    @Override // defpackage.AbstractC5709lz0, defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.a0 == 1 ? f61.X(i) : f61.d0(i);
    }

    @Override // defpackage.AbstractC5709lz0, defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return this.a0 == 1 ? f61.X(i) : f61.d0(i);
    }
}
