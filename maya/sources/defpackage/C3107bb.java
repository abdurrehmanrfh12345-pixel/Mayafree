package defpackage;

import android.graphics.Typeface;

/* renamed from: bb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3107bb extends HX2 {
    public final /* synthetic */ InterfaceC1761Qy b;
    public final /* synthetic */ C7045rK1 c;

    public C3107bb(C1865Ry c1865Ry, C7045rK1 c7045rK1) {
        this.b = c1865Ry;
        this.c = c7045rK1;
    }

    @Override // defpackage.HX2
    public final void b(int i) {
        this.b.p(new IllegalStateException("Unable to load font " + this.c + " (reason=" + i + ')'));
    }

    @Override // defpackage.HX2
    public final void c(Typeface typeface) {
        this.b.k(typeface);
    }
}
