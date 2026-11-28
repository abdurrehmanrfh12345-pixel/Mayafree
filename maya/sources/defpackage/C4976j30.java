package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: j30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4976j30 {
    public static final Object j = new Object();
    public static volatile C4976j30 k;
    public final ReentrantReadWriteLock a;
    public final C5890mi b;
    public volatile int c;
    public final Handler d;
    public final C3974f30 e;
    public final InterfaceC4727i30 f;
    public final C7562tO2 g;
    public final int h;
    public final IV i;

    public C4976j30(C1159Ld0 c1159Ld0) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = 3;
        InterfaceC4727i30 interfaceC4727i30 = c1159Ld0.a;
        this.f = interfaceC4727i30;
        int i = c1159Ld0.b;
        this.h = i;
        this.i = c1159Ld0.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new C5890mi(0);
        this.g = new C7562tO2(26);
        C3974f30 c3974f30 = new C3974f30(this);
        this.e = c3974f30;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                interfaceC4727i30.a(new C3723e30(c3974f30));
            } catch (Throwable th2) {
                e(th2);
            }
        }
    }

    public static C4976j30 a() {
        C4976j30 c4976j30;
        synchronized (j) {
            c4976j30 = k;
            AbstractC9082zT2.h("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", c4976j30 != null);
        }
        return c4976j30;
    }

    public static boolean c() {
        return k != null;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void d() {
        AbstractC9082zT2.h("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.h == 1);
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            C3974f30 c3974f30 = this.e;
            C4976j30 c4976j30 = c3974f30.a;
            try {
                c4976j30.f.a(new C3723e30(c3974f30));
            } catch (Throwable th) {
                c4976j30.e(th);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new RunnableC2581Yv(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 1;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new RunnableC2581Yv(arrayList, this.c, (Throwable) null));
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4 A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:69:0x0062, B:72:0x0067, B:74:0x006b, B:76:0x0078, B:31:0x0094, B:33:0x009e, B:35:0x00a1, B:37:0x00a4, B:39:0x00b4, B:41:0x00b7, B:46:0x00c6, B:49:0x00cd, B:51:0x00e4, B:29:0x008a), top: B:68:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e4 A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #0 {all -> 0x0087, blocks: (B:69:0x0062, B:72:0x0067, B:74:0x006b, B:76:0x0078, B:31:0x0094, B:33:0x009e, B:35:0x00a1, B:37:0x00a4, B:39:0x00b4, B:41:0x00b7, B:46:0x00c6, B:49:0x00cd, B:51:0x00e4, B:29:0x008a), top: B:68:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ef  */
    /* JADX WARN: Type inference failed for: r0v6, types: [rr2, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence g(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5;
        C7178rr2 c7178rr2;
        C2248Vp2[] c2248Vp2Arr;
        AbstractC9082zT2.h("Not initialized yet", b() == 1);
        if (i < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        AbstractC9082zT2.d("start should be <= than end", i <= i2);
        C7178rr2 c7178rr22 = null;
        c7178rr22 = null;
        if (charSequence == null) {
            return null;
        }
        AbstractC9082zT2.d("start should be < than charSequence length", i <= charSequence.length());
        AbstractC9082zT2.d("end should be < than charSequence length", i2 <= charSequence.length());
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        boolean z = i3 == 1;
        C4526hF2 c4526hF2 = this.e.b;
        c4526hF2.getClass();
        boolean z2 = charSequence instanceof C8244w72;
        if (z2) {
            ((C8244w72) charSequence).a();
        }
        if (!z2) {
            try {
                if (!(charSequence instanceof Spannable)) {
                    if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, C2248Vp2.class) <= i2) {
                        ?? obj = new Object();
                        obj.N = false;
                        obj.O = new SpannableString(charSequence);
                        c7178rr22 = obj;
                    }
                    if (c7178rr22 != null && (c2248Vp2Arr = (C2248Vp2[]) c7178rr22.O.getSpans(i, i2, C2248Vp2.class)) != null && c2248Vp2Arr.length > 0) {
                        for (C2248Vp2 c2248Vp2 : c2248Vp2Arr) {
                            int spanStart = c7178rr22.O.getSpanStart(c2248Vp2);
                            int spanEnd = c7178rr22.O.getSpanEnd(c2248Vp2);
                            if (spanStart != i2) {
                                c7178rr22.removeSpan(c2248Vp2);
                            }
                            i = Math.min(spanStart, i);
                            i2 = Math.max(spanEnd, i2);
                        }
                    }
                    i4 = i;
                    i5 = i2;
                    if (i4 != i5 && i4 < charSequence.length()) {
                        c7178rr2 = (C7178rr2) c4526hF2.H(charSequence, i4, i5, Reader.READ_DONE, z, new C6527pF2(c7178rr22, (C7562tO2) c4526hF2.O, false, 5));
                        if (c7178rr2 != null) {
                            if (!z2) {
                                return charSequence;
                            }
                            return charSequence;
                        }
                        Spannable spannable = c7178rr2.O;
                        if (z2) {
                            ((C8244w72) charSequence).b();
                        }
                        return spannable;
                    }
                    return charSequence;
                }
            } finally {
                if (z2) {
                    ((C8244w72) charSequence).b();
                }
            }
        }
        c7178rr22 = new C7178rr2((Spannable) charSequence);
        if (c7178rr22 != null) {
            while (r1 < r3) {
            }
        }
        i4 = i;
        i5 = i2;
        if (i4 != i5) {
            c7178rr2 = (C7178rr2) c4526hF2.H(charSequence, i4, i5, Reader.READ_DONE, z, new C6527pF2(c7178rr22, (C7562tO2) c4526hF2.O, false, 5));
            if (c7178rr2 != null) {
            }
        }
        return charSequence;
    }

    public final void h(AbstractC4476h30 abstractC4476h30) {
        AbstractC9082zT2.g(abstractC4476h30, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c != 1 && this.c != 2) {
                this.b.add(abstractC4476h30);
                this.a.writeLock().unlock();
            }
            this.d.post(new RunnableC2581Yv(Arrays.asList(abstractC4476h30), this.c, (Throwable) null));
            this.a.writeLock().unlock();
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public final void i(EditorInfo editorInfo) {
        if (b() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        C3974f30 c3974f30 = this.e;
        c3974f30.getClass();
        Bundle bundle = editorInfo.extras;
        F91 f91 = (F91) c3974f30.c.O;
        int a = f91.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", a != 0 ? ((ByteBuffer) f91.Q).getInt(a + f91.N) : 0);
        Bundle bundle2 = editorInfo.extras;
        c3974f30.a.getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
