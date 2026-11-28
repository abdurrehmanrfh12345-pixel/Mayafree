package defpackage;

import android.media.SoundPool;

/* renamed from: qg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C6883qg0 implements SoundPool.OnLoadCompleteListener {
    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
        if (i2 == 0) {
            C7882ug0.f.add(Integer.valueOf(i));
        }
    }
}
