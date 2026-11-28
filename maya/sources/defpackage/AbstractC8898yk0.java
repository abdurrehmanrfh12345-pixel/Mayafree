package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: yk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8898yk0 {
    public static final List a;
    public static final List b;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List m = TK.m(new C7898uk0("Hey Maya, aaj ka din bahut accha guzra, maza aaya", "Phone in your hand, your normal voice."), new C7898uk0("Mummy se baat hui, main thodi der me aa raha hoon", "Normal voice, in Hindi, like you talk every day."), new C7898uk0("The morning train reaches the station at seven thirty", "In English this time."), new C7898uk0("Ek, do, teen, chaar, paanch, chhe, saat, aath", "Put the phone on the table, about an arm's length away."), new C7898uk0("Shaadi me gaana bahut zor se baj raha tha", "A little louder, as if the room is noisy."), new C7898uk0("Sun na, aaj ka kaam bahut jaldi khatam hua", "Quietly, almost like a whisper-talk."));
        a = m;
        b = TK.m(m.get(3), m.get(1), m.get(4));
    }

    public static float[] a(Context context, int i) {
        WO2.d = BU2.i(BU2.f(i * 1000, 0L) + 2000, 15000L) + SystemClock.elapsedRealtime();
        File file = W5.a;
        AbstractC8195vw.u("GUARD enrol hold: live mic and wake word off for a ", i, "s take");
        try {
            return c(context, i);
        } finally {
            WO2.d = SystemClock.elapsedRealtime() + 1500;
        }
    }

    public static float b(List list) {
        float f = 1.0f;
        if (list.size() < 2) {
            return 1.0f;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            int size2 = list.size();
            for (int i3 = i2; i3 < size2; i3++) {
                H72 h72 = I72.g;
                float d = H72.d((float[]) list.get(i), (float[]) list.get(i3));
                if (d < f) {
                    f = d;
                }
            }
            i = i2;
        }
        return f;
    }

    public static float[] c(Context context, int i) {
        int i2;
        Iterable iterable;
        AutomaticGainControl create;
        NoiseSuppressor create2;
        AcousticEchoCanceler create3;
        int i3;
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        int i4 = 0;
        int mode = audioManager != null ? audioManager.getMode() : 0;
        if (audioManager != null) {
            try {
                audioManager.setMode(3);
            } catch (Throwable unused) {
            }
        }
        int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
        if (minBufferSize <= 0) {
            if (audioManager != null) {
                try {
                    audioManager.setMode(mode);
                } catch (Throwable unused2) {
                }
            }
            return null;
        }
        try {
            AudioRecord audioRecord = new AudioRecord(7, 16000, 16, 2, Math.max(minBufferSize, 32000));
            if (audioRecord.getState() != 1) {
                audioRecord.release();
                if (audioManager != null) {
                    try {
                        audioManager.setMode(mode);
                    } catch (Throwable unused3) {
                    }
                }
                return null;
            }
            int audioSessionId = audioRecord.getAudioSessionId();
            if (audioSessionId == 0) {
                iterable = H30.N;
                i2 = i;
            } else {
                ArrayList arrayList = new ArrayList();
                try {
                    if (AcousticEchoCanceler.isAvailable() && (create3 = AcousticEchoCanceler.create(audioSessionId)) != null) {
                        create3.setEnabled(true);
                        arrayList.add(create3);
                    }
                } catch (Throwable unused4) {
                }
                try {
                    if (NoiseSuppressor.isAvailable() && (create2 = NoiseSuppressor.create(audioSessionId)) != null) {
                        create2.setEnabled(true);
                        arrayList.add(create2);
                    }
                } catch (Throwable unused5) {
                }
                try {
                    if (AutomaticGainControl.isAvailable() && (create = AutomaticGainControl.create(audioSessionId)) != null) {
                        create.setEnabled(true);
                        arrayList.add(create);
                    }
                } catch (Throwable unused6) {
                }
                i2 = i;
                iterable = arrayList;
            }
            int i5 = i2 * 16000;
            float[] fArr = new float[i5];
            short[] sArr = new short[3200];
            try {
                audioRecord.startRecording();
                int i6 = 0;
                int i7 = 3200;
                while (i6 < i5) {
                    int read = audioRecord.read(sArr, i4, 3200);
                    if (read <= 0) {
                        break;
                    }
                    if (i7 > 0) {
                        i3 = Math.min(i7, read);
                        i7 -= i3;
                    } else {
                        i3 = i4;
                    }
                    while (i3 < read && i6 < i5) {
                        int i8 = i6 + 1;
                        fArr[i6] = sArr[i3] / 32768.0f;
                        i3++;
                        i6 = i8;
                    }
                    i4 = 0;
                }
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    try {
                        ((AudioEffect) it.next()).release();
                    } catch (Throwable unused7) {
                    }
                }
                try {
                    audioRecord.stop();
                } catch (Throwable unused8) {
                }
                try {
                    audioRecord.release();
                } catch (Throwable unused9) {
                }
                if (audioManager != null) {
                    try {
                        audioManager.setMode(mode);
                    } catch (Throwable unused10) {
                    }
                }
                if (i6 < 16000) {
                    return null;
                }
                return i6 == i5 ? fArr : Arrays.copyOf(fArr, i6);
            } catch (Exception unused11) {
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    try {
                        ((AudioEffect) it2.next()).release();
                    } catch (Throwable unused12) {
                    }
                }
                try {
                    audioRecord.stop();
                } catch (Throwable unused13) {
                }
                try {
                    audioRecord.release();
                } catch (Throwable unused14) {
                }
                if (audioManager != null) {
                    try {
                        audioManager.setMode(mode);
                    } catch (Throwable unused15) {
                    }
                }
                return null;
            } catch (Throwable th) {
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    try {
                        ((AudioEffect) it3.next()).release();
                    } catch (Throwable unused16) {
                    }
                }
                try {
                    audioRecord.stop();
                } catch (Throwable unused17) {
                }
                try {
                    audioRecord.release();
                } catch (Throwable unused18) {
                }
                if (audioManager != null) {
                    try {
                        audioManager.setMode(mode);
                    } catch (Throwable unused19) {
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception unused20) {
            if (audioManager != null) {
                try {
                    audioManager.setMode(mode);
                } catch (Throwable unused21) {
                }
            }
            return null;
        }
    }
}
