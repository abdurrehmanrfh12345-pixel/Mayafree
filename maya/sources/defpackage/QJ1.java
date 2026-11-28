package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public final class QJ1 extends SO2 {
    public final /* synthetic */ C5744m71 b;
    public final /* synthetic */ File c;

    public QJ1(C5744m71 c5744m71, File file) {
        this.b = c5744m71;
        this.c = file;
    }

    @Override // defpackage.SO2
    public final long c() {
        return this.c.length();
    }

    @Override // defpackage.SO2
    public final C5744m71 d() {
        return this.b;
    }

    @Override // defpackage.SO2
    public final void j(InterfaceC5183jt interfaceC5183jt) {
        Logger logger = AbstractC1907Si1.a;
        C0450Ei c0450Ei = new C0450Ei(1, new FileInputStream(this.c), C3655dm2.d);
        try {
            interfaceC5183jt.T(c0450Ei);
            PZ2.s(c0450Ei, null);
        } finally {
        }
    }
}
