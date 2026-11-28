package defpackage;

import android.media.MediaPlayer;

/* loaded from: classes.dex */
public final /* synthetic */ class M62 implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MediaPlayer b;

    public /* synthetic */ M62(MediaPlayer mediaPlayer, int i) {
        this.a = i;
        this.b = mediaPlayer;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        switch (this.a) {
            case 0:
                this.b.start();
                return;
            default:
                this.b.start();
                return;
        }
    }
}
