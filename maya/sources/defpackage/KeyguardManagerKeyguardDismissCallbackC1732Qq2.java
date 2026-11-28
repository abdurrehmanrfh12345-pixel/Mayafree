package defpackage;

import android.app.KeyguardManager;
import com.getmaya.android.ui.UnlockActivity;

/* renamed from: Qq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class KeyguardManagerKeyguardDismissCallbackC1732Qq2 extends KeyguardManager.KeyguardDismissCallback {
    public final /* synthetic */ UnlockActivity a;

    public KeyguardManagerKeyguardDismissCallbackC1732Qq2(UnlockActivity unlockActivity) {
        this.a = unlockActivity;
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissCancelled() {
        C5435kt0 c5435kt0 = UnlockActivity.O;
        this.a.a("user cancelled");
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissError() {
        C5435kt0 c5435kt0 = UnlockActivity.O;
        this.a.a("dismiss error");
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissSucceeded() {
        C5435kt0 c5435kt0 = UnlockActivity.O;
        this.a.a("dismiss succeeded");
    }
}
