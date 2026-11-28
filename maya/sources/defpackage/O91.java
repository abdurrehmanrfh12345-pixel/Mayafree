package defpackage;

import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class O91 {
    public static final C1219Ls1 a = new C1219Ls1(0);
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static final Object c = new Object();
    public static volatile AudioRecord d;
    public static volatile Thread e;
    public static volatile boolean f;
    public static AcousticEchoCanceler g;
    public static NoiseSuppressor h;
    public static AutomaticGainControl i;

    public static void a() {
        try {
            AcousticEchoCanceler acousticEchoCanceler = g;
            if (acousticEchoCanceler != null) {
                acousticEchoCanceler.release();
            }
        } catch (Throwable unused) {
        }
        g = null;
        try {
            NoiseSuppressor noiseSuppressor = h;
            if (noiseSuppressor != null) {
                noiseSuppressor.release();
            }
        } catch (Throwable unused2) {
        }
        h = null;
        try {
            AutomaticGainControl automaticGainControl = i;
            if (automaticGainControl != null) {
                automaticGainControl.release();
            }
        } catch (Throwable unused3) {
        }
        i = null;
    }

    public static void b(N91 n91) {
        if (n91 == null) {
            return;
        }
        synchronized (c) {
            CopyOnWriteArrayList copyOnWriteArrayList = b;
            copyOnWriteArrayList.remove(n91);
            if (!copyOnWriteArrayList.isEmpty()) {
                copyOnWriteArrayList.size();
                return;
            }
            if (f || d != null) {
                f = false;
                Thread thread = e;
                if (thread != null) {
                    try {
                        thread.join(500L);
                    } catch (Throwable unused) {
                    }
                }
                e = null;
                a();
                AudioRecord audioRecord = d;
                if (audioRecord != null) {
                    try {
                        audioRecord.stop();
                    } catch (Throwable unused2) {
                    }
                    try {
                        audioRecord.release();
                    } catch (Throwable unused3) {
                    }
                }
                d = null;
                C1219Ls1 c1219Ls1 = a;
                synchronized (c1219Ls1.N) {
                    Arrays.fill((short[]) c1219Ls1.R, (short) 0);
                    c1219Ls1.P = c1219Ls1.O;
                }
            }
        }
    }

    public static N91 c(String str, M91 m91) {
        Object rk1;
        synchronized (c) {
            N91 n91 = new N91(str, m91);
            CopyOnWriteArrayList copyOnWriteArrayList = b;
            copyOnWriteArrayList.add(n91);
            if (f) {
                copyOnWriteArrayList.size();
                return n91;
            }
            int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
            if (minBufferSize <= 0) {
                copyOnWriteArrayList.remove(n91);
                return null;
            }
            int max = Math.max(minBufferSize, 12800);
            try {
                AudioRecord audioRecord = new AudioRecord(7, 16000, 16, 2, max);
                if (audioRecord.getState() != 1) {
                    try {
                        audioRecord.release();
                    } catch (Throwable unused) {
                    }
                    b.remove(n91);
                    return null;
                }
                audioRecord.getAudioSessionId();
                int audioSessionId = audioRecord.getAudioSessionId();
                if (audioSessionId != 0) {
                    try {
                        if (AcousticEchoCanceler.isAvailable()) {
                            AcousticEchoCanceler create = AcousticEchoCanceler.create(audioSessionId);
                            if (create != null) {
                                create.setEnabled(true);
                            } else {
                                create = null;
                            }
                            g = create;
                        }
                        if (NoiseSuppressor.isAvailable()) {
                            NoiseSuppressor create2 = NoiseSuppressor.create(audioSessionId);
                            if (create2 != null) {
                                create2.setEnabled(true);
                            } else {
                                create2 = null;
                            }
                            h = create2;
                        }
                        if (AutomaticGainControl.isAvailable()) {
                            AutomaticGainControl create3 = AutomaticGainControl.create(audioSessionId);
                            if (create3 != null) {
                                create3.setEnabled(true);
                            } else {
                                create3 = null;
                            }
                            i = create3;
                        }
                    } catch (Exception unused2) {
                    }
                    try {
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                }
                audioRecord.startRecording();
                rk1 = C0589Fq2.a;
                if (SK1.a(rk1) != null) {
                    a();
                    try {
                        audioRecord.release();
                    } catch (Throwable unused3) {
                    }
                    b.remove(n91);
                    return null;
                }
                d = audioRecord;
                f = true;
                Thread thread = new Thread(new L91(audioRecord, max, 0), "maya-micbus");
                thread.setPriority(9);
                thread.start();
                e = thread;
                return n91;
            } catch (Throwable unused4) {
                b.remove(n91);
                return null;
            }
        }
    }
}
