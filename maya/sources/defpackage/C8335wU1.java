package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* renamed from: wU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8335wU1 extends AbstractC7624te0 {
    public final Object Q;
    public final InterfaceC3434cu0 R;
    public final int S;
    public final int T;

    public C8335wU1(InterfaceC7188ru0 interfaceC7188ru0, Size size, InterfaceC3434cu0 interfaceC3434cu0) {
        super(interfaceC7188ru0);
        this.Q = new Object();
        if (size == null) {
            this.S = this.O.b();
            this.T = this.O.a();
        } else {
            this.S = size.getWidth();
            this.T = size.getHeight();
        }
        this.R = interfaceC3434cu0;
    }

    @Override // defpackage.AbstractC7624te0, defpackage.InterfaceC7188ru0
    public final int a() {
        return this.T;
    }

    @Override // defpackage.AbstractC7624te0, defpackage.InterfaceC7188ru0
    public final int b() {
        return this.S;
    }

    public final void d(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, this.S, this.T)) {
                rect2.setEmpty();
            }
        }
        synchronized (this.Q) {
        }
    }

    @Override // defpackage.AbstractC7624te0, defpackage.InterfaceC7188ru0
    public final InterfaceC3434cu0 p() {
        return this.R;
    }
}
