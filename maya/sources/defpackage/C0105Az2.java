package defpackage;

import android.media.AudioRecord;
import android.os.SystemClock;
import java.io.File;
import java.util.List;

/* renamed from: Az2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0105Az2 {
    public final InterfaceC0959Jf0 a;
    public final InterfaceC0543Ff0 b;
    public final InterfaceC0439Ef0 c;
    public final InterfaceC0543Ff0 d;
    public final File e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public Thread i;
    public AudioRecord j;

    public C0105Az2(KW0 kw0, C6343oW0 c6343oW0, LW0 lw0, C6343oW0 c6343oW02, File file) {
        this.a = kw0;
        this.b = c6343oW0;
        this.c = lw0;
        this.d = c6343oW02;
        this.e = file;
    }

    public static void a(float f, int i, int i2, String str, String str2) {
        if (i > 0) {
            List list = AbstractC7460sz2.a;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (i < Math.max(1, i2 - 1) || f < 0.7f) {
                return;
            }
            AbstractC7460sz2.a = SK.m0(4, SK.e0(new C7210rz2(elapsedRealtime, str, i, i2, f, str2), AbstractC7460sz2.a));
        }
    }

    public final void b(String str) {
        if (this.g || this.h) {
            return;
        }
        this.h = true;
        this.b.l(str);
    }

    public final void c() {
        AudioRecord audioRecord = this.j;
        if (audioRecord == null) {
            return;
        }
        this.j = null;
        try {
            if (audioRecord.getRecordingState() == 3) {
                audioRecord.stop();
            }
        } catch (Throwable unused) {
        }
        try {
            audioRecord.release();
        } catch (Throwable unused2) {
        }
    }

    public final void d() {
        this.f = false;
        Thread thread = this.i;
        if (thread != null) {
            try {
                thread.join(300L);
            } catch (Throwable unused) {
            }
        }
        this.i = null;
        c();
    }
}
