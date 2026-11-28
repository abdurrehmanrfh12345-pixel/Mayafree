package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class C50 {
    public final Context a;
    public final AudioManager c;
    public TextToSpeech e;
    public volatile boolean f;
    public AudioFocusRequest h;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final AS d = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public final C3886ei g = new C3886ei();
    public final RunnableC8484x50 i = new RunnableC8484x50(this, 0);

    public C50(Context context) {
        this.a = context;
        this.c = (AudioManager) context.getSystemService("audio");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C50 c50, W82 w82, boolean z, long j, CS cs) {
        C8984z50 c8984z50;
        int i;
        Object G;
        W82 w822 = w82;
        int i2 = 1;
        c50.getClass();
        if (cs instanceof C8984z50) {
            c8984z50 = (C8984z50) cs;
            int i3 = c8984z50.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8984z50.T = i3 - Integer.MIN_VALUE;
                C8984z50 c8984z502 = c8984z50;
                Object obj = c8984z502.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8984z502.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (!z) {
                        return Boolean.FALSE;
                    }
                    AudioManager audioManager = c50.c;
                    if (audioManager.getMode() == 2 || audioManager.getMode() == 3) {
                        File file = W5.a;
                        W5.c("EVENT voice=hunter-ondevice skipped: audio mode=" + audioManager.getMode());
                        return Boolean.FALSE;
                    }
                    C7752u92 c7752u92 = C7752u92.a;
                    c8984z502.Q = w822;
                    c8984z502.T = 1;
                    if (AbstractC2396Xa2.p(w822.a)) {
                        G = Boolean.FALSE;
                    } else {
                        Context applicationContext = c50.a.getApplicationContext();
                        C7252s92 c7252s92 = new C7252s92(new C8655xm(C7752u92.i(), false), 1);
                        G = C1779Rc1.Z.G(w82, j, new C6253o92(applicationContext, c7252s92, null, i2), c7252s92, new C7502t92(1, c7252s92, null), new M00(3, 2, null), V82.V, C7002r92.Q, c8984z502);
                    }
                    obj = G;
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    W82 w823 = c8984z502.Q;
                    LX2.c(obj);
                    w822 = w823;
                }
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                File file2 = W5.a;
                W5.c(!booleanValue ? AbstractC4244g8.j("EVENT voice=hunter-ondevice (asleep floor) chars=", w822.a.length()) : "EVENT voice=hunter-ondevice could not say it - the phone's voice takes it");
                return bool;
            }
        }
        c8984z50 = new C8984z50(c50, cs);
        C8984z50 c8984z5022 = c8984z50;
        Object obj2 = c8984z5022.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8984z5022.T;
        if (i != 0) {
        }
        Boolean bool2 = (Boolean) obj2;
        boolean booleanValue2 = bool2.booleanValue();
        File file22 = W5.a;
        W5.c(!booleanValue2 ? AbstractC4244g8.j("EVENT voice=hunter-ondevice (asleep floor) chars=", w822.a.length()) : "EVENT voice=hunter-ondevice could not say it - the phone's voice takes it");
        return bool2;
    }

    public final void a() {
        try {
            AudioFocusRequest audioFocusRequest = this.h;
            if (!(audioFocusRequest instanceof AudioFocusRequest)) {
                audioFocusRequest = null;
            }
            if (audioFocusRequest != null) {
                this.c.abandonAudioFocusRequest(audioFocusRequest);
            }
        } catch (Exception unused) {
        }
        this.h = null;
    }

    public final void c(TextToSpeech textToSpeech, String str) {
        try {
            AudioFocusRequest build = new AudioFocusRequest.Builder(3).setAudioAttributes(new AudioAttributes.Builder().setUsage(16).setContentType(1).build()).build();
            this.h = build;
            this.c.requestAudioFocus(build);
        } catch (Exception unused) {
        }
        String e = AT0.e(System.currentTimeMillis(), "maya_event_");
        textToSpeech.setOnUtteranceProgressListener(new A50(this, 0));
        textToSpeech.speak(str, 1, new Bundle(), e);
    }

    public final void d() {
        this.b.removeCallbacks(this.i);
        a();
        try {
            TextToSpeech textToSpeech = this.e;
            if (textToSpeech != null) {
                textToSpeech.stop();
            }
            TextToSpeech textToSpeech2 = this.e;
            if (textToSpeech2 != null) {
                textToSpeech2.shutdown();
            }
        } catch (Exception unused) {
        }
        this.e = null;
        this.f = false;
        this.g.clear();
    }

    public final boolean e(String str) {
        List<String> singletonList = Collections.singletonList(str);
        ArrayList arrayList = new ArrayList(UK.t(singletonList, 10));
        for (String str2 : singletonList) {
            C8252w92 c8252w92 = W82.c;
            arrayList.add(L03.t(str2));
        }
        return f(arrayList, 4000L);
    }

    public final boolean f(List list, long j) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC2396Xa2.p(((W82) obj).a)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        C8356wZ2 c8356wZ2 = I50.b;
        Context context = this.a;
        boolean z = c8356wZ2.x(context).a.getBoolean("_speak_when_silent", false);
        AudioManager audioManager = this.c;
        if (!z && audioManager.getRingerMode() == 0) {
            W5.c("EVENT quiet: ringer silent (Settings me 'silent pe bhi bolo' hai)");
            return false;
        }
        if (!z) {
            try {
                Object systemService = context.getSystemService("notification");
                NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                if (notificationManager != null && notificationManager.getCurrentInterruptionFilter() != 1) {
                    if (notificationManager.getCurrentInterruptionFilter() != 0) {
                        W5.c("EVENT quiet: do not disturb on");
                        return false;
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (audioManager.getMode() == 2 || audioManager.getMode() == 3) {
            File file = W5.a;
            AbstractC8195vw.u("EVENT quiet: audio mode=", audioManager.getMode(), " (call, or a mode a session left behind)");
            return false;
        }
        this.b.removeCallbacks(this.i);
        KX2.d(this.d, null, 0, new B50(arrayList, this, j, null), 3);
        return true;
    }
}
