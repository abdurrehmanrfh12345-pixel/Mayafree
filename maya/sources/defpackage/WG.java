package defpackage;

import android.util.CloseGuard;

/* loaded from: classes.dex */
public final class WG implements XG {
    public final CloseGuard N = new CloseGuard();

    @Override // defpackage.XG
    public final void a() {
        this.N.warnIfOpen();
    }

    @Override // defpackage.XG
    public final void c(String str) {
        this.N.open(str);
    }

    @Override // defpackage.XG
    public final void close() {
        this.N.close();
    }
}
