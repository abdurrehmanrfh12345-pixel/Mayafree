package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.SpeechRecognizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: Au, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0082Au {
    public final Context a;
    public final AudioManager c;
    public volatile F82 e;
    public volatile F82 f;
    public SpeechRecognizer g;
    public volatile boolean h;
    public int i;
    public volatile boolean j;
    public InterfaceC0543Ff0 k;
    public volatile boolean l;
    public volatile boolean p;
    public volatile S82 r;
    public final RunnableC6688pu v;
    public final RunnableC6688pu w;
    public final RunnableC6688pu x;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final AS d = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public int m = -1;
    public int n = -1;
    public int o = -1;
    public volatile int q = 90;
    public final CopyOnWriteArrayList s = new CopyOnWriteArrayList();
    public volatile String t = "";
    public volatile EnumC0710Gv u = EnumC0710Gv.P;

    /* JADX WARN: Type inference failed for: r3v11, types: [pu] */
    /* JADX WARN: Type inference failed for: r3v12, types: [pu] */
    /* JADX WARN: Type inference failed for: r3v13, types: [pu] */
    public C0082Au(Context context) {
        this.a = context;
        this.c = (AudioManager) context.getSystemService("audio");
        final int i = 0;
        this.v = new Runnable(this) { // from class: pu
            public final /* synthetic */ C0082Au O;

            {
                this.O = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        C0082Au c0082Au = this.O;
                        if (c0082Au.h) {
                            return;
                        }
                        c0082Au.g();
                        return;
                    case 1:
                        EnumC6938qu enumC6938qu = EnumC6938qu.P;
                        C0082Au c0082Au2 = this.O;
                        c0082Au2.b.post(new D7(8, c0082Au2, enumC6938qu));
                        return;
                    default:
                        C0082Au c0082Au3 = this.O;
                        if (c0082Au3.h) {
                            return;
                        }
                        c0082Au3.g();
                        return;
                }
            }
        };
        final int i2 = 1;
        this.w = new Runnable(this) { // from class: pu
            public final /* synthetic */ C0082Au O;

            {
                this.O = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        C0082Au c0082Au = this.O;
                        if (c0082Au.h) {
                            return;
                        }
                        c0082Au.g();
                        return;
                    case 1:
                        EnumC6938qu enumC6938qu = EnumC6938qu.P;
                        C0082Au c0082Au2 = this.O;
                        c0082Au2.b.post(new D7(8, c0082Au2, enumC6938qu));
                        return;
                    default:
                        C0082Au c0082Au3 = this.O;
                        if (c0082Au3.h) {
                            return;
                        }
                        c0082Au3.g();
                        return;
                }
            }
        };
        final int i3 = 2;
        this.x = new Runnable(this) { // from class: pu
            public final /* synthetic */ C0082Au O;

            {
                this.O = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        C0082Au c0082Au = this.O;
                        if (c0082Au.h) {
                            return;
                        }
                        c0082Au.g();
                        return;
                    case 1:
                        EnumC6938qu enumC6938qu = EnumC6938qu.P;
                        C0082Au c0082Au2 = this.O;
                        c0082Au2.b.post(new D7(8, c0082Au2, enumC6938qu));
                        return;
                    default:
                        C0082Au c0082Au3 = this.O;
                        if (c0082Au3.h) {
                            return;
                        }
                        c0082Au3.g();
                        return;
                }
            }
        };
    }

    public static final EnumC6938qu a(C0082Au c0082Au, Bundle bundle) {
        ArrayList<String> stringArrayList;
        c0082Au.getClass();
        if (bundle == null || (stringArrayList = bundle.getStringArrayList("results_recognition")) == null) {
            return null;
        }
        if (!stringArrayList.isEmpty()) {
            stringArrayList.toString();
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!AbstractC3098bY2.c(next, c0082Au.s)) {
                LinkedHashSet linkedHashSet = AbstractC2161Uu.a;
                C2057Tu c = AbstractC2161Uu.c(next.toLowerCase(Locale.ROOT));
                EnumC6938qu enumC6938qu = c.a;
                if (enumC6938qu != null) {
                    c0082Au.u = c.b;
                    c0082Au.b.post(new D7(8, c0082Au, enumC6938qu));
                    return enumC6938qu;
                }
            }
        }
        return null;
    }

    public static final void b(C0082Au c0082Au) {
        int i;
        if (!c0082Au.h && (i = c0082Au.i) < 8) {
            c0082Au.i = i + 1;
            try {
                SpeechRecognizer speechRecognizer = c0082Au.g;
                if (speechRecognizer != null) {
                    speechRecognizer.destroy();
                }
            } catch (Throwable unused) {
            }
            c0082Au.g = null;
            c0082Au.b.postDelayed(c0082Au.x, 900L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c6 A[Catch: Exception -> 0x00cb, TRY_LEAVE, TryCatch #0 {Exception -> 0x00cb, blocks: (B:35:0x006e, B:37:0x007b, B:40:0x0086, B:43:0x008d, B:44:0x009a, B:47:0x009f, B:49:0x00c6), top: B:34:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(W82 w82, InterfaceC0439Ef0 interfaceC0439Ef0) {
        int streamMaxVolume;
        int l;
        int l2;
        int i;
        int i2;
        int l3;
        int i3 = 1;
        boolean z = !AbstractC2396Xa2.p(w82.a);
        CopyOnWriteArrayList copyOnWriteArrayList = this.s;
        if (z) {
            copyOnWriteArrayList.add(w82.a);
        }
        for (C1955Su1 c1955Su1 : w82.b) {
            StringBuilder sb = new StringBuilder();
            String str = c1955Su1.a.c;
            int length = str.length();
            boolean z2 = false;
            for (int i4 = 0; i4 < length; i4++) {
                char charAt = str.charAt(i4);
                if (charAt == '{') {
                    z2 = true;
                } else if (charAt == '}') {
                    sb.append(' ');
                    z2 = false;
                } else if (!z2) {
                    sb.append(charAt);
                }
            }
            if (!AbstractC2396Xa2.p(sb)) {
                copyOnWriteArrayList.add(sb.toString());
            }
        }
        if (!this.l) {
            this.l = true;
            try {
                this.m = this.c.getStreamVolume(2);
            } catch (Exception unused) {
            }
            try {
                if (this.p) {
                    int streamMaxVolume2 = this.c.getStreamMaxVolume(2);
                    int i5 = this.q;
                    if (streamMaxVolume2 > 0 && (l3 = BU2.l(i5, 0, 100)) > 0) {
                        i = BU2.l(Math.round((l3 * streamMaxVolume2) / 100.0f), 1, streamMaxVolume2);
                        i2 = this.m;
                        if (i > i2) {
                            i = i2;
                        }
                        this.o = i;
                        this.a.getApplicationContext().getSharedPreferences("maya_call_announcer", 0).edit().putInt("ducked_ring_volume", this.m).putInt("ducked_ring_target", i).apply();
                        if (i < this.m) {
                            this.c.setStreamVolume(2, i, 0);
                        }
                        this.n = this.c.getStreamVolume(3);
                        streamMaxVolume = this.c.getStreamMaxVolume(3);
                        AudioManager audioManager = this.c;
                        if (streamMaxVolume > 0 && (l = BU2.l(90, 0, 100)) > 0) {
                            l2 = BU2.l(Math.round((l * streamMaxVolume) / 100.0f), 1, streamMaxVolume);
                            if (l2 < 1) {
                                i3 = l2;
                            }
                            audioManager.setStreamVolume(3, i3, 0);
                        }
                        l2 = 0;
                        if (l2 < 1) {
                        }
                        audioManager.setStreamVolume(3, i3, 0);
                    }
                }
                this.n = this.c.getStreamVolume(3);
                streamMaxVolume = this.c.getStreamMaxVolume(3);
                AudioManager audioManager2 = this.c;
                if (streamMaxVolume > 0) {
                    l2 = BU2.l(Math.round((l * streamMaxVolume) / 100.0f), 1, streamMaxVolume);
                    if (l2 < 1) {
                    }
                    audioManager2.setStreamVolume(3, i3, 0);
                }
                l2 = 0;
                if (l2 < 1) {
                }
                audioManager2.setStreamVolume(3, i3, 0);
            } catch (Exception unused2) {
            }
            i = 0;
            i2 = this.m;
            if (i > i2) {
            }
            this.o = i;
            this.a.getApplicationContext().getSharedPreferences("maya_call_announcer", 0).edit().putInt("ducked_ring_volume", this.m).putInt("ducked_ring_target", i).apply();
            if (i < this.m) {
            }
        }
        this.e = KX2.d(this.d, null, 0, new C7437su(this, w82, interfaceC0439Ef0, null), 3);
    }

    public final Intent d() {
        Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        intent.putExtra("android.speech.extra.LANGUAGE", "hi-IN");
        intent.putExtra("android.speech.extra.LANGUAGE_PREFERENCE", "en-IN");
        intent.putExtra("android.speech.extra.MAX_RESULTS", 5);
        intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
        intent.putExtra("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS", 4000);
        intent.putExtra("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS", 1500L);
        intent.putExtra("android.speech.extras.SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS", 1500L);
        intent.putExtra("calling_package", this.a.getPackageName());
        return intent;
    }

    public final void e() {
        int i;
        if (this.l) {
            this.l = false;
            if (this.m >= 0) {
                try {
                    i = this.c.getStreamVolume(2);
                } catch (Exception unused) {
                    i = this.o;
                }
                int i2 = this.o;
                if (i2 < 0 || i == i2) {
                    try {
                        this.c.setStreamVolume(2, this.m, 0);
                    } catch (Exception unused2) {
                    }
                }
                this.m = -1;
            }
            this.o = -1;
            try {
                this.a.getApplicationContext().getSharedPreferences("maya_call_announcer", 0).edit().remove("ducked_ring_volume").remove("ducked_ring_target").apply();
            } catch (Exception unused3) {
            }
            int i3 = this.n;
            if (i3 >= 0) {
                try {
                    this.c.setStreamVolume(3, i3, 0);
                } catch (Exception unused4) {
                }
                this.n = -1;
            }
        }
    }

    public final void f() {
        F82 f82 = this.e;
        if (f82 != null) {
            f82.g(null);
        }
        this.e = null;
        F82 f822 = this.f;
        if (f822 != null) {
            f822.g(null);
        }
        this.f = null;
        h();
    }

    public final void g() {
        try {
            SpeechRecognizer createSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(this.a);
            this.g = createSpeechRecognizer;
            createSpeechRecognizer.setRecognitionListener(new C8937yu(this));
            createSpeechRecognizer.startListening(d());
        } catch (Exception unused) {
            this.b.post(new D7(8, this, EnumC6938qu.P));
        }
    }

    public final void h() {
        S82 s82 = this.r;
        if (s82 != null) {
            s82.a();
        }
        this.r = null;
        try {
            SpeechRecognizer speechRecognizer = this.g;
            if (speechRecognizer != null) {
                speechRecognizer.destroy();
            }
        } catch (Exception unused) {
        }
        this.g = null;
        this.b.removeCallbacksAndMessages(null);
        e();
    }
}
