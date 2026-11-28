package defpackage;

import android.media.AudioRecord;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class L91 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ AudioRecord O;
    public final /* synthetic */ int P;

    public /* synthetic */ L91(AudioRecord audioRecord, int i, int i2) {
        this.N = i2;
        this.O = audioRecord;
        this.P = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int read;
        switch (this.N) {
            case 0:
                AudioRecord audioRecord = this.O;
                int i = this.P;
                byte[] bArr = new byte[i];
                while (O91.f) {
                    try {
                        int read2 = audioRecord.read(bArr, 0, i);
                        if (read2 > 0) {
                            byte[] copyOf = Arrays.copyOf(bArr, read2);
                            O91.a.f(read2, copyOf);
                            Iterator it = O91.b.iterator();
                            while (it.hasNext()) {
                                N91 n91 = (N91) it.next();
                                try {
                                    n91.b.a(copyOf);
                                } catch (Throwable unused) {
                                    String str = n91.a;
                                }
                            }
                        } else if (read2 == -6 || read2 == -3) {
                            return;
                        }
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                return;
            default:
                AudioRecord audioRecord2 = this.O;
                int i2 = this.P;
                R91 r91 = R91.a;
                short[] sArr = new short[1280];
                long currentTimeMillis = System.currentTimeMillis() + R91.b;
                while (R91.g && R91.i == i2 && System.currentTimeMillis() < currentTimeMillis && (read = audioRecord2.read(sArr, 0, 1280)) > 0) {
                    try {
                        C3841eW2.X.D(sArr, read);
                        r91.a(sArr, read, i2);
                    } catch (Throwable unused3) {
                    }
                }
                synchronized (r91) {
                    if (R91.e == audioRecord2) {
                        R91.e = null;
                    }
                    try {
                        if (audioRecord2.getRecordingState() == 3) {
                            audioRecord2.stop();
                        }
                    } catch (Throwable unused4) {
                    }
                    try {
                        audioRecord2.release();
                    } catch (Throwable unused5) {
                    }
                }
                return;
        }
    }
}
