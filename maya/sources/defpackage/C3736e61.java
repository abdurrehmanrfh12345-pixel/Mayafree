package defpackage;

import android.media.MediaPlayer;

/* renamed from: e61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3736e61 implements MediaPlayer.OnVideoSizeChangedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C3736e61(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        switch (this.a) {
            case 0:
                E61 e61 = (E61) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                e61.A.n = i;
                e61.A.o = i2;
                return;
            default:
                C7940uu2 c7940uu2 = (C7940uu2) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                c7940uu2.j.n = i;
                c7940uu2.j.o = i2;
                return;
        }
    }
}
