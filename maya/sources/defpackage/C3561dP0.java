package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: dP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3561dP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MainActivity R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3561dP0(MainActivity mainActivity, CS cs) {
        super(2, cs);
        this.R = mainActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3561dP0 c3561dP0 = (C3561dP0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3561dP0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3561dP0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AtomicBoolean atomicBoolean = AbstractC1355Na1.a;
        Context applicationContext = this.R.getApplicationContext();
        AtomicBoolean atomicBoolean2 = AbstractC1355Na1.a;
        if (!atomicBoolean2.get()) {
            Context applicationContext2 = applicationContext.getApplicationContext();
            int[] iArr = C0723Gy0.a;
            long a = C0723Gy0.a(applicationContext2);
            String d = C0723Gy0.d(applicationContext2);
            if (a != 0 && d != null && d.length() != 0 && a != -2446057821426233134L && !Boolean.valueOf(d.equalsIgnoreCase((String) C0723Gy0.b.getValue())).booleanValue() && atomicBoolean2.compareAndSet(false, true)) {
                try {
                    AssetFileDescriptor openRawResourceFd = applicationContext2.getResources().openRawResourceFd(R.raw.modmc);
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build());
                    try {
                        mediaPlayer.setDataSource(openRawResourceFd.getFileDescriptor(), openRawResourceFd.getStartOffset(), openRawResourceFd.getLength());
                        PZ2.s(openRawResourceFd, null);
                        mediaPlayer.setOnCompletionListener(new C1148La1(0));
                        mediaPlayer.setOnErrorListener(new C1251Ma1(0));
                        mediaPlayer.prepare();
                        mediaPlayer.start();
                        W5.c("MODTRAP played");
                    } finally {
                    }
                } catch (Exception e) {
                    File file = W5.a;
                    W5.c("MODTRAP failed ".concat(e.getClass().getSimpleName()));
                }
            }
        }
        return C0589Fq2.a;
    }
}
