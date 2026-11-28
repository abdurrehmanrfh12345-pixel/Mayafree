package defpackage;

import android.media.MediaPlayer;

/* renamed from: Ma1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1251Ma1 implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ int a;

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        switch (this.a) {
            case 0:
                mediaPlayer.release();
                return true;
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
                } catch (Throwable unused) {
                }
                return true;
        }
    }
}
