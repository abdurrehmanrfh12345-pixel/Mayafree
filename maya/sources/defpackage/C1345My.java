package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* renamed from: My, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1345My extends AbstractRunnableC1553Oy {
    public final /* synthetic */ C3022bF2 O;
    public final /* synthetic */ UUID P;

    public C1345My(C3022bF2 c3022bF2, UUID uuid) {
        this.O = c3022bF2;
        this.P = uuid;
    }

    @Override // defpackage.AbstractRunnableC1553Oy
    public final void b() {
        C3022bF2 c3022bF2 = this.O;
        WorkDatabase workDatabase = c3022bF2.k;
        workDatabase.c();
        try {
            AbstractRunnableC1553Oy.a(c3022bF2, this.P.toString());
            workDatabase.p();
            workDatabase.k();
            JO1.b(c3022bF2.j, c3022bF2.k, c3022bF2.m);
        } catch (Throwable th) {
            workDatabase.k();
            throw th;
        }
    }
}
