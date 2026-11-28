package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* renamed from: Sa1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1875Sa1 implements OnBackAnimationCallback {
    public final /* synthetic */ InterfaceC7329sT a;
    public final /* synthetic */ C1569Pc b;
    public final /* synthetic */ InterfaceC0439Ef0 c;

    public C1875Sa1(InterfaceC0439Ef0 interfaceC0439Ef0, C1569Pc c1569Pc, InterfaceC7329sT interfaceC7329sT) {
        this.a = interfaceC7329sT;
        this.b = c1569Pc;
        this.c = interfaceC0439Ef0;
    }

    public final void onBackCancelled() {
        KX2.d(this.a, null, 0, new C1563Pa1(this.b, null), 3);
    }

    public final void onBackInvoked() {
        this.c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        KX2.d(this.a, null, 0, new C1667Qa1(this.b, backEvent, null), 3);
    }

    public final void onBackStarted(BackEvent backEvent) {
        KX2.d(this.a, null, 0, new C1771Ra1(this.b, backEvent, null), 3);
    }
}
