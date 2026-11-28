package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* renamed from: zL2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C9050zL2 extends PhantomReference {
    public final Set a;
    public final Runnable b;

    public /* synthetic */ C9050zL2(IG ig, ReferenceQueue referenceQueue, Set set, RunnableC6995r8 runnableC6995r8) {
        super(ig, referenceQueue);
        this.a = set;
        this.b = runnableC6995r8;
    }
}
