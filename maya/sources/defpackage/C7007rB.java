package defpackage;

import java.io.File;

/* renamed from: rB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7007rB {
    public final File a;
    public final Object b = new Object();
    public boolean c;

    public C7007rB(File file) {
        this.a = file;
    }

    public final boolean a(C0414Dz c0414Dz) {
        synchronized (this.b) {
            boolean z = c0414Dz.c == null && c0414Dz.d == 0 && c0414Dz.e == 0;
            if (this.c && z) {
                return false;
            }
            return AbstractC4084fU2.j(this.a, KY2.f(c0414Dz));
        }
    }
}
