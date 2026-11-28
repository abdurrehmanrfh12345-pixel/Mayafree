package defpackage;

import android.media.MediaPlayer;

/* renamed from: La1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1148La1 implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ int a;

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        switch (this.a) {
            case 0:
                mediaPlayer.release();
                return;
            default:
                M92 m92 = KB2.a;
                if (KB2.c == mediaPlayer) {
                    KB2.c = null;
                    M92 m922 = KB2.a;
                    Boolean bool = Boolean.FALSE;
                    m922.getClass();
                    m922.j(null, bool);
                }
                try {
                    mediaPlayer.release();
                    return;
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
