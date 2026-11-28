package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* renamed from: k30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5227k30 implements OV {
    public final /* synthetic */ BI0 N;
    public final /* synthetic */ EmojiCompatInitializer O;

    public C5227k30(EmojiCompatInitializer emojiCompatInitializer, BI0 bi0) {
        this.O = emojiCompatInitializer;
        this.N = bi0;
    }

    @Override // defpackage.OV
    public final void onResume(InterfaceC9036zI0 interfaceC9036zI0) {
        this.O.getClass();
        (Build.VERSION.SDK_INT >= 28 ? AbstractC4814iP.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC6995r8(1), 500L);
        this.N.f(this);
    }
}
