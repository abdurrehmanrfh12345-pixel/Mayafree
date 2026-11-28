package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* renamed from: Zi1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2635Zi1 implements OnBackAnimationCallback {
    public final /* synthetic */ InterfaceC0543Ff0 a;
    public final /* synthetic */ InterfaceC0543Ff0 b;
    public final /* synthetic */ InterfaceC0439Ef0 c;
    public final /* synthetic */ InterfaceC0439Ef0 d;

    public C2635Zi1(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02) {
        this.a = interfaceC0543Ff0;
        this.b = interfaceC0543Ff02;
        this.c = interfaceC0439Ef0;
        this.d = interfaceC0439Ef02;
    }

    public final void onBackCancelled() {
        this.d.a();
    }

    public final void onBackInvoked() {
        this.c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        this.b.l(new C7659tn(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        this.a.l(new C7659tn(backEvent));
    }
}
