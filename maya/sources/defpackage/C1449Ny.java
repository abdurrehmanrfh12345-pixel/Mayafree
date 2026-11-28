package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* renamed from: Ny, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1449Ny extends AbstractRunnableC1553Oy {
    public final /* synthetic */ C3022bF2 O;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;

    public C1449Ny(C3022bF2 c3022bF2, String str, boolean z) {
        this.O = c3022bF2;
        this.P = str;
        this.Q = z;
    }

    @Override // defpackage.AbstractRunnableC1553Oy
    public final void b() {
        C3022bF2 c3022bF2 = this.O;
        WorkDatabase workDatabase = c3022bF2.k;
        workDatabase.c();
        try {
            Iterator it = workDatabase.u().n(this.P).iterator();
            while (it.hasNext()) {
                AbstractRunnableC1553Oy.a(c3022bF2, (String) it.next());
            }
            workDatabase.p();
            workDatabase.k();
            if (this.Q) {
                JO1.b(c3022bF2.j, c3022bF2.k, c3022bF2.m);
            }
        } catch (Throwable th) {
            workDatabase.k();
            throw th;
        }
    }
}
