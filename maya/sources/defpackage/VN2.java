package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public abstract class VN2 {
    public static final R50 a = new R50("NULL", 2);
    public static final R50 b = new R50("UNINITIALIZED", 2);

    public static final void a(IW1 iw1, TO to, int i) {
        to.d0(-967956184);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(721256502);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(721262742, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(721272182, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(721274166, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(721276019, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(721280214, to, false);
        if (k5 == c0767Hj0) {
            k5 = Boolean.valueOf(GD1.a("actingMode"));
            to.l0(k5);
        }
        boolean booleanValue = ((Boolean) k5).booleanValue();
        to.r(false);
        to.b0(721289060);
        Object Q3 = to.Q();
        if (Q3 == c0767Hj0) {
            Q3 = AbstractC6217o03.g(H30.N, c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) Q3;
        Object k6 = AbstractC2628Zg2.k(721291254, to, false);
        if (k6 == c0767Hj0) {
            k6 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k6);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
        Object k7 = AbstractC2628Zg2.k(721293046, to, false);
        if (k7 == c0767Hj0) {
            k7 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k7;
        Object k8 = AbstractC2628Zg2.k(721298134, to, false);
        if (k8 == c0767Hj0) {
            k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k8);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k8;
        to.r(false);
        InterfaceC1367Nd1 d = AbstractC6571pQ2.d(MayaForegroundService.b7, to);
        AbstractC6793qJ2.e(to, new C1172Lg1(iw1, interfaceC1367Nd12, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, context, interfaceC1367Nd17, interfaceC1367Nd19, interfaceC1367Nd18, interfaceC1367Nd1, null), C0589Fq2.a);
        if (!((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C3476d4(iw1, i, 6);
                return;
            }
            return;
        }
        AbstractC5106jZ2.k(RP2.d(), p13.g(R.string.settings_voice_normal_title, to), null, null, 0L, null, false, "voice_engine.normal_mode", AbstractC1416Np2.o(2134946855, to, new C9152zl0(booleanValue, interfaceC1367Nd16, interfaceC1367Nd15, interfaceC1367Nd12, interfaceC1367Nd17, (AS) interfaceC7329sT, interfaceC1367Nd18, iw1, context, interfaceC1367Nd13, interfaceC1367Nd19, d, interfaceC1367Nd14)), to, 113246208, 124);
        AbstractC8216w03.a(to, d.f(C9113zb1.b, JZ2.i() ? 22 : 16));
        HS2.a(iw1, false, to, 8, 2);
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C3476d4(iw1, i, 7);
        }
    }

    public static void b(EditorInfo editorInfo, CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            E20.a(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i >= 30) {
            E20.a(editorInfo, charSequence);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = charSequence.length();
        if (i4 < 0 || i2 > length) {
            c(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            c(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            c(editorInfo, charSequence, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int min = Math.min(charSequence.length() - i2, i8 - Math.min(i4, (int) (i8 * 0.8d)));
        int min2 = Math.min(i4, i8 - min);
        int i9 = i4 - min2;
        if (Character.isLowSurrogate(charSequence.charAt(i9))) {
            i9++;
            min2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i2 + min) - 1))) {
            min--;
        }
        int i10 = min2 + i7;
        c(editorInfo, i7 != i6 ? TextUtils.concat(charSequence.subSequence(i9, i9 + min2), charSequence.subSequence(i2, min + i2)) : charSequence.subSequence(i9, i10 + min + i9), min2, i10);
    }

    public static void c(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }
}
