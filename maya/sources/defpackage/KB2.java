package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.getmaya.android.R;
import java.io.File;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class KB2 {
    public static final M92 a;
    public static final M92 b;
    public static volatile MediaPlayer c;

    static {
        M92 b2 = AbstractC8066vP2.b(Boolean.FALSE);
        a = b2;
        b = b2;
    }

    public static void a(Context context, int i) {
        boolean z;
        int i2;
        Context applicationContext = context.getApplicationContext();
        String concat = "welcome_".concat(AbstractC8452wx2.n(i).toLowerCase(Locale.ROOT));
        SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("maya_first_run", 0);
        try {
            z = sharedPreferences.getBoolean(concat, false);
        } catch (Exception unused) {
            z = true;
        }
        if (z) {
            return;
        }
        try {
            sharedPreferences.edit().putBoolean(concat, true).apply();
        } catch (Throwable unused2) {
        }
        Object systemService = applicationContext.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null && audioManager.getMode() != 0) {
            File file = W5.a;
            AbstractC8195vw.v("WELCOME skipped ", AbstractC8452wx2.n(i), " in_call");
            return;
        }
        b();
        try {
            Resources resources = applicationContext.getResources();
            int C = AbstractC8195vw.C(i);
            if (C == 0) {
                i2 = R.raw.welcome_key;
            } else if (C == 1) {
                i2 = R.raw.welcome_perms;
            } else if (C == 2) {
                i2 = R.raw.welcome_perms_first;
            } else {
                if (C != 3) {
                    throw new RuntimeException();
                }
                i2 = R.raw.welcome_home;
            }
            AssetFileDescriptor openRawResourceFd = resources.openRawResourceFd(i2);
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build());
            try {
                mediaPlayer.setDataSource(openRawResourceFd.getFileDescriptor(), openRawResourceFd.getStartOffset(), openRawResourceFd.getLength());
                PZ2.s(openRawResourceFd, null);
                mediaPlayer.setOnPreparedListener(new C7424sq2(1));
                mediaPlayer.setOnCompletionListener(new C1148La1(1));
                mediaPlayer.setOnErrorListener(new C1251Ma1(1));
                c = mediaPlayer;
                M92 m92 = a;
                Boolean bool = Boolean.TRUE;
                m92.getClass();
                m92.j(null, bool);
                mediaPlayer.prepareAsync();
                File file2 = W5.a;
                W5.c("WELCOME played ".concat(AbstractC8452wx2.n(i)));
            } finally {
            }
        } catch (Exception e) {
            M92 m922 = a;
            Boolean bool2 = Boolean.FALSE;
            m922.getClass();
            m922.j(null, bool2);
            c = null;
            File file3 = W5.a;
            IB0.l("WELCOME failed ", AbstractC8452wx2.n(i), " ", e.getClass().getSimpleName());
        }
    }

    public static void b() {
        MediaPlayer mediaPlayer = c;
        if (mediaPlayer == null) {
            return;
        }
        c = null;
        M92 m92 = a;
        Boolean bool = Boolean.FALSE;
        m92.getClass();
        m92.j(null, bool);
        try {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
        } catch (Throwable unused) {
        }
        try {
            mediaPlayer.release();
        } catch (Throwable unused2) {
        }
    }
}
