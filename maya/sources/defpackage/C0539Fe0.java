package defpackage;

import android.content.Context;

/* renamed from: Fe0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0539Fe0 implements InterfaceC7618tc2 {
    public final Context N;
    public final String O;
    public final C3874ef P;
    public final boolean Q;
    public final boolean R;
    public final C0021Ae2 S = new C0021Ae2(new C8461x(this, 24));
    public boolean T;

    public C0539Fe0(Context context, String str, C3874ef c3874ef, boolean z, boolean z2) {
        this.N = context;
        this.O = str;
        this.P = c3874ef;
        this.Q = z;
        this.R = z2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.S.O != q13.c0) {
            ((C0435Ee0) this.S.getValue()).close();
        }
    }

    @Override // defpackage.InterfaceC7618tc2
    public final C0019Ae0 l0() {
        return ((C0435Ee0) this.S.getValue()).c(true);
    }

    @Override // defpackage.InterfaceC7618tc2
    public final void setWriteAheadLoggingEnabled(boolean z) {
        if (this.S.O != q13.c0) {
            ((C0435Ee0) this.S.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.T = z;
    }
}
