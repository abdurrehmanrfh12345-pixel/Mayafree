package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import android.view.Surface;
import android.view.ViewParent;
import android.view.WindowManager;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: i40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC4731i40 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;

    public /* synthetic */ RunnableC4731i40(int i, Object obj, Object obj2) {
        this.N = i;
        this.P = obj;
        this.O = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W30 w30;
        Executor executor;
        switch (this.N) {
            case 0:
                C5231k40 c5231k40 = (C5231k40) this.P;
                MediaFormat mediaFormat = (MediaFormat) this.O;
                if (c5231k40.i) {
                    String str = c5231k40.j.a;
                    return;
                }
                switch (AbstractC8195vw.C(c5231k40.j.C)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        synchronized (c5231k40.j.b) {
                            C5731m40 c5731m40 = c5231k40.j;
                            w30 = c5731m40.q;
                            executor = c5731m40.r;
                        }
                        try {
                            executor.execute(new RunnableC4731i40(1, w30, mediaFormat));
                            return;
                        } catch (RejectedExecutionException unused) {
                            String str2 = c5231k40.j.a;
                            return;
                        }
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(AbstractC3830eU.s(c5231k40.j.C)));
                }
            case 1:
                ((W30) this.P).d(new N2((MediaFormat) this.O, 10));
                return;
            case 2:
                ((W30) this.P).c((P30) this.O);
                return;
            case 3:
                ((T30) this.P).a((Surface) this.O);
                return;
            case 4:
                break;
            case 5:
                final C50 c50 = (C50) this.P;
                String str3 = ((W82) this.O).a;
                TextToSpeech textToSpeech = c50.e;
                if (textToSpeech != null && c50.f) {
                    c50.c(textToSpeech, str3);
                    return;
                }
                c50.g.h(str3);
                if (textToSpeech == null) {
                    c50.e = new TextToSpeech(c50.a.getApplicationContext(), new TextToSpeech.OnInitListener() { // from class: y50
                        @Override // android.speech.tts.TextToSpeech.OnInitListener
                        public final void onInit(int i) {
                            Object obj;
                            Set<Voice> set;
                            C50 c502 = C50.this;
                            if (i != 0) {
                                File file = W5.a;
                                AbstractC8195vw.u("EVENT device voice init failed (", i, ")");
                                c502.g.clear();
                                return;
                            }
                            TextToSpeech textToSpeech2 = c502.e;
                            if (textToSpeech2 == null) {
                                return;
                            }
                            textToSpeech2.setAudioAttributes(new AudioAttributes.Builder().setUsage(16).setContentType(1).build());
                            Iterator it = TK.m(new Locale("en", "IN"), Locale.UK, Locale.US).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it.next();
                                int isLanguageAvailable = textToSpeech2.isLanguageAvailable((Locale) obj);
                                if (isLanguageAvailable == 0 || isLanguageAvailable == 1 || isLanguageAvailable == 2) {
                                    break;
                                }
                            }
                            Locale locale = (Locale) obj;
                            if (locale != null) {
                                textToSpeech2.setLanguage(locale);
                            }
                            try {
                                set = textToSpeech2.getVoices();
                            } catch (Exception unused2) {
                                set = null;
                            }
                            if (set != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : set) {
                                    Voice voice = (Voice) obj2;
                                    Locale locale2 = voice.getLocale();
                                    if (TX2.b(locale2 != null ? locale2.getLanguage() : null, "en") && !voice.isNetworkConnectionRequired()) {
                                        Set<String> features = voice.getFeatures();
                                        if (features == null) {
                                            features = M30.N;
                                        }
                                        if (!features.contains("notInstalled")) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                }
                                Voice voice2 = (Voice) SK.Y(arrayList, AbstractC6467p03.a(C4718i10.g0, C4718i10.h0, C4718i10.i0));
                                if (voice2 != null) {
                                    try {
                                        textToSpeech2.setVoice(voice2);
                                    } catch (Exception unused3) {
                                    }
                                }
                            }
                            c502.f = true;
                            c502.b.post(new RunnableC4731i40(4, c502, textToSpeech2));
                        }
                    });
                    return;
                }
                return;
            case 6:
                ((C2002Tg0) this.P).a((Context) this.O);
                return;
            case 7:
                ((NM1) this.P).c();
                NM1 nm1 = (NM1) this.O;
                if (nm1 != null) {
                    nm1.c();
                    return;
                }
                return;
            case 8:
                ((C7371sd1) ((C4275gF2) this.P).O).g((PJ0) this.O);
                return;
            case 9:
                QJ0 qj0 = (QJ0) ((C7371sd1) ((C4275gF2) this.P).O).c();
                C2165Uv c2165Uv = (C2165Uv) this.O;
                if (qj0 == null) {
                    c2165Uv.c(new IllegalStateException("Observable has not yet been initialized with a value."));
                    return;
                } else {
                    c2165Uv.b(qj0.a);
                    return;
                }
            case 10:
                PJ0 pj0 = (PJ0) this.P;
                if (pj0.N.get()) {
                    QJ0 qj02 = (QJ0) this.O;
                    qj02.getClass();
                    pj0.O.b(qj02.a);
                    return;
                }
                return;
            case 11:
                MayaForegroundService mayaForegroundService = (MayaForegroundService) this.P;
                C7785uI c7785uI = mayaForegroundService.a0;
                if (c7785uI == null) {
                    c7785uI = new C7785uI(mayaForegroundService.getApplicationContext());
                    c7785uI.S = new LW0(mayaForegroundService, 16);
                    mayaForegroundService.a0 = c7785uI;
                }
                Context context = (Context) c7785uI.O;
                if (Settings.canDrawOverlays(context)) {
                    C6040nJ c6040nJ = (C6040nJ) c7785uI.Q;
                    if (c6040nJ == null) {
                        c6040nJ = new C6040nJ(context);
                        c6040nJ.setOnStop(new C7535tI(c7785uI, 0));
                        c6040nJ.setOnMinimize(new C7535tI(c7785uI, 1));
                        c6040nJ.setOnExpand(new C7535tI(c7785uI, 2));
                        c7785uI.Q = c6040nJ;
                    }
                    c6040nJ.setTitle((String) this.O);
                    c7785uI.N = false;
                    c6040nJ.setCollapsed(false);
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) c7785uI.R;
                    if (layoutParams == null) {
                        layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 776, -3);
                        layoutParams.gravity = 8388659;
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 30) {
                            layoutParams.setFitInsetsTypes(0);
                            layoutParams.layoutInDisplayCutoutMode = 3;
                        } else if (i >= 28) {
                            layoutParams.layoutInDisplayCutoutMode = 1;
                        }
                        c7785uI.R = layoutParams;
                    }
                    c7785uI.b(layoutParams, false);
                    try {
                        ViewParent parent = c6040nJ.getParent();
                        WindowManager windowManager = (WindowManager) c7785uI.P;
                        if (parent == null) {
                            windowManager.addView(c6040nJ, layoutParams);
                        } else {
                            windowManager.updateViewLayout(c6040nJ, layoutParams);
                        }
                        return;
                    } catch (Exception unused2) {
                        c7785uI.Q = null;
                        c7785uI.R = null;
                        return;
                    }
                }
                return;
            case 12:
                MediaPlayer mediaPlayer = (MediaPlayer) this.O;
                try {
                    mediaPlayer.stop();
                } catch (Throwable unused3) {
                }
                try {
                    mediaPlayer.release();
                } catch (Throwable unused4) {
                }
                E61 e61 = (E61) this.P;
                KX2.d(e61.x, null, 0, new B61(e61, null), 3);
                return;
            case TYPE_UINT32_VALUE:
                D91 d91 = (D91) this.P;
                d91.getClass();
                ((InterfaceC7438su0) this.O).c(d91);
                return;
            case TYPE_ENUM_VALUE:
                ((YB1) this.P).a((C5373kd2) this.O);
                return;
            case 15:
                ((C6264oC1) ((C0123Be0) this.P).O).a0.a((C5373kd2) this.O);
                return;
            case 16:
                LC1 lc1 = (LC1) this.P;
                lc1.getClass();
                C0046Al c0046Al = (C0046Al) this.O;
                MC1 mc1 = c0046Al.a;
                try {
                    if (mc1.a == null) {
                        AbstractC7102rY2.n().execute(new RunnableC4731i40(17, mc1, lc1.b(c0046Al)));
                    } else {
                        AbstractC7102rY2.n().execute(new RunnableC4731i40(18, mc1, lc1.c(c0046Al)));
                    }
                    return;
                } catch (C4182ft0 e) {
                    AbstractC7102rY2.n().execute(new RunnableC4731i40(19, mc1, e));
                    return;
                } catch (OutOfMemoryError e2) {
                    AbstractC7102rY2.n().execute(new RunnableC4731i40(19, mc1, new C4182ft0(0, "Processing failed due to low memory.", e2)));
                    return;
                } catch (RuntimeException e3) {
                    AbstractC7102rY2.n().execute(new RunnableC4731i40(19, mc1, new C4182ft0(0, "Processing failed.", e3)));
                    return;
                }
            case TYPE_SINT32_VALUE:
                WJ1 wj1 = ((MC1) this.P).f;
                wj1.getClass();
                AbstractC2811aP2.a();
                if (wj1.g) {
                    return;
                }
                AbstractC9082zT2.h("onImageCaptured() must be called before onFinalResult()", wj1.c.O.isDone());
                wj1.a();
                C2021Tl c2021Tl = wj1.a;
                c2021Tl.getClass();
                c2021Tl.b.execute(new RunnableC4731i40(27, c2021Tl, (InterfaceC7188ru0) this.O));
                return;
            case TYPE_SINT64_VALUE:
                WJ1 wj12 = ((MC1) this.P).f;
                wj12.getClass();
                AbstractC2811aP2.a();
                if (wj12.g) {
                    return;
                }
                AbstractC9082zT2.h("onImageCaptured() must be called before onFinalResult()", wj12.c.O.isDone());
                wj12.a();
                C2021Tl c2021Tl2 = wj12.a;
                c2021Tl2.getClass();
                c2021Tl2.b.execute(new RunnableC4731i40(28, c2021Tl2, (C0123Be0) this.O));
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                WJ1 wj13 = ((MC1) this.P).f;
                wj13.getClass();
                AbstractC2811aP2.a();
                if (wj13.g) {
                    return;
                }
                AbstractC9082zT2.h("onImageCaptured() must be called before onFinalResult()", wj13.c.O.isDone());
                wj13.a();
                AbstractC2811aP2.a();
                C2021Tl c2021Tl3 = wj13.a;
                c2021Tl3.getClass();
                c2021Tl3.b.execute(new RunnableC4731i40(26, c2021Tl3, (C4182ft0) this.O));
                return;
            case 20:
                ((ProfileInstallerInitializer) this.P).getClass();
                (Build.VERSION.SDK_INT >= 28 ? AbstractC4517hD1.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC2971b3((Context) this.O, 4), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 21:
                ((EF1) this.P).c.execute(new WB1((V30) this.O, 2));
                return;
            case 22:
                ((C0358Dl) this.P).V.a((AbstractC1956Su2) this.O);
                return;
            case 23:
                ((HX2) this.P).c((Typeface) this.O);
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C3619dd2 c3619dd2 = (C3619dd2) this.P;
                c3619dd2.getClass();
                ((PQ) ((AtomicReference) this.O).get()).a(new C1397Nl(c3619dd2));
                return;
            case 25:
                ((C9130zf2) this.P).R.remove((WJ1) this.O);
                return;
            case 26:
                C2021Tl c2021Tl4 = (C2021Tl) this.P;
                TU2 tu2 = c2021Tl4.c;
                boolean z = tu2 != null;
                InterfaceC3430ct0 interfaceC3430ct0 = c2021Tl4.d;
                boolean z2 = interfaceC3430ct0 != null;
                C4182ft0 c4182ft0 = (C4182ft0) this.O;
                if (z && !z2) {
                    Objects.requireNonNull(tu2);
                    tu2.i(c4182ft0);
                    return;
                } else {
                    if (!z2 || z) {
                        throw new IllegalStateException("One and only one callback is allowed.");
                    }
                    Objects.requireNonNull(interfaceC3430ct0);
                    interfaceC3430ct0.m(c4182ft0);
                    return;
                }
            case 27:
                TU2 tu22 = ((C2021Tl) this.P).c;
                Objects.requireNonNull(tu22);
                InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) this.O;
                Objects.requireNonNull(interfaceC7188ru0);
                tu22.h(interfaceC7188ru0);
                return;
            case 28:
                InterfaceC3430ct0 interfaceC3430ct02 = ((C2021Tl) this.P).d;
                Objects.requireNonNull(interfaceC3430ct02);
                C0123Be0 c0123Be0 = (C0123Be0) this.O;
                Objects.requireNonNull(c0123Be0);
                interfaceC3430ct02.r(c0123Be0);
                return;
            default:
                C9154zl2 c9154zl2 = (C9154zl2) this.P;
                C5373kd2 c5373kd2 = c9154zl2.h;
                if (c5373kd2 != null && c5373kd2 == ((C5373kd2) this.O)) {
                    c9154zl2.h = null;
                    c9154zl2.g = null;
                }
                C6958qz c6958qz = c9154zl2.l;
                if (c6958qz != null) {
                    c6958qz.c();
                    c9154zl2.l = null;
                    return;
                }
                return;
        }
        while (true) {
            C50 c502 = (C50) this.P;
            C3886ei c3886ei = c502.g;
            if (!(!c3886ei.isEmpty())) {
                return;
            } else {
                c502.c((TextToSpeech) this.O, (String) c3886ei.o());
            }
        }
    }

    public /* synthetic */ RunnableC4731i40(Context context) {
        this.N = 6;
        this.P = C2002Tg0.a;
        this.O = context;
    }
}
