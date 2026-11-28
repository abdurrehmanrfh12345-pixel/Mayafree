package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: kH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5285kH2 {
    public static final R50 a = new R50("CLOSED", 2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static final void a(List list, Set set, L7 l7, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        ?? arrayList;
        to.d0(-290985163);
        to.b0(-1343074179);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g("", C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        to.r(false);
        String str = (String) interfaceC1367Nd1.getValue();
        to.b0(-1343072303);
        boolean g = to.g(str) | to.g(list) | to.g(set);
        Object Q2 = to.Q();
        if (g || Q2 == c0767Hj0) {
            String obj = AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString();
            if (obj.length() == 0) {
                arrayList = list;
            } else {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (AbstractC1564Pa2.x(((C9127zf) obj2).b, obj, true)) {
                        arrayList.add(obj2);
                    }
                }
            }
            Q2 = SK.k0(arrayList, new C7107ra(new F10(set, 5), 18));
            to.l0(Q2);
        }
        to.r(false);
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC8305wN.a, null, AbstractC1416Np2.o(-725048065, to, new C5476l3(interfaceC0439Ef0, 20)), null, AbstractC8305wN.c, AbstractC1416Np2.o(888114498, to, new Q6((List) Q2, interfaceC1367Nd1, set, l7, 12)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i >> 9) & 14) | 1772592, 0, 16276);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) list, (Object) set, (Serializable) l7, interfaceC0439Ef0, i, 11);
        }
    }

    public static final void b(boolean z, KU0 ku0, KU0 ku02, TO to, int i) {
        int i2;
        to.d0(-415368503);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(ku0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(ku02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(957807919);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_message_alerts", 0).getBoolean("announce_whatsapp", true)), C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(843784255, to, new C5258kB(z, ku02, interfaceC1367Nd1, (AS) ((C3810eP) Q2).N, context, ku0)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2880ah(z, ku0, ku02, i, 3);
        }
    }

    public static final void c(int i, TO to, boolean z) {
        int i2;
        to.d0(-1486527324);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-1234055630);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(AbstractC3523dF2.a(context), c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(-1234052861, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-1234050637, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            to.r(false);
            AbstractC6793qJ2.e(to, new C8751y91(null, interfaceC1367Nd12, context), C0589Fq2.a);
            AbstractC5106jZ2.k(AbstractC7352sY2.a(), p13.g(R.string.settings_safety_messages_announce_title, to), null, p13.g(R.string.settings_safety_messages_announce_subtitle, to), 0L, null, false, "messages.announce_apps", AbstractC1416Np2.o(-887404765, to, new C9001z91(z, interfaceC1367Nd12, interfaceC1367Nd1, context, interfaceC1367Nd13)), to, 113246208, 116);
            if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                List list = (List) interfaceC1367Nd12.getValue();
                if (list == null) {
                    list = H30.N;
                }
                Set set = (Set) interfaceC1367Nd1.getValue();
                L7 l7 = new L7(interfaceC1367Nd1, context, interfaceC1367Nd12, 12);
                to.b0(-1233950684);
                Object Q2 = to.Q();
                if (Q2 == c0767Hj0) {
                    Q2 = new A71(interfaceC1367Nd13, 2);
                    to.l0(Q2);
                }
                to.r(false);
                a(list, set, l7, (InterfaceC0439Ef0) Q2, to, 3144);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B3(i, 2, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [Nd1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.LinkedHashSet, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.Set] */
    public static final void d(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, LinkedHashSet linkedHashSet) {
        List list = (List) interfaceC1367Nd1.getValue();
        Set set = null;
        if (list != null) {
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (list != null) {
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C9127zf) it.next()).a);
                }
                set = SK.t0(arrayList);
            }
        }
        if (set != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : linkedHashSet) {
                if (set.contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            linkedHashSet = SK.t0(arrayList2);
        }
        interfaceC1367Nd12.setValue(linkedHashSet);
        Collection collection = (Collection) linkedHashSet;
        ArrayList arrayList3 = new ArrayList(UK.t(collection, 10));
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            AbstractC8195vw.w((String) it2.next(), arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (((String) next).length() > 0) {
                arrayList4.add(next);
            }
        }
        AbstractC8195vw.e(0, context, "maya_message_alerts").putString("announce_apps", SK.R(SK.j0(SK.E(arrayList4)), "|", null, null, null, 62)).apply();
    }

    public static C0745Hd2 e(long j, long j2, long j3, long j4, long j5, long j6, TO to, int i) {
        long j7;
        if ((i & 1) != 0) {
            float f = AbstractC5126je2.a;
            j7 = AbstractC4798iL.d(10, to);
        } else {
            j7 = j;
        }
        long j8 = (i & 4) != 0 ? ZK.g : j3;
        float f2 = AbstractC5126je2.a;
        long d = AbstractC4798iL.d(11, to);
        long d2 = (i & 16) != 0 ? AbstractC4798iL.d(24, to) : j4;
        long d3 = (i & 32) != 0 ? AbstractC4798iL.d(39, to) : j5;
        long d4 = (i & 64) != 0 ? AbstractC4798iL.d(24, to) : j6;
        long d5 = AbstractC4798iL.d(39, to);
        long b = ZK.b(1.0f, AbstractC4798iL.d(35, to));
        C3356ca2 c3356ca2 = AbstractC4798iL.a;
        return new C0745Hd2(j7, j2, j8, d, d2, d3, d4, d5, AbstractC5216k03.g(b, ((C4547hL) to.l(c3356ca2)).p), AbstractC5216k03.g(ZK.b(0.12f, AbstractC4798iL.d(18, to)), ((C4547hL) to.l(c3356ca2)).p), ZK.g, AbstractC5216k03.g(ZK.b(0.38f, AbstractC4798iL.d(18, to)), ((C4547hL) to.l(c3356ca2)).p), AbstractC5216k03.g(ZK.b(0.38f, AbstractC4798iL.d(18, to)), ((C4547hL) to.l(c3356ca2)).p), AbstractC5216k03.g(ZK.b(0.12f, AbstractC4798iL.d(39, to)), ((C4547hL) to.l(c3356ca2)).p), AbstractC5216k03.g(ZK.b(0.12f, AbstractC4798iL.d(18, to)), ((C4547hL) to.l(c3356ca2)).p), AbstractC5216k03.g(ZK.b(0.38f, AbstractC4798iL.d(39, to)), ((C4547hL) to.l(c3356ca2)).p));
    }

    public static String f(String str, MediaCodec mediaCodec, MediaFormat mediaFormat) {
        StringBuilder sb = new StringBuilder();
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodec.getCodecInfo().getCapabilitiesForType(str);
            AbstractC9082zT2.e(capabilitiesForType != null);
            g(sb, capabilitiesForType, mediaFormat);
        } catch (IllegalArgumentException unused) {
            sb.append("[" + mediaCodec.getName() + "] does not support mime " + str);
            sb.append("\n");
        }
        return sb.toString();
    }

    public static void g(StringBuilder sb, MediaCodecInfo.CodecCapabilities codecCapabilities, MediaFormat mediaFormat) {
        int i;
        int i2;
        boolean z;
        try {
            sb.append("[CodecCaps] isFormatSupported = " + codecCapabilities.isFormatSupported(mediaFormat));
            sb.append("\n");
        } catch (ClassCastException unused) {
            sb.append("[CodecCaps] isFormatSupported=false");
            sb.append("\n");
        }
        sb.append("[CodecCaps] getDefaultFormat = " + codecCapabilities.getDefaultFormat());
        sb.append("\n");
        int i3 = 0;
        if (codecCapabilities.profileLevels != null) {
            StringBuilder sb2 = new StringBuilder("[");
            ArrayList arrayList = new ArrayList();
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = codecCapabilities.profileLevels;
            int length = codecProfileLevelArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArr[i4];
                arrayList.add(codecProfileLevel == null ? "null" : String.format("{level=%d, profile=%d}", Integer.valueOf(codecProfileLevel.level), Integer.valueOf(codecProfileLevel.profile)));
            }
            sb2.append(TextUtils.join(", ", arrayList));
            sb2.append("]");
            sb.append("[CodecCaps] profileLevels = " + ((Object) sb2));
            sb.append("\n");
        }
        if (codecCapabilities.colorFormats != null) {
            sb.append("[CodecCaps] colorFormats = " + Arrays.toString(codecCapabilities.colorFormats));
            sb.append("\n");
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities != null) {
            sb.append("[VideoCaps] getBitrateRange = " + videoCapabilities.getBitrateRange());
            sb.append("\n");
            sb.append("[VideoCaps] getSupportedWidths = " + videoCapabilities.getSupportedWidths() + ", getWidthAlignment = " + videoCapabilities.getWidthAlignment());
            sb.append("\n");
            sb.append("[VideoCaps] getSupportedHeights = " + videoCapabilities.getSupportedHeights() + ", getHeightAlignment = " + videoCapabilities.getHeightAlignment());
            sb.append("\n");
            boolean z2 = true;
            try {
                i = mediaFormat.getInteger("width");
                i2 = mediaFormat.getInteger("height");
                AbstractC9082zT2.e(i > 0 && i2 > 0);
                z = true;
            } catch (IllegalArgumentException | NullPointerException unused2) {
                sb.append("[VideoCaps] mediaFormat does not contain valid width and height");
                sb.append("\n");
                i = 0;
                i2 = 0;
                z = false;
            }
            if (z) {
                try {
                    sb.append("[VideoCaps] getSupportedHeightsFor " + i + " = " + videoCapabilities.getSupportedHeightsFor(i));
                    sb.append("\n");
                } catch (IllegalArgumentException unused3) {
                    sb.append("[VideoCaps] could not getSupportedHeightsFor " + i);
                    sb.append("\n");
                }
                try {
                    sb.append("[VideoCaps] getSupportedWidthsFor " + i2 + " = " + videoCapabilities.getSupportedWidthsFor(i2));
                    sb.append("\n");
                } catch (IllegalArgumentException unused4) {
                    sb.append("[VideoCaps] could not getSupportedWidthsFor " + i2);
                    sb.append("\n");
                }
                StringBuilder p = AbstractC5894mj.p(i, i2, "[VideoCaps] isSizeSupported for ", "x", " = ");
                p.append(videoCapabilities.isSizeSupported(i, i2));
                sb.append(p.toString());
                sb.append("\n");
            }
            sb.append("[VideoCaps] getSupportedFrameRates = " + videoCapabilities.getSupportedFrameRates());
            sb.append("\n");
            try {
                int integer = mediaFormat.getInteger("frame-rate");
                if (integer <= 0) {
                    z2 = false;
                }
                AbstractC9082zT2.e(z2);
                i3 = integer;
            } catch (IllegalArgumentException | NullPointerException unused5) {
                sb.append("[VideoCaps] mediaFormat does not contain frame rate");
                sb.append("\n");
            }
            if (z) {
                StringBuilder p2 = AbstractC5894mj.p(i, i2, "[VideoCaps] getSupportedFrameRatesFor ", "x", " = ");
                p2.append(videoCapabilities.getSupportedFrameRatesFor(i, i2));
                sb.append(p2.toString());
                sb.append("\n");
            }
            if (z && i3 > 0) {
                StringBuilder p3 = AbstractC5894mj.p(i, i2, "[VideoCaps] areSizeAndRateSupported for ", "x", ", ");
                p3.append(i3);
                p3.append(" = ");
                p3.append(videoCapabilities.areSizeAndRateSupported(i, i2, i3));
                sb.append(p3.toString());
                sb.append("\n");
            }
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities != null) {
            sb.append("[AudioCaps] getBitrateRange = " + audioCapabilities.getBitrateRange());
            sb.append("\n");
            sb.append("[AudioCaps] getMaxInputChannelCount = " + audioCapabilities.getMaxInputChannelCount());
            sb.append("\n");
            if (Build.VERSION.SDK_INT >= 31) {
                sb.append("[AudioCaps] getMinInputChannelCount = " + AbstractC2509Yd.b(audioCapabilities));
                sb.append("\n");
                sb.append("[AudioCaps] getInputChannelCountRanges = " + Arrays.toString(AbstractC2509Yd.a(audioCapabilities)));
                sb.append("\n");
            }
            sb.append("[AudioCaps] getSupportedSampleRateRanges = " + Arrays.toString(audioCapabilities.getSupportedSampleRateRanges()));
            sb.append("\n");
            sb.append("[AudioCaps] getSupportedSampleRates = " + Arrays.toString(audioCapabilities.getSupportedSampleRates()));
            sb.append("\n");
            try {
                int integer2 = mediaFormat.getInteger("sample-rate");
                sb.append("[AudioCaps] isSampleRateSupported for " + integer2 + " = " + audioCapabilities.isSampleRateSupported(integer2));
                sb.append("\n");
            } catch (IllegalArgumentException | NullPointerException unused6) {
                sb.append("[AudioCaps] mediaFormat does not contain sample rate");
                sb.append("\n");
            }
        }
        MediaCodecInfo.EncoderCapabilities encoderCapabilities = codecCapabilities.getEncoderCapabilities();
        if (encoderCapabilities != null) {
            sb.append("[EncoderCaps] getComplexityRange = " + encoderCapabilities.getComplexityRange());
            sb.append("\n");
            if (Build.VERSION.SDK_INT >= 28) {
                sb.append("[EncoderCaps] getQualityRange = " + AbstractC2197Vd.a(encoderCapabilities));
                sb.append("\n");
            }
            try {
                sb.append("[EncoderCaps] isBitrateModeSupported = " + encoderCapabilities.isBitrateModeSupported(mediaFormat.getInteger("bitrate-mode")));
                sb.append("\n");
            } catch (IllegalArgumentException | NullPointerException unused7) {
                sb.append("[EncoderCaps] mediaFormat does not contain bitrate mode");
                sb.append("\n");
            }
        }
    }

    public static final Object h(GR1 gr1, long j, InterfaceC0959Jf0 interfaceC0959Jf0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (gr1.P >= j && !gr1.d()) {
                return gr1;
            }
            Object obj = AbstractC5314kP.N.get(gr1);
            R50 r50 = a;
            if (obj == r50) {
                return r50;
            }
            GR1 gr12 = (GR1) ((AbstractC5314kP) obj);
            if (gr12 == null) {
                gr12 = (GR1) interfaceC0959Jf0.j(Long.valueOf(gr1.P + 1), gr1);
                do {
                    atomicReferenceFieldUpdater = AbstractC5314kP.N;
                    if (atomicReferenceFieldUpdater.compareAndSet(gr1, null, gr12)) {
                        if (gr1.d()) {
                            gr1.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(gr1) == null);
            }
            gr1 = gr12;
        }
    }

    public static String i(long j) {
        long millis = TimeUnit.MICROSECONDS.toMillis(j);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(millis);
        TimeUnit timeUnit2 = TimeUnit.HOURS;
        long minutes = timeUnit.toMinutes(millis - timeUnit2.toMillis(hours));
        long millis2 = millis - timeUnit2.toMillis(hours);
        TimeUnit timeUnit3 = TimeUnit.MINUTES;
        long seconds = timeUnit.toSeconds(millis2 - timeUnit3.toMillis(minutes));
        return String.format(Locale.US, "%02d:%02d:%02d.%03d", Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds), Long.valueOf(((millis - timeUnit2.toMillis(hours)) - timeUnit3.toMillis(minutes)) - TimeUnit.SECONDS.toMillis(seconds)));
    }
}
