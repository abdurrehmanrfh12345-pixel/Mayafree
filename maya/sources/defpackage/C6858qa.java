package defpackage;

import android.view.accessibility.AccessibilityEvent;

/* renamed from: qa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6858qa extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7357sa P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6858qa(C7357sa c7357sa, int i) {
        super(1);
        this.O = i;
        this.P = c7357sa;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C7357sa c7357sa = this.P;
                return Boolean.valueOf(c7357sa.d.getParent().requestSendAccessibilityEvent(c7357sa.d, (AccessibilityEvent) obj));
            default:
                XP1 xp1 = (XP1) obj;
                C7357sa c7357sa2 = this.P;
                c7357sa2.getClass();
                if (xp1.O.contains(xp1)) {
                    c7357sa2.d.getSnapshotObserver().a(xp1, c7357sa2.M, new D1(3, xp1, c7357sa2));
                }
                return C0589Fq2.a;
        }
    }
}
